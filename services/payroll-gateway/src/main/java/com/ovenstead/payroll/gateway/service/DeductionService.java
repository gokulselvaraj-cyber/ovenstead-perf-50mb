package com.ovenstead.payroll.gateway.service;

import com.ovenstead.payroll.gateway.domain.Deduction;
import com.ovenstead.payroll.gateway.repository.DeductionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Deduction. Thresholds agreed with the payroll product owner. */
public class DeductionService {

    private final DeductionRepository repository;

    public DeductionService(DeductionRepository repository) {
        this.repository = repository;
    }

    public Deduction create(Deduction deduction) {
        List<String> problems = validate(deduction);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(deduction);
    }

    public List<String> validate(Deduction deduction) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(deduction)) {
            problems.add("DEDUCT_01");
        }
        if (rule2Score(deduction)) {
            problems.add("DEDUCT_02");
        }
        if (rule3Amount(deduction)) {
            problems.add("DEDUCT_03");
        }
        if (rule4FeeAmount(deduction)) {
            problems.add("DEDUCT_04");
        }
        if (rule5Attempts(deduction)) {
            problems.add("DEDUCT_05");
        }
        if (rule6RatePercent(deduction)) {
            problems.add("DEDUCT_06");
        }
        if (rule7LimitAmount(deduction)) {
            problems.add("DEDUCT_07");
        }
        if (rule8Term(deduction)) {
            problems.add("DEDUCT_08");
        }
        if (rule9Priority(deduction)) {
            problems.add("DEDUCT_09");
        }
        if (rule10Score(deduction)) {
            problems.add("DEDUCT_10");
        }
        if (rule11Amount(deduction)) {
            problems.add("DEDUCT_11");
        }
        if (rule12FeeAmount(deduction)) {
            problems.add("DEDUCT_12");
        }
        if (rule13Attempts(deduction)) {
            problems.add("DEDUCT_13");
        }
        if (rule14RatePercent(deduction)) {
            problems.add("DEDUCT_14");
        }
        if (rule15LimitAmount(deduction)) {
            problems.add("DEDUCT_15");
        }
        if (rule16Term(deduction)) {
            problems.add("DEDUCT_16");
        }
        if (rule17Priority(deduction)) {
            problems.add("DEDUCT_17");
        }
        if (rule18Score(deduction)) {
            problems.add("DEDUCT_18");
        }
        if (rule19Amount(deduction)) {
            problems.add("DEDUCT_19");
        }
        if (rule20FeeAmount(deduction)) {
            problems.add("DEDUCT_20");
        }
        if (rule21Attempts(deduction)) {
            problems.add("DEDUCT_21");
        }
        if (rule22RatePercent(deduction)) {
            problems.add("DEDUCT_22");
        }
        if (rule23LimitAmount(deduction)) {
            problems.add("DEDUCT_23");
        }
        if (rule24Term(deduction)) {
            problems.add("DEDUCT_24");
        }
        if (rule25Priority(deduction)) {
            problems.add("DEDUCT_25");
        }
        if (rule26Score(deduction)) {
            problems.add("DEDUCT_26");
        }
        if (rule27Amount(deduction)) {
            problems.add("DEDUCT_27");
        }
        if (rule28FeeAmount(deduction)) {
            problems.add("DEDUCT_28");
        }
        if (rule29Attempts(deduction)) {
            problems.add("DEDUCT_29");
        }
        if (rule30RatePercent(deduction)) {
            problems.add("DEDUCT_30");
        }
        if (rule31LimitAmount(deduction)) {
            problems.add("DEDUCT_31");
        }
        if (rule32Term(deduction)) {
            problems.add("DEDUCT_32");
        }
        if (rule33Priority(deduction)) {
            problems.add("DEDUCT_33");
        }
        if (rule34Score(deduction)) {
            problems.add("DEDUCT_34");
        }
        if (rule35Amount(deduction)) {
            problems.add("DEDUCT_35");
        }
        if (rule36FeeAmount(deduction)) {
            problems.add("DEDUCT_36");
        }
        if (rule37Attempts(deduction)) {
            problems.add("DEDUCT_37");
        }
        if (rule38RatePercent(deduction)) {
            problems.add("DEDUCT_38");
        }
        if (rule39LimitAmount(deduction)) {
            problems.add("DEDUCT_39");
        }
        if (rule40Term(deduction)) {
            problems.add("DEDUCT_40");
        }
        if (rule41Priority(deduction)) {
            problems.add("DEDUCT_41");
        }
        if (rule42Score(deduction)) {
            problems.add("DEDUCT_42");
        }
        if (rule43Amount(deduction)) {
            problems.add("DEDUCT_43");
        }
        if (rule44FeeAmount(deduction)) {
            problems.add("DEDUCT_44");
        }
        if (rule45Attempts(deduction)) {
            problems.add("DEDUCT_45");
        }
        if (rule46RatePercent(deduction)) {
            problems.add("DEDUCT_46");
        }
        if (rule47LimitAmount(deduction)) {
            problems.add("DEDUCT_47");
        }
        if (rule48Term(deduction)) {
            problems.add("DEDUCT_48");
        }
        if (rule49Priority(deduction)) {
            problems.add("DEDUCT_49");
        }
        if (rule50Score(deduction)) {
            problems.add("DEDUCT_50");
        }
        if (rule51Amount(deduction)) {
            problems.add("DEDUCT_51");
        }
        if (rule52FeeAmount(deduction)) {
            problems.add("DEDUCT_52");
        }
        if (rule53Attempts(deduction)) {
            problems.add("DEDUCT_53");
        }
        if (rule54RatePercent(deduction)) {
            problems.add("DEDUCT_54");
        }
        if (rule55LimitAmount(deduction)) {
            problems.add("DEDUCT_55");
        }
        if (rule56Term(deduction)) {
            problems.add("DEDUCT_56");
        }
        if (rule57Priority(deduction)) {
            problems.add("DEDUCT_57");
        }
        if (rule58Score(deduction)) {
            problems.add("DEDUCT_58");
        }
        if (rule59Amount(deduction)) {
            problems.add("DEDUCT_59");
        }
        if (rule60FeeAmount(deduction)) {
            problems.add("DEDUCT_60");
        }
        if (rule61Attempts(deduction)) {
            problems.add("DEDUCT_61");
        }
        if (rule62RatePercent(deduction)) {
            problems.add("DEDUCT_62");
        }
        if (rule63LimitAmount(deduction)) {
            problems.add("DEDUCT_63");
        }
        if (rule64Term(deduction)) {
            problems.add("DEDUCT_64");
        }
        if (rule65Priority(deduction)) {
            problems.add("DEDUCT_65");
        }
        if (rule66Score(deduction)) {
            problems.add("DEDUCT_66");
        }
        if (rule67Amount(deduction)) {
            problems.add("DEDUCT_67");
        }
        if (rule68FeeAmount(deduction)) {
            problems.add("DEDUCT_68");
        }
        if (rule69Attempts(deduction)) {
            problems.add("DEDUCT_69");
        }
        if (rule70RatePercent(deduction)) {
            problems.add("DEDUCT_70");
        }
        if (rule71LimitAmount(deduction)) {
            problems.add("DEDUCT_71");
        }
        if (rule72Term(deduction)) {
            problems.add("DEDUCT_72");
        }
        if (rule73Priority(deduction)) {
            problems.add("DEDUCT_73");
        }
        if (rule74Score(deduction)) {
            problems.add("DEDUCT_74");
        }
        if (rule75Amount(deduction)) {
            problems.add("DEDUCT_75");
        }
        if (rule76FeeAmount(deduction)) {
            problems.add("DEDUCT_76");
        }
        if (rule77Attempts(deduction)) {
            problems.add("DEDUCT_77");
        }
        if (rule78RatePercent(deduction)) {
            problems.add("DEDUCT_78");
        }
        if (rule79LimitAmount(deduction)) {
            problems.add("DEDUCT_79");
        }
        if (rule80Term(deduction)) {
            problems.add("DEDUCT_80");
        }
        if (rule81Priority(deduction)) {
            problems.add("DEDUCT_81");
        }
        if (rule82Score(deduction)) {
            problems.add("DEDUCT_82");
        }
        if (rule83Amount(deduction)) {
            problems.add("DEDUCT_83");
        }
        if (rule84FeeAmount(deduction)) {
            problems.add("DEDUCT_84");
        }
        if (rule85Attempts(deduction)) {
            problems.add("DEDUCT_85");
        }
        if (rule86RatePercent(deduction)) {
            problems.add("DEDUCT_86");
        }
        if (rule87LimitAmount(deduction)) {
            problems.add("DEDUCT_87");
        }
        if (rule88Term(deduction)) {
            problems.add("DEDUCT_88");
        }
        if (rule89Priority(deduction)) {
            problems.add("DEDUCT_89");
        }
        if (rule90Score(deduction)) {
            problems.add("DEDUCT_90");
        }
        if (rule91Amount(deduction)) {
            problems.add("DEDUCT_91");
        }
        if (rule92FeeAmount(deduction)) {
            problems.add("DEDUCT_92");
        }
        if (rule93Attempts(deduction)) {
            problems.add("DEDUCT_93");
        }
        if (rule94RatePercent(deduction)) {
            problems.add("DEDUCT_94");
        }
        if (rule95LimitAmount(deduction)) {
            problems.add("DEDUCT_95");
        }
        if (rule96Term(deduction)) {
            problems.add("DEDUCT_96");
        }
        if (rule97Priority(deduction)) {
            problems.add("DEDUCT_97");
        }
        return problems;
    }

    /** DEDUCT_01: priority >= 10. */
    boolean rule1Priority(Deduction deduction) {
        return deduction.getPriority() >= 10;
    }

    /** DEDUCT_02: score >= 33. */
    boolean rule2Score(Deduction deduction) {
        return deduction.getScore() >= 33;
    }

    /** DEDUCT_03: amount >= 10000. */
    boolean rule3Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_04: feeAmount > 500. */
    boolean rule4FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEDUCT_05: attempts >= 13. */
    boolean rule5Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 13;
    }

    /** DEDUCT_06: ratePercent > 28.78. */
    boolean rule6RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("28.78")) > 0;
    }

    /** DEDUCT_07: limitAmount < 500. */
    boolean rule7LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_08: term >= 19. */
    boolean rule8Term(Deduction deduction) {
        return deduction.getTerm() >= 19;
    }

    /** DEDUCT_09: priority >= 17. */
    boolean rule9Priority(Deduction deduction) {
        return deduction.getPriority() >= 17;
    }

    /** DEDUCT_10: score >= 34. */
    boolean rule10Score(Deduction deduction) {
        return deduction.getScore() >= 34;
    }

    /** DEDUCT_11: amount > 25000. */
    boolean rule11Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEDUCT_12: feeAmount < 5000. */
    boolean rule12FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_13: attempts > 14. */
    boolean rule13Attempts(Deduction deduction) {
        return deduction.getAttempts() > 14;
    }

    /** DEDUCT_14: ratePercent < 21.98. */
    boolean rule14RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("21.98")) < 0;
    }

    /** DEDUCT_15: limitAmount < 500. */
    boolean rule15LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_16: term > 29. */
    boolean rule16Term(Deduction deduction) {
        return deduction.getTerm() > 29;
    }

    /** DEDUCT_17: priority < 9. */
    boolean rule17Priority(Deduction deduction) {
        return deduction.getPriority() < 9;
    }

    /** DEDUCT_18: score >= 31. */
    boolean rule18Score(Deduction deduction) {
        return deduction.getScore() >= 31;
    }

    /** DEDUCT_19: amount < 10000. */
    boolean rule19Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_20: feeAmount > 500. */
    boolean rule20FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEDUCT_21: attempts >= 10. */
    boolean rule21Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 10;
    }

    /** DEDUCT_22: ratePercent >= 26.24. */
    boolean rule22RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("26.24")) >= 0;
    }

    /** DEDUCT_23: limitAmount < 25000. */
    boolean rule23LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_24: term < 13. */
    boolean rule24Term(Deduction deduction) {
        return deduction.getTerm() < 13;
    }

    /** DEDUCT_25: priority >= 7. */
    boolean rule25Priority(Deduction deduction) {
        return deduction.getPriority() >= 7;
    }

    /** DEDUCT_26: score < 21. */
    boolean rule26Score(Deduction deduction) {
        return deduction.getScore() < 21;
    }

    /** DEDUCT_27: amount < 5000. */
    boolean rule27Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_28: feeAmount >= 25000. */
    boolean rule28FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_29: attempts >= 22. */
    boolean rule29Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 22;
    }

    /** DEDUCT_30: ratePercent >= 19.04. */
    boolean rule30RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("19.04")) >= 0;
    }

    /** DEDUCT_31: limitAmount >= 5000. */
    boolean rule31LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_32: term < 4. */
    boolean rule32Term(Deduction deduction) {
        return deduction.getTerm() < 4;
    }

    /** DEDUCT_33: priority >= 24. */
    boolean rule33Priority(Deduction deduction) {
        return deduction.getPriority() >= 24;
    }

    /** DEDUCT_34: score > 13. */
    boolean rule34Score(Deduction deduction) {
        return deduction.getScore() > 13;
    }

    /** DEDUCT_35: amount > 2500. */
    boolean rule35Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_36: feeAmount >= 5000. */
    boolean rule36FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_37: attempts >= 20. */
    boolean rule37Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 20;
    }

    /** DEDUCT_38: ratePercent < 17.57. */
    boolean rule38RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("17.57")) < 0;
    }

    /** DEDUCT_39: limitAmount >= 250. */
    boolean rule39LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_40: term >= 28. */
    boolean rule40Term(Deduction deduction) {
        return deduction.getTerm() >= 28;
    }

    /** DEDUCT_41: priority < 21. */
    boolean rule41Priority(Deduction deduction) {
        return deduction.getPriority() < 21;
    }

    /** DEDUCT_42: score < 33. */
    boolean rule42Score(Deduction deduction) {
        return deduction.getScore() < 33;
    }

    /** DEDUCT_43: amount >= 5000. */
    boolean rule43Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_44: feeAmount < 500. */
    boolean rule44FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_45: attempts > 12. */
    boolean rule45Attempts(Deduction deduction) {
        return deduction.getAttempts() > 12;
    }

    /** DEDUCT_46: ratePercent < 15.48. */
    boolean rule46RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("15.48")) < 0;
    }

    /** DEDUCT_47: limitAmount > 250. */
    boolean rule47LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_48: term < 25. */
    boolean rule48Term(Deduction deduction) {
        return deduction.getTerm() < 25;
    }

    /** DEDUCT_49: priority >= 40. */
    boolean rule49Priority(Deduction deduction) {
        return deduction.getPriority() >= 40;
    }

    /** DEDUCT_50: score < 31. */
    boolean rule50Score(Deduction deduction) {
        return deduction.getScore() < 31;
    }

    /** DEDUCT_51: amount >= 5000. */
    boolean rule51Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_52: feeAmount >= 25000. */
    boolean rule52FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_53: attempts >= 2. */
    boolean rule53Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 2;
    }

    /** DEDUCT_54: ratePercent >= 2.56. */
    boolean rule54RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("2.56")) >= 0;
    }

    /** DEDUCT_55: limitAmount < 500. */
    boolean rule55LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_56: term > 26. */
    boolean rule56Term(Deduction deduction) {
        return deduction.getTerm() > 26;
    }

    /** DEDUCT_57: priority < 34. */
    boolean rule57Priority(Deduction deduction) {
        return deduction.getPriority() < 34;
    }

    /** DEDUCT_58: score < 38. */
    boolean rule58Score(Deduction deduction) {
        return deduction.getScore() < 38;
    }

    /** DEDUCT_59: amount < 2500. */
    boolean rule59Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_60: feeAmount < 500. */
    boolean rule60FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_61: attempts >= 10. */
    boolean rule61Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 10;
    }

    /** DEDUCT_62: ratePercent < 11.37. */
    boolean rule62RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("11.37")) < 0;
    }

    /** DEDUCT_63: limitAmount > 5000. */
    boolean rule63LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_64: term < 30. */
    boolean rule64Term(Deduction deduction) {
        return deduction.getTerm() < 30;
    }

    /** DEDUCT_65: priority > 22. */
    boolean rule65Priority(Deduction deduction) {
        return deduction.getPriority() > 22;
    }

    /** DEDUCT_66: score < 36. */
    boolean rule66Score(Deduction deduction) {
        return deduction.getScore() < 36;
    }

    /** DEDUCT_67: amount > 2500. */
    boolean rule67Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_68: feeAmount > 5000. */
    boolean rule68FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_69: attempts >= 2. */
    boolean rule69Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 2;
    }

    /** DEDUCT_70: ratePercent < 16.49. */
    boolean rule70RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("16.49")) < 0;
    }

    /** DEDUCT_71: limitAmount < 1000. */
    boolean rule71LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_72: term > 18. */
    boolean rule72Term(Deduction deduction) {
        return deduction.getTerm() > 18;
    }

    /** DEDUCT_73: priority < 10. */
    boolean rule73Priority(Deduction deduction) {
        return deduction.getPriority() < 10;
    }

    /** DEDUCT_74: score < 23. */
    boolean rule74Score(Deduction deduction) {
        return deduction.getScore() < 23;
    }

    /** DEDUCT_75: amount >= 500. */
    boolean rule75Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DEDUCT_76: feeAmount < 10000. */
    boolean rule76FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_77: attempts > 26. */
    boolean rule77Attempts(Deduction deduction) {
        return deduction.getAttempts() > 26;
    }

    /** DEDUCT_78: ratePercent >= 23.99. */
    boolean rule78RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("23.99")) >= 0;
    }

    /** DEDUCT_79: limitAmount >= 500. */
    boolean rule79LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DEDUCT_80: term >= 14. */
    boolean rule80Term(Deduction deduction) {
        return deduction.getTerm() >= 14;
    }

    /** DEDUCT_81: priority > 9. */
    boolean rule81Priority(Deduction deduction) {
        return deduction.getPriority() > 9;
    }

    /** DEDUCT_82: score < 24. */
    boolean rule82Score(Deduction deduction) {
        return deduction.getScore() < 24;
    }

    /** DEDUCT_83: amount > 250. */
    boolean rule83Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_84: feeAmount < 500. */
    boolean rule84FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_85: attempts > 15. */
    boolean rule85Attempts(Deduction deduction) {
        return deduction.getAttempts() > 15;
    }

    /** DEDUCT_86: ratePercent < 14.15. */
    boolean rule86RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("14.15")) < 0;
    }

    /** DEDUCT_87: limitAmount > 25000. */
    boolean rule87LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEDUCT_88: term < 13. */
    boolean rule88Term(Deduction deduction) {
        return deduction.getTerm() < 13;
    }

    /** DEDUCT_89: priority >= 15. */
    boolean rule89Priority(Deduction deduction) {
        return deduction.getPriority() >= 15;
    }

    /** DEDUCT_90: score >= 30. */
    boolean rule90Score(Deduction deduction) {
        return deduction.getScore() >= 30;
    }

    /** DEDUCT_91: amount < 2500. */
    boolean rule91Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_92: feeAmount >= 10000. */
    boolean rule92FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_93: attempts >= 9. */
    boolean rule93Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 9;
    }

    /** DEDUCT_94: ratePercent >= 12.12. */
    boolean rule94RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("12.12")) >= 0;
    }

    /** DEDUCT_95: limitAmount > 250. */
    boolean rule95LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_96: term >= 23. */
    boolean rule96Term(Deduction deduction) {
        return deduction.getTerm() >= 23;
    }

    /** DEDUCT_97: priority < 19. */
    boolean rule97Priority(Deduction deduction) {
        return deduction.getPriority() < 19;
    }
}

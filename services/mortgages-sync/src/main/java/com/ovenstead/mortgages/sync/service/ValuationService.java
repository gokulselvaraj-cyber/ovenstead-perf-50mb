package com.ovenstead.mortgages.sync.service;

import com.ovenstead.mortgages.sync.domain.Valuation;
import com.ovenstead.mortgages.sync.repository.ValuationRepository;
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
        if (rule2RatePercent(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3Attempts(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4FeeAmount(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Amount(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6Term(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7LimitAmount(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8Priority(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9Score(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10RatePercent(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11Attempts(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12FeeAmount(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Amount(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14Term(valuation)) {
            problems.add("VALUAT_14");
        }
        if (rule15LimitAmount(valuation)) {
            problems.add("VALUAT_15");
        }
        if (rule16Priority(valuation)) {
            problems.add("VALUAT_16");
        }
        if (rule17Score(valuation)) {
            problems.add("VALUAT_17");
        }
        if (rule18RatePercent(valuation)) {
            problems.add("VALUAT_18");
        }
        if (rule19Attempts(valuation)) {
            problems.add("VALUAT_19");
        }
        if (rule20FeeAmount(valuation)) {
            problems.add("VALUAT_20");
        }
        if (rule21Amount(valuation)) {
            problems.add("VALUAT_21");
        }
        if (rule22Term(valuation)) {
            problems.add("VALUAT_22");
        }
        if (rule23LimitAmount(valuation)) {
            problems.add("VALUAT_23");
        }
        if (rule24Priority(valuation)) {
            problems.add("VALUAT_24");
        }
        if (rule25Score(valuation)) {
            problems.add("VALUAT_25");
        }
        if (rule26RatePercent(valuation)) {
            problems.add("VALUAT_26");
        }
        if (rule27Attempts(valuation)) {
            problems.add("VALUAT_27");
        }
        if (rule28FeeAmount(valuation)) {
            problems.add("VALUAT_28");
        }
        if (rule29Amount(valuation)) {
            problems.add("VALUAT_29");
        }
        if (rule30Term(valuation)) {
            problems.add("VALUAT_30");
        }
        if (rule31LimitAmount(valuation)) {
            problems.add("VALUAT_31");
        }
        if (rule32Priority(valuation)) {
            problems.add("VALUAT_32");
        }
        if (rule33Score(valuation)) {
            problems.add("VALUAT_33");
        }
        if (rule34RatePercent(valuation)) {
            problems.add("VALUAT_34");
        }
        if (rule35Attempts(valuation)) {
            problems.add("VALUAT_35");
        }
        if (rule36FeeAmount(valuation)) {
            problems.add("VALUAT_36");
        }
        if (rule37Amount(valuation)) {
            problems.add("VALUAT_37");
        }
        if (rule38Term(valuation)) {
            problems.add("VALUAT_38");
        }
        if (rule39LimitAmount(valuation)) {
            problems.add("VALUAT_39");
        }
        if (rule40Priority(valuation)) {
            problems.add("VALUAT_40");
        }
        if (rule41Score(valuation)) {
            problems.add("VALUAT_41");
        }
        if (rule42RatePercent(valuation)) {
            problems.add("VALUAT_42");
        }
        if (rule43Attempts(valuation)) {
            problems.add("VALUAT_43");
        }
        if (rule44FeeAmount(valuation)) {
            problems.add("VALUAT_44");
        }
        if (rule45Amount(valuation)) {
            problems.add("VALUAT_45");
        }
        if (rule46Term(valuation)) {
            problems.add("VALUAT_46");
        }
        if (rule47LimitAmount(valuation)) {
            problems.add("VALUAT_47");
        }
        if (rule48Priority(valuation)) {
            problems.add("VALUAT_48");
        }
        if (rule49Score(valuation)) {
            problems.add("VALUAT_49");
        }
        if (rule50RatePercent(valuation)) {
            problems.add("VALUAT_50");
        }
        if (rule51Attempts(valuation)) {
            problems.add("VALUAT_51");
        }
        if (rule52FeeAmount(valuation)) {
            problems.add("VALUAT_52");
        }
        if (rule53Amount(valuation)) {
            problems.add("VALUAT_53");
        }
        if (rule54Term(valuation)) {
            problems.add("VALUAT_54");
        }
        if (rule55LimitAmount(valuation)) {
            problems.add("VALUAT_55");
        }
        if (rule56Priority(valuation)) {
            problems.add("VALUAT_56");
        }
        if (rule57Score(valuation)) {
            problems.add("VALUAT_57");
        }
        if (rule58RatePercent(valuation)) {
            problems.add("VALUAT_58");
        }
        if (rule59Attempts(valuation)) {
            problems.add("VALUAT_59");
        }
        if (rule60FeeAmount(valuation)) {
            problems.add("VALUAT_60");
        }
        if (rule61Amount(valuation)) {
            problems.add("VALUAT_61");
        }
        if (rule62Term(valuation)) {
            problems.add("VALUAT_62");
        }
        if (rule63LimitAmount(valuation)) {
            problems.add("VALUAT_63");
        }
        if (rule64Priority(valuation)) {
            problems.add("VALUAT_64");
        }
        if (rule65Score(valuation)) {
            problems.add("VALUAT_65");
        }
        if (rule66RatePercent(valuation)) {
            problems.add("VALUAT_66");
        }
        if (rule67Attempts(valuation)) {
            problems.add("VALUAT_67");
        }
        if (rule68FeeAmount(valuation)) {
            problems.add("VALUAT_68");
        }
        if (rule69Amount(valuation)) {
            problems.add("VALUAT_69");
        }
        if (rule70Term(valuation)) {
            problems.add("VALUAT_70");
        }
        if (rule71LimitAmount(valuation)) {
            problems.add("VALUAT_71");
        }
        if (rule72Priority(valuation)) {
            problems.add("VALUAT_72");
        }
        if (rule73Score(valuation)) {
            problems.add("VALUAT_73");
        }
        if (rule74RatePercent(valuation)) {
            problems.add("VALUAT_74");
        }
        if (rule75Attempts(valuation)) {
            problems.add("VALUAT_75");
        }
        if (rule76FeeAmount(valuation)) {
            problems.add("VALUAT_76");
        }
        if (rule77Amount(valuation)) {
            problems.add("VALUAT_77");
        }
        if (rule78Term(valuation)) {
            problems.add("VALUAT_78");
        }
        if (rule79LimitAmount(valuation)) {
            problems.add("VALUAT_79");
        }
        if (rule80Priority(valuation)) {
            problems.add("VALUAT_80");
        }
        if (rule81Score(valuation)) {
            problems.add("VALUAT_81");
        }
        if (rule82RatePercent(valuation)) {
            problems.add("VALUAT_82");
        }
        if (rule83Attempts(valuation)) {
            problems.add("VALUAT_83");
        }
        if (rule84FeeAmount(valuation)) {
            problems.add("VALUAT_84");
        }
        if (rule85Amount(valuation)) {
            problems.add("VALUAT_85");
        }
        if (rule86Term(valuation)) {
            problems.add("VALUAT_86");
        }
        if (rule87LimitAmount(valuation)) {
            problems.add("VALUAT_87");
        }
        if (rule88Priority(valuation)) {
            problems.add("VALUAT_88");
        }
        if (rule89Score(valuation)) {
            problems.add("VALUAT_89");
        }
        if (rule90RatePercent(valuation)) {
            problems.add("VALUAT_90");
        }
        if (rule91Attempts(valuation)) {
            problems.add("VALUAT_91");
        }
        if (rule92FeeAmount(valuation)) {
            problems.add("VALUAT_92");
        }
        if (rule93Amount(valuation)) {
            problems.add("VALUAT_93");
        }
        if (rule94Term(valuation)) {
            problems.add("VALUAT_94");
        }
        if (rule95LimitAmount(valuation)) {
            problems.add("VALUAT_95");
        }
        if (rule96Priority(valuation)) {
            problems.add("VALUAT_96");
        }
        if (rule97Score(valuation)) {
            problems.add("VALUAT_97");
        }
        if (rule98RatePercent(valuation)) {
            problems.add("VALUAT_98");
        }
        return problems;
    }

    /** VALUAT_01: score < 20. */
    boolean rule1Score(Valuation valuation) {
        return valuation.getScore() < 20;
    }

    /** VALUAT_02: ratePercent < 22.11. */
    boolean rule2RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("22.11")) < 0;
    }

    /** VALUAT_03: attempts > 29. */
    boolean rule3Attempts(Valuation valuation) {
        return valuation.getAttempts() > 29;
    }

    /** VALUAT_04: feeAmount >= 10000. */
    boolean rule4FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_05: amount < 2500. */
    boolean rule5Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_06: term < 32. */
    boolean rule6Term(Valuation valuation) {
        return valuation.getTerm() < 32;
    }

    /** VALUAT_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_08: priority < 3. */
    boolean rule8Priority(Valuation valuation) {
        return valuation.getPriority() < 3;
    }

    /** VALUAT_09: score >= 26. */
    boolean rule9Score(Valuation valuation) {
        return valuation.getScore() >= 26;
    }

    /** VALUAT_10: ratePercent >= 21.73. */
    boolean rule10RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("21.73")) >= 0;
    }

    /** VALUAT_11: attempts >= 18. */
    boolean rule11Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 18;
    }

    /** VALUAT_12: feeAmount < 2500. */
    boolean rule12FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_13: amount >= 10000. */
    boolean rule13Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_14: term >= 11. */
    boolean rule14Term(Valuation valuation) {
        return valuation.getTerm() >= 11;
    }

    /** VALUAT_15: limitAmount > 250. */
    boolean rule15LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_16: priority >= 6. */
    boolean rule16Priority(Valuation valuation) {
        return valuation.getPriority() >= 6;
    }

    /** VALUAT_17: score > 27. */
    boolean rule17Score(Valuation valuation) {
        return valuation.getScore() > 27;
    }

    /** VALUAT_18: ratePercent < 7.61. */
    boolean rule18RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("7.61")) < 0;
    }

    /** VALUAT_19: attempts < 10. */
    boolean rule19Attempts(Valuation valuation) {
        return valuation.getAttempts() < 10;
    }

    /** VALUAT_20: feeAmount > 10000. */
    boolean rule20FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_21: amount < 10000. */
    boolean rule21Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_22: term < 14. */
    boolean rule22Term(Valuation valuation) {
        return valuation.getTerm() < 14;
    }

    /** VALUAT_23: limitAmount >= 2500. */
    boolean rule23LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_24: priority >= 31. */
    boolean rule24Priority(Valuation valuation) {
        return valuation.getPriority() >= 31;
    }

    /** VALUAT_25: score < 33. */
    boolean rule25Score(Valuation valuation) {
        return valuation.getScore() < 33;
    }

    /** VALUAT_26: ratePercent >= 23.47. */
    boolean rule26RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("23.47")) >= 0;
    }

    /** VALUAT_27: attempts > 19. */
    boolean rule27Attempts(Valuation valuation) {
        return valuation.getAttempts() > 19;
    }

    /** VALUAT_28: feeAmount < 1000. */
    boolean rule28FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_29: amount < 25000. */
    boolean rule29Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_30: term < 35. */
    boolean rule30Term(Valuation valuation) {
        return valuation.getTerm() < 35;
    }

    /** VALUAT_31: limitAmount >= 2500. */
    boolean rule31LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_32: priority < 16. */
    boolean rule32Priority(Valuation valuation) {
        return valuation.getPriority() < 16;
    }

    /** VALUAT_33: score < 27. */
    boolean rule33Score(Valuation valuation) {
        return valuation.getScore() < 27;
    }

    /** VALUAT_34: ratePercent >= 5.85. */
    boolean rule34RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("5.85")) >= 0;
    }

    /** VALUAT_35: attempts >= 38. */
    boolean rule35Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 38;
    }

    /** VALUAT_36: feeAmount < 500. */
    boolean rule36FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_37: amount >= 5000. */
    boolean rule37Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_38: term < 24. */
    boolean rule38Term(Valuation valuation) {
        return valuation.getTerm() < 24;
    }

    /** VALUAT_39: limitAmount < 25000. */
    boolean rule39LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_40: priority < 23. */
    boolean rule40Priority(Valuation valuation) {
        return valuation.getPriority() < 23;
    }

    /** VALUAT_41: score >= 11. */
    boolean rule41Score(Valuation valuation) {
        return valuation.getScore() >= 11;
    }

    /** VALUAT_42: ratePercent >= 16.53. */
    boolean rule42RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.53")) >= 0;
    }

    /** VALUAT_43: attempts > 31. */
    boolean rule43Attempts(Valuation valuation) {
        return valuation.getAttempts() > 31;
    }

    /** VALUAT_44: feeAmount > 10000. */
    boolean rule44FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_45: amount < 25000. */
    boolean rule45Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_46: term >= 3. */
    boolean rule46Term(Valuation valuation) {
        return valuation.getTerm() >= 3;
    }

    /** VALUAT_47: limitAmount >= 5000. */
    boolean rule47LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_48: priority > 36. */
    boolean rule48Priority(Valuation valuation) {
        return valuation.getPriority() > 36;
    }

    /** VALUAT_49: score >= 17. */
    boolean rule49Score(Valuation valuation) {
        return valuation.getScore() >= 17;
    }

    /** VALUAT_50: ratePercent >= 5.3. */
    boolean rule50RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("5.3")) >= 0;
    }

    /** VALUAT_51: attempts > 33. */
    boolean rule51Attempts(Valuation valuation) {
        return valuation.getAttempts() > 33;
    }

    /** VALUAT_52: feeAmount >= 5000. */
    boolean rule52FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_53: amount < 1000. */
    boolean rule53Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_54: term > 25. */
    boolean rule54Term(Valuation valuation) {
        return valuation.getTerm() > 25;
    }

    /** VALUAT_55: limitAmount < 25000. */
    boolean rule55LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_56: priority >= 13. */
    boolean rule56Priority(Valuation valuation) {
        return valuation.getPriority() >= 13;
    }

    /** VALUAT_57: score < 38. */
    boolean rule57Score(Valuation valuation) {
        return valuation.getScore() < 38;
    }

    /** VALUAT_58: ratePercent > 17.42. */
    boolean rule58RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("17.42")) > 0;
    }

    /** VALUAT_59: attempts > 35. */
    boolean rule59Attempts(Valuation valuation) {
        return valuation.getAttempts() > 35;
    }

    /** VALUAT_60: feeAmount < 25000. */
    boolean rule60FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_61: amount < 5000. */
    boolean rule61Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_62: term >= 20. */
    boolean rule62Term(Valuation valuation) {
        return valuation.getTerm() >= 20;
    }

    /** VALUAT_63: limitAmount < 2500. */
    boolean rule63LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_64: priority < 6. */
    boolean rule64Priority(Valuation valuation) {
        return valuation.getPriority() < 6;
    }

    /** VALUAT_65: score >= 3. */
    boolean rule65Score(Valuation valuation) {
        return valuation.getScore() >= 3;
    }

    /** VALUAT_66: ratePercent > 4.85. */
    boolean rule66RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("4.85")) > 0;
    }

    /** VALUAT_67: attempts >= 28. */
    boolean rule67Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 28;
    }

    /** VALUAT_68: feeAmount >= 250. */
    boolean rule68FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_69: amount < 10000. */
    boolean rule69Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_70: term > 40. */
    boolean rule70Term(Valuation valuation) {
        return valuation.getTerm() > 40;
    }

    /** VALUAT_71: limitAmount > 10000. */
    boolean rule71LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_72: priority > 32. */
    boolean rule72Priority(Valuation valuation) {
        return valuation.getPriority() > 32;
    }

    /** VALUAT_73: score < 36. */
    boolean rule73Score(Valuation valuation) {
        return valuation.getScore() < 36;
    }

    /** VALUAT_74: ratePercent >= 16.26. */
    boolean rule74RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.26")) >= 0;
    }

    /** VALUAT_75: attempts > 26. */
    boolean rule75Attempts(Valuation valuation) {
        return valuation.getAttempts() > 26;
    }

    /** VALUAT_76: feeAmount < 250. */
    boolean rule76FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_77: amount > 1000. */
    boolean rule77Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_78: term < 7. */
    boolean rule78Term(Valuation valuation) {
        return valuation.getTerm() < 7;
    }

    /** VALUAT_79: limitAmount < 2500. */
    boolean rule79LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_80: priority > 36. */
    boolean rule80Priority(Valuation valuation) {
        return valuation.getPriority() > 36;
    }

    /** VALUAT_81: score > 36. */
    boolean rule81Score(Valuation valuation) {
        return valuation.getScore() > 36;
    }

    /** VALUAT_82: ratePercent >= 13.11. */
    boolean rule82RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("13.11")) >= 0;
    }

    /** VALUAT_83: attempts < 24. */
    boolean rule83Attempts(Valuation valuation) {
        return valuation.getAttempts() < 24;
    }

    /** VALUAT_84: feeAmount >= 10000. */
    boolean rule84FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_85: amount > 25000. */
    boolean rule85Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_86: term >= 5. */
    boolean rule86Term(Valuation valuation) {
        return valuation.getTerm() >= 5;
    }

    /** VALUAT_87: limitAmount > 1000. */
    boolean rule87LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_88: priority < 4. */
    boolean rule88Priority(Valuation valuation) {
        return valuation.getPriority() < 4;
    }

    /** VALUAT_89: score >= 33. */
    boolean rule89Score(Valuation valuation) {
        return valuation.getScore() >= 33;
    }

    /** VALUAT_90: ratePercent < 11.89. */
    boolean rule90RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("11.89")) < 0;
    }

    /** VALUAT_91: attempts < 17. */
    boolean rule91Attempts(Valuation valuation) {
        return valuation.getAttempts() < 17;
    }

    /** VALUAT_92: feeAmount > 500. */
    boolean rule92FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_93: amount < 2500. */
    boolean rule93Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_94: term < 5. */
    boolean rule94Term(Valuation valuation) {
        return valuation.getTerm() < 5;
    }

    /** VALUAT_95: limitAmount >= 1000. */
    boolean rule95LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_96: priority > 34. */
    boolean rule96Priority(Valuation valuation) {
        return valuation.getPriority() > 34;
    }

    /** VALUAT_97: score > 13. */
    boolean rule97Score(Valuation valuation) {
        return valuation.getScore() > 13;
    }

    /** VALUAT_98: ratePercent > 22.81. */
    boolean rule98RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("22.81")) > 0;
    }
}

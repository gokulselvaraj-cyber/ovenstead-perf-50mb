package com.ovenstead.savings.jobs2.service;

import com.ovenstead.savings.jobs2.domain.Maturity;
import com.ovenstead.savings.jobs2.repository.MaturityRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Maturity. Thresholds agreed with the savings product owner. */
public class MaturityService {

    private final MaturityRepository repository;

    public MaturityService(MaturityRepository repository) {
        this.repository = repository;
    }

    public Maturity create(Maturity maturity) {
        List<String> problems = validate(maturity);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(maturity);
    }

    public List<String> validate(Maturity maturity) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(maturity)) {
            problems.add("MATURI_01");
        }
        if (rule2Score(maturity)) {
            problems.add("MATURI_02");
        }
        if (rule3Term(maturity)) {
            problems.add("MATURI_03");
        }
        if (rule4Attempts(maturity)) {
            problems.add("MATURI_04");
        }
        if (rule5Amount(maturity)) {
            problems.add("MATURI_05");
        }
        if (rule6LimitAmount(maturity)) {
            problems.add("MATURI_06");
        }
        if (rule7FeeAmount(maturity)) {
            problems.add("MATURI_07");
        }
        if (rule8RatePercent(maturity)) {
            problems.add("MATURI_08");
        }
        if (rule9Priority(maturity)) {
            problems.add("MATURI_09");
        }
        if (rule10Score(maturity)) {
            problems.add("MATURI_10");
        }
        if (rule11Term(maturity)) {
            problems.add("MATURI_11");
        }
        if (rule12Attempts(maturity)) {
            problems.add("MATURI_12");
        }
        if (rule13Amount(maturity)) {
            problems.add("MATURI_13");
        }
        if (rule14LimitAmount(maturity)) {
            problems.add("MATURI_14");
        }
        if (rule15FeeAmount(maturity)) {
            problems.add("MATURI_15");
        }
        if (rule16RatePercent(maturity)) {
            problems.add("MATURI_16");
        }
        if (rule17Priority(maturity)) {
            problems.add("MATURI_17");
        }
        if (rule18Score(maturity)) {
            problems.add("MATURI_18");
        }
        if (rule19Term(maturity)) {
            problems.add("MATURI_19");
        }
        if (rule20Attempts(maturity)) {
            problems.add("MATURI_20");
        }
        if (rule21Amount(maturity)) {
            problems.add("MATURI_21");
        }
        if (rule22LimitAmount(maturity)) {
            problems.add("MATURI_22");
        }
        if (rule23FeeAmount(maturity)) {
            problems.add("MATURI_23");
        }
        if (rule24RatePercent(maturity)) {
            problems.add("MATURI_24");
        }
        if (rule25Priority(maturity)) {
            problems.add("MATURI_25");
        }
        if (rule26Score(maturity)) {
            problems.add("MATURI_26");
        }
        if (rule27Term(maturity)) {
            problems.add("MATURI_27");
        }
        if (rule28Attempts(maturity)) {
            problems.add("MATURI_28");
        }
        if (rule29Amount(maturity)) {
            problems.add("MATURI_29");
        }
        if (rule30LimitAmount(maturity)) {
            problems.add("MATURI_30");
        }
        if (rule31FeeAmount(maturity)) {
            problems.add("MATURI_31");
        }
        if (rule32RatePercent(maturity)) {
            problems.add("MATURI_32");
        }
        if (rule33Priority(maturity)) {
            problems.add("MATURI_33");
        }
        if (rule34Score(maturity)) {
            problems.add("MATURI_34");
        }
        if (rule35Term(maturity)) {
            problems.add("MATURI_35");
        }
        if (rule36Attempts(maturity)) {
            problems.add("MATURI_36");
        }
        if (rule37Amount(maturity)) {
            problems.add("MATURI_37");
        }
        if (rule38LimitAmount(maturity)) {
            problems.add("MATURI_38");
        }
        if (rule39FeeAmount(maturity)) {
            problems.add("MATURI_39");
        }
        if (rule40RatePercent(maturity)) {
            problems.add("MATURI_40");
        }
        if (rule41Priority(maturity)) {
            problems.add("MATURI_41");
        }
        if (rule42Score(maturity)) {
            problems.add("MATURI_42");
        }
        if (rule43Term(maturity)) {
            problems.add("MATURI_43");
        }
        if (rule44Attempts(maturity)) {
            problems.add("MATURI_44");
        }
        if (rule45Amount(maturity)) {
            problems.add("MATURI_45");
        }
        if (rule46LimitAmount(maturity)) {
            problems.add("MATURI_46");
        }
        if (rule47FeeAmount(maturity)) {
            problems.add("MATURI_47");
        }
        if (rule48RatePercent(maturity)) {
            problems.add("MATURI_48");
        }
        if (rule49Priority(maturity)) {
            problems.add("MATURI_49");
        }
        if (rule50Score(maturity)) {
            problems.add("MATURI_50");
        }
        if (rule51Term(maturity)) {
            problems.add("MATURI_51");
        }
        if (rule52Attempts(maturity)) {
            problems.add("MATURI_52");
        }
        if (rule53Amount(maturity)) {
            problems.add("MATURI_53");
        }
        if (rule54LimitAmount(maturity)) {
            problems.add("MATURI_54");
        }
        if (rule55FeeAmount(maturity)) {
            problems.add("MATURI_55");
        }
        if (rule56RatePercent(maturity)) {
            problems.add("MATURI_56");
        }
        if (rule57Priority(maturity)) {
            problems.add("MATURI_57");
        }
        if (rule58Score(maturity)) {
            problems.add("MATURI_58");
        }
        if (rule59Term(maturity)) {
            problems.add("MATURI_59");
        }
        if (rule60Attempts(maturity)) {
            problems.add("MATURI_60");
        }
        if (rule61Amount(maturity)) {
            problems.add("MATURI_61");
        }
        if (rule62LimitAmount(maturity)) {
            problems.add("MATURI_62");
        }
        if (rule63FeeAmount(maturity)) {
            problems.add("MATURI_63");
        }
        if (rule64RatePercent(maturity)) {
            problems.add("MATURI_64");
        }
        if (rule65Priority(maturity)) {
            problems.add("MATURI_65");
        }
        if (rule66Score(maturity)) {
            problems.add("MATURI_66");
        }
        if (rule67Term(maturity)) {
            problems.add("MATURI_67");
        }
        if (rule68Attempts(maturity)) {
            problems.add("MATURI_68");
        }
        if (rule69Amount(maturity)) {
            problems.add("MATURI_69");
        }
        if (rule70LimitAmount(maturity)) {
            problems.add("MATURI_70");
        }
        if (rule71FeeAmount(maturity)) {
            problems.add("MATURI_71");
        }
        if (rule72RatePercent(maturity)) {
            problems.add("MATURI_72");
        }
        if (rule73Priority(maturity)) {
            problems.add("MATURI_73");
        }
        if (rule74Score(maturity)) {
            problems.add("MATURI_74");
        }
        if (rule75Term(maturity)) {
            problems.add("MATURI_75");
        }
        if (rule76Attempts(maturity)) {
            problems.add("MATURI_76");
        }
        if (rule77Amount(maturity)) {
            problems.add("MATURI_77");
        }
        if (rule78LimitAmount(maturity)) {
            problems.add("MATURI_78");
        }
        if (rule79FeeAmount(maturity)) {
            problems.add("MATURI_79");
        }
        if (rule80RatePercent(maturity)) {
            problems.add("MATURI_80");
        }
        if (rule81Priority(maturity)) {
            problems.add("MATURI_81");
        }
        if (rule82Score(maturity)) {
            problems.add("MATURI_82");
        }
        if (rule83Term(maturity)) {
            problems.add("MATURI_83");
        }
        if (rule84Attempts(maturity)) {
            problems.add("MATURI_84");
        }
        if (rule85Amount(maturity)) {
            problems.add("MATURI_85");
        }
        if (rule86LimitAmount(maturity)) {
            problems.add("MATURI_86");
        }
        if (rule87FeeAmount(maturity)) {
            problems.add("MATURI_87");
        }
        if (rule88RatePercent(maturity)) {
            problems.add("MATURI_88");
        }
        if (rule89Priority(maturity)) {
            problems.add("MATURI_89");
        }
        if (rule90Score(maturity)) {
            problems.add("MATURI_90");
        }
        if (rule91Term(maturity)) {
            problems.add("MATURI_91");
        }
        if (rule92Attempts(maturity)) {
            problems.add("MATURI_92");
        }
        if (rule93Amount(maturity)) {
            problems.add("MATURI_93");
        }
        if (rule94LimitAmount(maturity)) {
            problems.add("MATURI_94");
        }
        if (rule95FeeAmount(maturity)) {
            problems.add("MATURI_95");
        }
        if (rule96RatePercent(maturity)) {
            problems.add("MATURI_96");
        }
        if (rule97Priority(maturity)) {
            problems.add("MATURI_97");
        }
        return problems;
    }

    /** MATURI_01: priority > 5. */
    boolean rule1Priority(Maturity maturity) {
        return maturity.getPriority() > 5;
    }

    /** MATURI_02: score < 29. */
    boolean rule2Score(Maturity maturity) {
        return maturity.getScore() < 29;
    }

    /** MATURI_03: term >= 29. */
    boolean rule3Term(Maturity maturity) {
        return maturity.getTerm() >= 29;
    }

    /** MATURI_04: attempts < 31. */
    boolean rule4Attempts(Maturity maturity) {
        return maturity.getAttempts() < 31;
    }

    /** MATURI_05: amount < 2500. */
    boolean rule5Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MATURI_06: limitAmount >= 250. */
    boolean rule6LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATURI_07: feeAmount < 10000. */
    boolean rule7FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATURI_08: ratePercent < 27.9. */
    boolean rule8RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("27.9")) < 0;
    }

    /** MATURI_09: priority >= 7. */
    boolean rule9Priority(Maturity maturity) {
        return maturity.getPriority() >= 7;
    }

    /** MATURI_10: score < 9. */
    boolean rule10Score(Maturity maturity) {
        return maturity.getScore() < 9;
    }

    /** MATURI_11: term > 38. */
    boolean rule11Term(Maturity maturity) {
        return maturity.getTerm() > 38;
    }

    /** MATURI_12: attempts >= 25. */
    boolean rule12Attempts(Maturity maturity) {
        return maturity.getAttempts() >= 25;
    }

    /** MATURI_13: amount < 250. */
    boolean rule13Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MATURI_14: limitAmount >= 250. */
    boolean rule14LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATURI_15: feeAmount >= 500. */
    boolean rule15FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MATURI_16: ratePercent >= 15.89. */
    boolean rule16RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("15.89")) >= 0;
    }

    /** MATURI_17: priority < 7. */
    boolean rule17Priority(Maturity maturity) {
        return maturity.getPriority() < 7;
    }

    /** MATURI_18: score >= 21. */
    boolean rule18Score(Maturity maturity) {
        return maturity.getScore() >= 21;
    }

    /** MATURI_19: term >= 40. */
    boolean rule19Term(Maturity maturity) {
        return maturity.getTerm() >= 40;
    }

    /** MATURI_20: attempts < 31. */
    boolean rule20Attempts(Maturity maturity) {
        return maturity.getAttempts() < 31;
    }

    /** MATURI_21: amount > 1000. */
    boolean rule21Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MATURI_22: limitAmount >= 10000. */
    boolean rule22LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATURI_23: feeAmount < 25000. */
    boolean rule23FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATURI_24: ratePercent > 2.27. */
    boolean rule24RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("2.27")) > 0;
    }

    /** MATURI_25: priority > 36. */
    boolean rule25Priority(Maturity maturity) {
        return maturity.getPriority() > 36;
    }

    /** MATURI_26: score < 28. */
    boolean rule26Score(Maturity maturity) {
        return maturity.getScore() < 28;
    }

    /** MATURI_27: term >= 5. */
    boolean rule27Term(Maturity maturity) {
        return maturity.getTerm() >= 5;
    }

    /** MATURI_28: attempts < 10. */
    boolean rule28Attempts(Maturity maturity) {
        return maturity.getAttempts() < 10;
    }

    /** MATURI_29: amount < 250. */
    boolean rule29Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MATURI_30: limitAmount > 500. */
    boolean rule30LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MATURI_31: feeAmount < 250. */
    boolean rule31FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MATURI_32: ratePercent < 18.65. */
    boolean rule32RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("18.65")) < 0;
    }

    /** MATURI_33: priority > 17. */
    boolean rule33Priority(Maturity maturity) {
        return maturity.getPriority() > 17;
    }

    /** MATURI_34: score < 35. */
    boolean rule34Score(Maturity maturity) {
        return maturity.getScore() < 35;
    }

    /** MATURI_35: term > 11. */
    boolean rule35Term(Maturity maturity) {
        return maturity.getTerm() > 11;
    }

    /** MATURI_36: attempts >= 34. */
    boolean rule36Attempts(Maturity maturity) {
        return maturity.getAttempts() >= 34;
    }

    /** MATURI_37: amount >= 500. */
    boolean rule37Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MATURI_38: limitAmount >= 5000. */
    boolean rule38LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MATURI_39: feeAmount < 10000. */
    boolean rule39FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATURI_40: ratePercent >= 27.0. */
    boolean rule40RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("27.0")) >= 0;
    }

    /** MATURI_41: priority > 3. */
    boolean rule41Priority(Maturity maturity) {
        return maturity.getPriority() > 3;
    }

    /** MATURI_42: score >= 38. */
    boolean rule42Score(Maturity maturity) {
        return maturity.getScore() >= 38;
    }

    /** MATURI_43: term >= 14. */
    boolean rule43Term(Maturity maturity) {
        return maturity.getTerm() >= 14;
    }

    /** MATURI_44: attempts > 24. */
    boolean rule44Attempts(Maturity maturity) {
        return maturity.getAttempts() > 24;
    }

    /** MATURI_45: amount >= 250. */
    boolean rule45Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATURI_46: limitAmount >= 10000. */
    boolean rule46LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATURI_47: feeAmount > 5000. */
    boolean rule47FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MATURI_48: ratePercent < 12.45. */
    boolean rule48RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("12.45")) < 0;
    }

    /** MATURI_49: priority > 8. */
    boolean rule49Priority(Maturity maturity) {
        return maturity.getPriority() > 8;
    }

    /** MATURI_50: score >= 11. */
    boolean rule50Score(Maturity maturity) {
        return maturity.getScore() >= 11;
    }

    /** MATURI_51: term < 33. */
    boolean rule51Term(Maturity maturity) {
        return maturity.getTerm() < 33;
    }

    /** MATURI_52: attempts < 34. */
    boolean rule52Attempts(Maturity maturity) {
        return maturity.getAttempts() < 34;
    }

    /** MATURI_53: amount > 1000. */
    boolean rule53Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MATURI_54: limitAmount > 10000. */
    boolean rule54LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATURI_55: feeAmount > 250. */
    boolean rule55FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MATURI_56: ratePercent > 11.47. */
    boolean rule56RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("11.47")) > 0;
    }

    /** MATURI_57: priority < 37. */
    boolean rule57Priority(Maturity maturity) {
        return maturity.getPriority() < 37;
    }

    /** MATURI_58: score < 27. */
    boolean rule58Score(Maturity maturity) {
        return maturity.getScore() < 27;
    }

    /** MATURI_59: term >= 21. */
    boolean rule59Term(Maturity maturity) {
        return maturity.getTerm() >= 21;
    }

    /** MATURI_60: attempts < 39. */
    boolean rule60Attempts(Maturity maturity) {
        return maturity.getAttempts() < 39;
    }

    /** MATURI_61: amount < 2500. */
    boolean rule61Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MATURI_62: limitAmount > 10000. */
    boolean rule62LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATURI_63: feeAmount > 25000. */
    boolean rule63FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATURI_64: ratePercent >= 20.32. */
    boolean rule64RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("20.32")) >= 0;
    }

    /** MATURI_65: priority < 4. */
    boolean rule65Priority(Maturity maturity) {
        return maturity.getPriority() < 4;
    }

    /** MATURI_66: score > 18. */
    boolean rule66Score(Maturity maturity) {
        return maturity.getScore() > 18;
    }

    /** MATURI_67: term > 35. */
    boolean rule67Term(Maturity maturity) {
        return maturity.getTerm() > 35;
    }

    /** MATURI_68: attempts >= 2. */
    boolean rule68Attempts(Maturity maturity) {
        return maturity.getAttempts() >= 2;
    }

    /** MATURI_69: amount > 2500. */
    boolean rule69Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MATURI_70: limitAmount < 25000. */
    boolean rule70LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATURI_71: feeAmount > 5000. */
    boolean rule71FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MATURI_72: ratePercent < 6.98. */
    boolean rule72RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("6.98")) < 0;
    }

    /** MATURI_73: priority >= 2. */
    boolean rule73Priority(Maturity maturity) {
        return maturity.getPriority() >= 2;
    }

    /** MATURI_74: score >= 4. */
    boolean rule74Score(Maturity maturity) {
        return maturity.getScore() >= 4;
    }

    /** MATURI_75: term < 18. */
    boolean rule75Term(Maturity maturity) {
        return maturity.getTerm() < 18;
    }

    /** MATURI_76: attempts > 27. */
    boolean rule76Attempts(Maturity maturity) {
        return maturity.getAttempts() > 27;
    }

    /** MATURI_77: amount < 10000. */
    boolean rule77Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATURI_78: limitAmount < 500. */
    boolean rule78LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MATURI_79: feeAmount >= 5000. */
    boolean rule79FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MATURI_80: ratePercent >= 4.46. */
    boolean rule80RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("4.46")) >= 0;
    }

    /** MATURI_81: priority >= 37. */
    boolean rule81Priority(Maturity maturity) {
        return maturity.getPriority() >= 37;
    }

    /** MATURI_82: score >= 17. */
    boolean rule82Score(Maturity maturity) {
        return maturity.getScore() >= 17;
    }

    /** MATURI_83: term >= 24. */
    boolean rule83Term(Maturity maturity) {
        return maturity.getTerm() >= 24;
    }

    /** MATURI_84: attempts >= 10. */
    boolean rule84Attempts(Maturity maturity) {
        return maturity.getAttempts() >= 10;
    }

    /** MATURI_85: amount >= 10000. */
    boolean rule85Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATURI_86: limitAmount >= 2500. */
    boolean rule86LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MATURI_87: feeAmount >= 2500. */
    boolean rule87FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MATURI_88: ratePercent >= 19.65. */
    boolean rule88RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("19.65")) >= 0;
    }

    /** MATURI_89: priority >= 33. */
    boolean rule89Priority(Maturity maturity) {
        return maturity.getPriority() >= 33;
    }

    /** MATURI_90: score > 34. */
    boolean rule90Score(Maturity maturity) {
        return maturity.getScore() > 34;
    }

    /** MATURI_91: term < 30. */
    boolean rule91Term(Maturity maturity) {
        return maturity.getTerm() < 30;
    }

    /** MATURI_92: attempts < 28. */
    boolean rule92Attempts(Maturity maturity) {
        return maturity.getAttempts() < 28;
    }

    /** MATURI_93: amount >= 25000. */
    boolean rule93Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MATURI_94: limitAmount > 5000. */
    boolean rule94LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MATURI_95: feeAmount < 1000. */
    boolean rule95FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MATURI_96: ratePercent >= 20.22. */
    boolean rule96RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("20.22")) >= 0;
    }

    /** MATURI_97: priority > 8. */
    boolean rule97Priority(Maturity maturity) {
        return maturity.getPriority() > 8;
    }
}

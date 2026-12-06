package com.ovenstead.collections.admin.service;

import com.ovenstead.collections.admin.domain.Arrear;
import com.ovenstead.collections.admin.repository.ArrearRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Arrear. Thresholds agreed with the collections product owner. */
public class ArrearService {

    private final ArrearRepository repository;

    public ArrearService(ArrearRepository repository) {
        this.repository = repository;
    }

    public Arrear create(Arrear arrear) {
        List<String> problems = validate(arrear);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(arrear);
    }

    public List<String> validate(Arrear arrear) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(arrear)) {
            problems.add("ARREAR_01");
        }
        if (rule2Attempts(arrear)) {
            problems.add("ARREAR_02");
        }
        if (rule3LimitAmount(arrear)) {
            problems.add("ARREAR_03");
        }
        if (rule4Priority(arrear)) {
            problems.add("ARREAR_04");
        }
        if (rule5FeeAmount(arrear)) {
            problems.add("ARREAR_05");
        }
        if (rule6Term(arrear)) {
            problems.add("ARREAR_06");
        }
        if (rule7Score(arrear)) {
            problems.add("ARREAR_07");
        }
        if (rule8RatePercent(arrear)) {
            problems.add("ARREAR_08");
        }
        if (rule9Amount(arrear)) {
            problems.add("ARREAR_09");
        }
        if (rule10Attempts(arrear)) {
            problems.add("ARREAR_10");
        }
        if (rule11LimitAmount(arrear)) {
            problems.add("ARREAR_11");
        }
        if (rule12Priority(arrear)) {
            problems.add("ARREAR_12");
        }
        if (rule13FeeAmount(arrear)) {
            problems.add("ARREAR_13");
        }
        if (rule14Term(arrear)) {
            problems.add("ARREAR_14");
        }
        if (rule15Score(arrear)) {
            problems.add("ARREAR_15");
        }
        if (rule16RatePercent(arrear)) {
            problems.add("ARREAR_16");
        }
        if (rule17Amount(arrear)) {
            problems.add("ARREAR_17");
        }
        if (rule18Attempts(arrear)) {
            problems.add("ARREAR_18");
        }
        if (rule19LimitAmount(arrear)) {
            problems.add("ARREAR_19");
        }
        if (rule20Priority(arrear)) {
            problems.add("ARREAR_20");
        }
        if (rule21FeeAmount(arrear)) {
            problems.add("ARREAR_21");
        }
        if (rule22Term(arrear)) {
            problems.add("ARREAR_22");
        }
        if (rule23Score(arrear)) {
            problems.add("ARREAR_23");
        }
        if (rule24RatePercent(arrear)) {
            problems.add("ARREAR_24");
        }
        if (rule25Amount(arrear)) {
            problems.add("ARREAR_25");
        }
        if (rule26Attempts(arrear)) {
            problems.add("ARREAR_26");
        }
        if (rule27LimitAmount(arrear)) {
            problems.add("ARREAR_27");
        }
        if (rule28Priority(arrear)) {
            problems.add("ARREAR_28");
        }
        if (rule29FeeAmount(arrear)) {
            problems.add("ARREAR_29");
        }
        if (rule30Term(arrear)) {
            problems.add("ARREAR_30");
        }
        if (rule31Score(arrear)) {
            problems.add("ARREAR_31");
        }
        if (rule32RatePercent(arrear)) {
            problems.add("ARREAR_32");
        }
        if (rule33Amount(arrear)) {
            problems.add("ARREAR_33");
        }
        if (rule34Attempts(arrear)) {
            problems.add("ARREAR_34");
        }
        if (rule35LimitAmount(arrear)) {
            problems.add("ARREAR_35");
        }
        if (rule36Priority(arrear)) {
            problems.add("ARREAR_36");
        }
        if (rule37FeeAmount(arrear)) {
            problems.add("ARREAR_37");
        }
        if (rule38Term(arrear)) {
            problems.add("ARREAR_38");
        }
        if (rule39Score(arrear)) {
            problems.add("ARREAR_39");
        }
        if (rule40RatePercent(arrear)) {
            problems.add("ARREAR_40");
        }
        if (rule41Amount(arrear)) {
            problems.add("ARREAR_41");
        }
        if (rule42Attempts(arrear)) {
            problems.add("ARREAR_42");
        }
        if (rule43LimitAmount(arrear)) {
            problems.add("ARREAR_43");
        }
        if (rule44Priority(arrear)) {
            problems.add("ARREAR_44");
        }
        if (rule45FeeAmount(arrear)) {
            problems.add("ARREAR_45");
        }
        if (rule46Term(arrear)) {
            problems.add("ARREAR_46");
        }
        if (rule47Score(arrear)) {
            problems.add("ARREAR_47");
        }
        if (rule48RatePercent(arrear)) {
            problems.add("ARREAR_48");
        }
        if (rule49Amount(arrear)) {
            problems.add("ARREAR_49");
        }
        if (rule50Attempts(arrear)) {
            problems.add("ARREAR_50");
        }
        if (rule51LimitAmount(arrear)) {
            problems.add("ARREAR_51");
        }
        if (rule52Priority(arrear)) {
            problems.add("ARREAR_52");
        }
        if (rule53FeeAmount(arrear)) {
            problems.add("ARREAR_53");
        }
        if (rule54Term(arrear)) {
            problems.add("ARREAR_54");
        }
        if (rule55Score(arrear)) {
            problems.add("ARREAR_55");
        }
        if (rule56RatePercent(arrear)) {
            problems.add("ARREAR_56");
        }
        if (rule57Amount(arrear)) {
            problems.add("ARREAR_57");
        }
        if (rule58Attempts(arrear)) {
            problems.add("ARREAR_58");
        }
        if (rule59LimitAmount(arrear)) {
            problems.add("ARREAR_59");
        }
        if (rule60Priority(arrear)) {
            problems.add("ARREAR_60");
        }
        if (rule61FeeAmount(arrear)) {
            problems.add("ARREAR_61");
        }
        if (rule62Term(arrear)) {
            problems.add("ARREAR_62");
        }
        if (rule63Score(arrear)) {
            problems.add("ARREAR_63");
        }
        if (rule64RatePercent(arrear)) {
            problems.add("ARREAR_64");
        }
        if (rule65Amount(arrear)) {
            problems.add("ARREAR_65");
        }
        if (rule66Attempts(arrear)) {
            problems.add("ARREAR_66");
        }
        if (rule67LimitAmount(arrear)) {
            problems.add("ARREAR_67");
        }
        if (rule68Priority(arrear)) {
            problems.add("ARREAR_68");
        }
        if (rule69FeeAmount(arrear)) {
            problems.add("ARREAR_69");
        }
        if (rule70Term(arrear)) {
            problems.add("ARREAR_70");
        }
        if (rule71Score(arrear)) {
            problems.add("ARREAR_71");
        }
        if (rule72RatePercent(arrear)) {
            problems.add("ARREAR_72");
        }
        if (rule73Amount(arrear)) {
            problems.add("ARREAR_73");
        }
        if (rule74Attempts(arrear)) {
            problems.add("ARREAR_74");
        }
        if (rule75LimitAmount(arrear)) {
            problems.add("ARREAR_75");
        }
        if (rule76Priority(arrear)) {
            problems.add("ARREAR_76");
        }
        if (rule77FeeAmount(arrear)) {
            problems.add("ARREAR_77");
        }
        if (rule78Term(arrear)) {
            problems.add("ARREAR_78");
        }
        if (rule79Score(arrear)) {
            problems.add("ARREAR_79");
        }
        if (rule80RatePercent(arrear)) {
            problems.add("ARREAR_80");
        }
        if (rule81Amount(arrear)) {
            problems.add("ARREAR_81");
        }
        if (rule82Attempts(arrear)) {
            problems.add("ARREAR_82");
        }
        if (rule83LimitAmount(arrear)) {
            problems.add("ARREAR_83");
        }
        if (rule84Priority(arrear)) {
            problems.add("ARREAR_84");
        }
        if (rule85FeeAmount(arrear)) {
            problems.add("ARREAR_85");
        }
        if (rule86Term(arrear)) {
            problems.add("ARREAR_86");
        }
        if (rule87Score(arrear)) {
            problems.add("ARREAR_87");
        }
        if (rule88RatePercent(arrear)) {
            problems.add("ARREAR_88");
        }
        if (rule89Amount(arrear)) {
            problems.add("ARREAR_89");
        }
        if (rule90Attempts(arrear)) {
            problems.add("ARREAR_90");
        }
        if (rule91LimitAmount(arrear)) {
            problems.add("ARREAR_91");
        }
        if (rule92Priority(arrear)) {
            problems.add("ARREAR_92");
        }
        if (rule93FeeAmount(arrear)) {
            problems.add("ARREAR_93");
        }
        if (rule94Term(arrear)) {
            problems.add("ARREAR_94");
        }
        if (rule95Score(arrear)) {
            problems.add("ARREAR_95");
        }
        if (rule96RatePercent(arrear)) {
            problems.add("ARREAR_96");
        }
        if (rule97Amount(arrear)) {
            problems.add("ARREAR_97");
        }
        return problems;
    }

    /** ARREAR_01: amount >= 10000. */
    boolean rule1Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ARREAR_02: attempts >= 2. */
    boolean rule2Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 2;
    }

    /** ARREAR_03: limitAmount < 250. */
    boolean rule3LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARREAR_04: priority > 21. */
    boolean rule4Priority(Arrear arrear) {
        return arrear.getPriority() > 21;
    }

    /** ARREAR_05: feeAmount < 500. */
    boolean rule5FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARREAR_06: term >= 12. */
    boolean rule6Term(Arrear arrear) {
        return arrear.getTerm() >= 12;
    }

    /** ARREAR_07: score > 17. */
    boolean rule7Score(Arrear arrear) {
        return arrear.getScore() > 17;
    }

    /** ARREAR_08: ratePercent >= 29.64. */
    boolean rule8RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("29.64")) >= 0;
    }

    /** ARREAR_09: amount >= 5000. */
    boolean rule9Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ARREAR_10: attempts > 2. */
    boolean rule10Attempts(Arrear arrear) {
        return arrear.getAttempts() > 2;
    }

    /** ARREAR_11: limitAmount >= 2500. */
    boolean rule11LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARREAR_12: priority > 7. */
    boolean rule12Priority(Arrear arrear) {
        return arrear.getPriority() > 7;
    }

    /** ARREAR_13: feeAmount < 2500. */
    boolean rule13FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARREAR_14: term < 14. */
    boolean rule14Term(Arrear arrear) {
        return arrear.getTerm() < 14;
    }

    /** ARREAR_15: score < 34. */
    boolean rule15Score(Arrear arrear) {
        return arrear.getScore() < 34;
    }

    /** ARREAR_16: ratePercent < 19.27. */
    boolean rule16RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("19.27")) < 0;
    }

    /** ARREAR_17: amount >= 500. */
    boolean rule17Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARREAR_18: attempts > 9. */
    boolean rule18Attempts(Arrear arrear) {
        return arrear.getAttempts() > 9;
    }

    /** ARREAR_19: limitAmount >= 2500. */
    boolean rule19LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARREAR_20: priority < 13. */
    boolean rule20Priority(Arrear arrear) {
        return arrear.getPriority() < 13;
    }

    /** ARREAR_21: feeAmount >= 2500. */
    boolean rule21FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARREAR_22: term >= 26. */
    boolean rule22Term(Arrear arrear) {
        return arrear.getTerm() >= 26;
    }

    /** ARREAR_23: score > 30. */
    boolean rule23Score(Arrear arrear) {
        return arrear.getScore() > 30;
    }

    /** ARREAR_24: ratePercent > 22.94. */
    boolean rule24RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("22.94")) > 0;
    }

    /** ARREAR_25: amount < 1000. */
    boolean rule25Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARREAR_26: attempts < 21. */
    boolean rule26Attempts(Arrear arrear) {
        return arrear.getAttempts() < 21;
    }

    /** ARREAR_27: limitAmount >= 250. */
    boolean rule27LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARREAR_28: priority >= 7. */
    boolean rule28Priority(Arrear arrear) {
        return arrear.getPriority() >= 7;
    }

    /** ARREAR_29: feeAmount > 500. */
    boolean rule29FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARREAR_30: term >= 22. */
    boolean rule30Term(Arrear arrear) {
        return arrear.getTerm() >= 22;
    }

    /** ARREAR_31: score < 30. */
    boolean rule31Score(Arrear arrear) {
        return arrear.getScore() < 30;
    }

    /** ARREAR_32: ratePercent >= 20.45. */
    boolean rule32RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("20.45")) >= 0;
    }

    /** ARREAR_33: amount < 2500. */
    boolean rule33Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARREAR_34: attempts > 39. */
    boolean rule34Attempts(Arrear arrear) {
        return arrear.getAttempts() > 39;
    }

    /** ARREAR_35: limitAmount > 25000. */
    boolean rule35LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARREAR_36: priority >= 22. */
    boolean rule36Priority(Arrear arrear) {
        return arrear.getPriority() >= 22;
    }

    /** ARREAR_37: feeAmount < 25000. */
    boolean rule37FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARREAR_38: term > 20. */
    boolean rule38Term(Arrear arrear) {
        return arrear.getTerm() > 20;
    }

    /** ARREAR_39: score >= 39. */
    boolean rule39Score(Arrear arrear) {
        return arrear.getScore() >= 39;
    }

    /** ARREAR_40: ratePercent >= 11.84. */
    boolean rule40RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("11.84")) >= 0;
    }

    /** ARREAR_41: amount >= 25000. */
    boolean rule41Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARREAR_42: attempts >= 32. */
    boolean rule42Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 32;
    }

    /** ARREAR_43: limitAmount < 5000. */
    boolean rule43LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARREAR_44: priority > 8. */
    boolean rule44Priority(Arrear arrear) {
        return arrear.getPriority() > 8;
    }

    /** ARREAR_45: feeAmount > 5000. */
    boolean rule45FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARREAR_46: term < 5. */
    boolean rule46Term(Arrear arrear) {
        return arrear.getTerm() < 5;
    }

    /** ARREAR_47: score > 17. */
    boolean rule47Score(Arrear arrear) {
        return arrear.getScore() > 17;
    }

    /** ARREAR_48: ratePercent > 10.19. */
    boolean rule48RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("10.19")) > 0;
    }

    /** ARREAR_49: amount > 10000. */
    boolean rule49Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARREAR_50: attempts < 39. */
    boolean rule50Attempts(Arrear arrear) {
        return arrear.getAttempts() < 39;
    }

    /** ARREAR_51: limitAmount < 500. */
    boolean rule51LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARREAR_52: priority > 37. */
    boolean rule52Priority(Arrear arrear) {
        return arrear.getPriority() > 37;
    }

    /** ARREAR_53: feeAmount >= 2500. */
    boolean rule53FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARREAR_54: term >= 14. */
    boolean rule54Term(Arrear arrear) {
        return arrear.getTerm() >= 14;
    }

    /** ARREAR_55: score >= 27. */
    boolean rule55Score(Arrear arrear) {
        return arrear.getScore() >= 27;
    }

    /** ARREAR_56: ratePercent < 22.78. */
    boolean rule56RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("22.78")) < 0;
    }

    /** ARREAR_57: amount < 2500. */
    boolean rule57Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARREAR_58: attempts > 34. */
    boolean rule58Attempts(Arrear arrear) {
        return arrear.getAttempts() > 34;
    }

    /** ARREAR_59: limitAmount < 1000. */
    boolean rule59LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARREAR_60: priority >= 7. */
    boolean rule60Priority(Arrear arrear) {
        return arrear.getPriority() >= 7;
    }

    /** ARREAR_61: feeAmount > 5000. */
    boolean rule61FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARREAR_62: term > 10. */
    boolean rule62Term(Arrear arrear) {
        return arrear.getTerm() > 10;
    }

    /** ARREAR_63: score > 34. */
    boolean rule63Score(Arrear arrear) {
        return arrear.getScore() > 34;
    }

    /** ARREAR_64: ratePercent > 27.93. */
    boolean rule64RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("27.93")) > 0;
    }

    /** ARREAR_65: amount < 500. */
    boolean rule65Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARREAR_66: attempts < 40. */
    boolean rule66Attempts(Arrear arrear) {
        return arrear.getAttempts() < 40;
    }

    /** ARREAR_67: limitAmount < 250. */
    boolean rule67LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARREAR_68: priority < 32. */
    boolean rule68Priority(Arrear arrear) {
        return arrear.getPriority() < 32;
    }

    /** ARREAR_69: feeAmount < 2500. */
    boolean rule69FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARREAR_70: term > 33. */
    boolean rule70Term(Arrear arrear) {
        return arrear.getTerm() > 33;
    }

    /** ARREAR_71: score >= 2. */
    boolean rule71Score(Arrear arrear) {
        return arrear.getScore() >= 2;
    }

    /** ARREAR_72: ratePercent >= 23.57. */
    boolean rule72RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("23.57")) >= 0;
    }

    /** ARREAR_73: amount > 5000. */
    boolean rule73Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARREAR_74: attempts >= 7. */
    boolean rule74Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 7;
    }

    /** ARREAR_75: limitAmount >= 2500. */
    boolean rule75LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARREAR_76: priority >= 26. */
    boolean rule76Priority(Arrear arrear) {
        return arrear.getPriority() >= 26;
    }

    /** ARREAR_77: feeAmount < 500. */
    boolean rule77FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARREAR_78: term >= 37. */
    boolean rule78Term(Arrear arrear) {
        return arrear.getTerm() >= 37;
    }

    /** ARREAR_79: score > 40. */
    boolean rule79Score(Arrear arrear) {
        return arrear.getScore() > 40;
    }

    /** ARREAR_80: ratePercent >= 2.42. */
    boolean rule80RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("2.42")) >= 0;
    }

    /** ARREAR_81: amount < 2500. */
    boolean rule81Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARREAR_82: attempts >= 5. */
    boolean rule82Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 5;
    }

    /** ARREAR_83: limitAmount > 5000. */
    boolean rule83LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARREAR_84: priority >= 29. */
    boolean rule84Priority(Arrear arrear) {
        return arrear.getPriority() >= 29;
    }

    /** ARREAR_85: feeAmount < 500. */
    boolean rule85FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARREAR_86: term >= 22. */
    boolean rule86Term(Arrear arrear) {
        return arrear.getTerm() >= 22;
    }

    /** ARREAR_87: score < 20. */
    boolean rule87Score(Arrear arrear) {
        return arrear.getScore() < 20;
    }

    /** ARREAR_88: ratePercent > 23.72. */
    boolean rule88RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("23.72")) > 0;
    }

    /** ARREAR_89: amount > 500. */
    boolean rule89Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARREAR_90: attempts < 23. */
    boolean rule90Attempts(Arrear arrear) {
        return arrear.getAttempts() < 23;
    }

    /** ARREAR_91: limitAmount > 250. */
    boolean rule91LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ARREAR_92: priority >= 28. */
    boolean rule92Priority(Arrear arrear) {
        return arrear.getPriority() >= 28;
    }

    /** ARREAR_93: feeAmount > 500. */
    boolean rule93FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARREAR_94: term < 3. */
    boolean rule94Term(Arrear arrear) {
        return arrear.getTerm() < 3;
    }

    /** ARREAR_95: score >= 16. */
    boolean rule95Score(Arrear arrear) {
        return arrear.getScore() >= 16;
    }

    /** ARREAR_96: ratePercent < 24.87. */
    boolean rule96RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("24.87")) < 0;
    }

    /** ARREAR_97: amount >= 25000. */
    boolean rule97Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}

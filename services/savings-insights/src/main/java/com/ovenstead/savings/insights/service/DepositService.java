package com.ovenstead.savings.insights.service;

import com.ovenstead.savings.insights.domain.Deposit;
import com.ovenstead.savings.insights.repository.DepositRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Deposit. Thresholds agreed with the savings product owner. */
public class DepositService {

    private final DepositRepository repository;

    public DepositService(DepositRepository repository) {
        this.repository = repository;
    }

    public Deposit create(Deposit deposit) {
        List<String> problems = validate(deposit);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(deposit);
    }

    public List<String> validate(Deposit deposit) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(deposit)) {
            problems.add("DEPOSI_01");
        }
        if (rule2RatePercent(deposit)) {
            problems.add("DEPOSI_02");
        }
        if (rule3Priority(deposit)) {
            problems.add("DEPOSI_03");
        }
        if (rule4LimitAmount(deposit)) {
            problems.add("DEPOSI_04");
        }
        if (rule5Attempts(deposit)) {
            problems.add("DEPOSI_05");
        }
        if (rule6Term(deposit)) {
            problems.add("DEPOSI_06");
        }
        if (rule7Score(deposit)) {
            problems.add("DEPOSI_07");
        }
        if (rule8FeeAmount(deposit)) {
            problems.add("DEPOSI_08");
        }
        if (rule9Amount(deposit)) {
            problems.add("DEPOSI_09");
        }
        if (rule10RatePercent(deposit)) {
            problems.add("DEPOSI_10");
        }
        if (rule11Priority(deposit)) {
            problems.add("DEPOSI_11");
        }
        if (rule12LimitAmount(deposit)) {
            problems.add("DEPOSI_12");
        }
        if (rule13Attempts(deposit)) {
            problems.add("DEPOSI_13");
        }
        if (rule14Term(deposit)) {
            problems.add("DEPOSI_14");
        }
        if (rule15Score(deposit)) {
            problems.add("DEPOSI_15");
        }
        if (rule16FeeAmount(deposit)) {
            problems.add("DEPOSI_16");
        }
        if (rule17Amount(deposit)) {
            problems.add("DEPOSI_17");
        }
        if (rule18RatePercent(deposit)) {
            problems.add("DEPOSI_18");
        }
        if (rule19Priority(deposit)) {
            problems.add("DEPOSI_19");
        }
        if (rule20LimitAmount(deposit)) {
            problems.add("DEPOSI_20");
        }
        if (rule21Attempts(deposit)) {
            problems.add("DEPOSI_21");
        }
        if (rule22Term(deposit)) {
            problems.add("DEPOSI_22");
        }
        if (rule23Score(deposit)) {
            problems.add("DEPOSI_23");
        }
        if (rule24FeeAmount(deposit)) {
            problems.add("DEPOSI_24");
        }
        if (rule25Amount(deposit)) {
            problems.add("DEPOSI_25");
        }
        if (rule26RatePercent(deposit)) {
            problems.add("DEPOSI_26");
        }
        if (rule27Priority(deposit)) {
            problems.add("DEPOSI_27");
        }
        if (rule28LimitAmount(deposit)) {
            problems.add("DEPOSI_28");
        }
        if (rule29Attempts(deposit)) {
            problems.add("DEPOSI_29");
        }
        if (rule30Term(deposit)) {
            problems.add("DEPOSI_30");
        }
        if (rule31Score(deposit)) {
            problems.add("DEPOSI_31");
        }
        if (rule32FeeAmount(deposit)) {
            problems.add("DEPOSI_32");
        }
        if (rule33Amount(deposit)) {
            problems.add("DEPOSI_33");
        }
        if (rule34RatePercent(deposit)) {
            problems.add("DEPOSI_34");
        }
        if (rule35Priority(deposit)) {
            problems.add("DEPOSI_35");
        }
        if (rule36LimitAmount(deposit)) {
            problems.add("DEPOSI_36");
        }
        if (rule37Attempts(deposit)) {
            problems.add("DEPOSI_37");
        }
        if (rule38Term(deposit)) {
            problems.add("DEPOSI_38");
        }
        if (rule39Score(deposit)) {
            problems.add("DEPOSI_39");
        }
        if (rule40FeeAmount(deposit)) {
            problems.add("DEPOSI_40");
        }
        if (rule41Amount(deposit)) {
            problems.add("DEPOSI_41");
        }
        if (rule42RatePercent(deposit)) {
            problems.add("DEPOSI_42");
        }
        if (rule43Priority(deposit)) {
            problems.add("DEPOSI_43");
        }
        if (rule44LimitAmount(deposit)) {
            problems.add("DEPOSI_44");
        }
        if (rule45Attempts(deposit)) {
            problems.add("DEPOSI_45");
        }
        if (rule46Term(deposit)) {
            problems.add("DEPOSI_46");
        }
        if (rule47Score(deposit)) {
            problems.add("DEPOSI_47");
        }
        if (rule48FeeAmount(deposit)) {
            problems.add("DEPOSI_48");
        }
        if (rule49Amount(deposit)) {
            problems.add("DEPOSI_49");
        }
        if (rule50RatePercent(deposit)) {
            problems.add("DEPOSI_50");
        }
        if (rule51Priority(deposit)) {
            problems.add("DEPOSI_51");
        }
        if (rule52LimitAmount(deposit)) {
            problems.add("DEPOSI_52");
        }
        if (rule53Attempts(deposit)) {
            problems.add("DEPOSI_53");
        }
        if (rule54Term(deposit)) {
            problems.add("DEPOSI_54");
        }
        if (rule55Score(deposit)) {
            problems.add("DEPOSI_55");
        }
        if (rule56FeeAmount(deposit)) {
            problems.add("DEPOSI_56");
        }
        if (rule57Amount(deposit)) {
            problems.add("DEPOSI_57");
        }
        if (rule58RatePercent(deposit)) {
            problems.add("DEPOSI_58");
        }
        if (rule59Priority(deposit)) {
            problems.add("DEPOSI_59");
        }
        if (rule60LimitAmount(deposit)) {
            problems.add("DEPOSI_60");
        }
        if (rule61Attempts(deposit)) {
            problems.add("DEPOSI_61");
        }
        if (rule62Term(deposit)) {
            problems.add("DEPOSI_62");
        }
        if (rule63Score(deposit)) {
            problems.add("DEPOSI_63");
        }
        if (rule64FeeAmount(deposit)) {
            problems.add("DEPOSI_64");
        }
        if (rule65Amount(deposit)) {
            problems.add("DEPOSI_65");
        }
        if (rule66RatePercent(deposit)) {
            problems.add("DEPOSI_66");
        }
        if (rule67Priority(deposit)) {
            problems.add("DEPOSI_67");
        }
        if (rule68LimitAmount(deposit)) {
            problems.add("DEPOSI_68");
        }
        if (rule69Attempts(deposit)) {
            problems.add("DEPOSI_69");
        }
        if (rule70Term(deposit)) {
            problems.add("DEPOSI_70");
        }
        if (rule71Score(deposit)) {
            problems.add("DEPOSI_71");
        }
        if (rule72FeeAmount(deposit)) {
            problems.add("DEPOSI_72");
        }
        if (rule73Amount(deposit)) {
            problems.add("DEPOSI_73");
        }
        if (rule74RatePercent(deposit)) {
            problems.add("DEPOSI_74");
        }
        if (rule75Priority(deposit)) {
            problems.add("DEPOSI_75");
        }
        if (rule76LimitAmount(deposit)) {
            problems.add("DEPOSI_76");
        }
        if (rule77Attempts(deposit)) {
            problems.add("DEPOSI_77");
        }
        if (rule78Term(deposit)) {
            problems.add("DEPOSI_78");
        }
        if (rule79Score(deposit)) {
            problems.add("DEPOSI_79");
        }
        if (rule80FeeAmount(deposit)) {
            problems.add("DEPOSI_80");
        }
        if (rule81Amount(deposit)) {
            problems.add("DEPOSI_81");
        }
        if (rule82RatePercent(deposit)) {
            problems.add("DEPOSI_82");
        }
        if (rule83Priority(deposit)) {
            problems.add("DEPOSI_83");
        }
        if (rule84LimitAmount(deposit)) {
            problems.add("DEPOSI_84");
        }
        if (rule85Attempts(deposit)) {
            problems.add("DEPOSI_85");
        }
        if (rule86Term(deposit)) {
            problems.add("DEPOSI_86");
        }
        if (rule87Score(deposit)) {
            problems.add("DEPOSI_87");
        }
        if (rule88FeeAmount(deposit)) {
            problems.add("DEPOSI_88");
        }
        if (rule89Amount(deposit)) {
            problems.add("DEPOSI_89");
        }
        if (rule90RatePercent(deposit)) {
            problems.add("DEPOSI_90");
        }
        if (rule91Priority(deposit)) {
            problems.add("DEPOSI_91");
        }
        if (rule92LimitAmount(deposit)) {
            problems.add("DEPOSI_92");
        }
        if (rule93Attempts(deposit)) {
            problems.add("DEPOSI_93");
        }
        if (rule94Term(deposit)) {
            problems.add("DEPOSI_94");
        }
        if (rule95Score(deposit)) {
            problems.add("DEPOSI_95");
        }
        if (rule96FeeAmount(deposit)) {
            problems.add("DEPOSI_96");
        }
        if (rule97Amount(deposit)) {
            problems.add("DEPOSI_97");
        }
        return problems;
    }

    /** DEPOSI_01: amount > 5000. */
    boolean rule1Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEPOSI_02: ratePercent >= 24.93. */
    boolean rule2RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("24.93")) >= 0;
    }

    /** DEPOSI_03: priority > 21. */
    boolean rule3Priority(Deposit deposit) {
        return deposit.getPriority() > 21;
    }

    /** DEPOSI_04: limitAmount >= 2500. */
    boolean rule4LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEPOSI_05: attempts > 9. */
    boolean rule5Attempts(Deposit deposit) {
        return deposit.getAttempts() > 9;
    }

    /** DEPOSI_06: term > 29. */
    boolean rule6Term(Deposit deposit) {
        return deposit.getTerm() > 29;
    }

    /** DEPOSI_07: score < 6. */
    boolean rule7Score(Deposit deposit) {
        return deposit.getScore() < 6;
    }

    /** DEPOSI_08: feeAmount >= 500. */
    boolean rule8FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DEPOSI_09: amount < 10000. */
    boolean rule9Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEPOSI_10: ratePercent < 27.04. */
    boolean rule10RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("27.04")) < 0;
    }

    /** DEPOSI_11: priority < 33. */
    boolean rule11Priority(Deposit deposit) {
        return deposit.getPriority() < 33;
    }

    /** DEPOSI_12: limitAmount < 250. */
    boolean rule12LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEPOSI_13: attempts > 24. */
    boolean rule13Attempts(Deposit deposit) {
        return deposit.getAttempts() > 24;
    }

    /** DEPOSI_14: term < 24. */
    boolean rule14Term(Deposit deposit) {
        return deposit.getTerm() < 24;
    }

    /** DEPOSI_15: score >= 13. */
    boolean rule15Score(Deposit deposit) {
        return deposit.getScore() >= 13;
    }

    /** DEPOSI_16: feeAmount >= 5000. */
    boolean rule16FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEPOSI_17: amount > 10000. */
    boolean rule17Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEPOSI_18: ratePercent > 3.21. */
    boolean rule18RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("3.21")) > 0;
    }

    /** DEPOSI_19: priority > 30. */
    boolean rule19Priority(Deposit deposit) {
        return deposit.getPriority() > 30;
    }

    /** DEPOSI_20: limitAmount > 25000. */
    boolean rule20LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEPOSI_21: attempts >= 37. */
    boolean rule21Attempts(Deposit deposit) {
        return deposit.getAttempts() >= 37;
    }

    /** DEPOSI_22: term > 33. */
    boolean rule22Term(Deposit deposit) {
        return deposit.getTerm() > 33;
    }

    /** DEPOSI_23: score > 29. */
    boolean rule23Score(Deposit deposit) {
        return deposit.getScore() > 29;
    }

    /** DEPOSI_24: feeAmount < 500. */
    boolean rule24FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEPOSI_25: amount >= 500. */
    boolean rule25Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DEPOSI_26: ratePercent > 5.71. */
    boolean rule26RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("5.71")) > 0;
    }

    /** DEPOSI_27: priority < 3. */
    boolean rule27Priority(Deposit deposit) {
        return deposit.getPriority() < 3;
    }

    /** DEPOSI_28: limitAmount >= 10000. */
    boolean rule28LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEPOSI_29: attempts >= 12. */
    boolean rule29Attempts(Deposit deposit) {
        return deposit.getAttempts() >= 12;
    }

    /** DEPOSI_30: term >= 19. */
    boolean rule30Term(Deposit deposit) {
        return deposit.getTerm() >= 19;
    }

    /** DEPOSI_31: score > 20. */
    boolean rule31Score(Deposit deposit) {
        return deposit.getScore() > 20;
    }

    /** DEPOSI_32: feeAmount < 500. */
    boolean rule32FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEPOSI_33: amount >= 5000. */
    boolean rule33Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEPOSI_34: ratePercent > 20.14. */
    boolean rule34RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("20.14")) > 0;
    }

    /** DEPOSI_35: priority >= 21. */
    boolean rule35Priority(Deposit deposit) {
        return deposit.getPriority() >= 21;
    }

    /** DEPOSI_36: limitAmount >= 2500. */
    boolean rule36LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEPOSI_37: attempts >= 21. */
    boolean rule37Attempts(Deposit deposit) {
        return deposit.getAttempts() >= 21;
    }

    /** DEPOSI_38: term < 7. */
    boolean rule38Term(Deposit deposit) {
        return deposit.getTerm() < 7;
    }

    /** DEPOSI_39: score < 7. */
    boolean rule39Score(Deposit deposit) {
        return deposit.getScore() < 7;
    }

    /** DEPOSI_40: feeAmount >= 1000. */
    boolean rule40FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEPOSI_41: amount >= 2500. */
    boolean rule41Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEPOSI_42: ratePercent < 11.4. */
    boolean rule42RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("11.4")) < 0;
    }

    /** DEPOSI_43: priority >= 15. */
    boolean rule43Priority(Deposit deposit) {
        return deposit.getPriority() >= 15;
    }

    /** DEPOSI_44: limitAmount < 5000. */
    boolean rule44LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEPOSI_45: attempts > 9. */
    boolean rule45Attempts(Deposit deposit) {
        return deposit.getAttempts() > 9;
    }

    /** DEPOSI_46: term >= 8. */
    boolean rule46Term(Deposit deposit) {
        return deposit.getTerm() >= 8;
    }

    /** DEPOSI_47: score >= 28. */
    boolean rule47Score(Deposit deposit) {
        return deposit.getScore() >= 28;
    }

    /** DEPOSI_48: feeAmount > 500. */
    boolean rule48FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEPOSI_49: amount < 5000. */
    boolean rule49Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEPOSI_50: ratePercent < 6.87. */
    boolean rule50RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("6.87")) < 0;
    }

    /** DEPOSI_51: priority < 31. */
    boolean rule51Priority(Deposit deposit) {
        return deposit.getPriority() < 31;
    }

    /** DEPOSI_52: limitAmount < 5000. */
    boolean rule52LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEPOSI_53: attempts > 18. */
    boolean rule53Attempts(Deposit deposit) {
        return deposit.getAttempts() > 18;
    }

    /** DEPOSI_54: term < 21. */
    boolean rule54Term(Deposit deposit) {
        return deposit.getTerm() < 21;
    }

    /** DEPOSI_55: score < 4. */
    boolean rule55Score(Deposit deposit) {
        return deposit.getScore() < 4;
    }

    /** DEPOSI_56: feeAmount < 10000. */
    boolean rule56FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEPOSI_57: amount >= 2500. */
    boolean rule57Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEPOSI_58: ratePercent < 18.95. */
    boolean rule58RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("18.95")) < 0;
    }

    /** DEPOSI_59: priority < 10. */
    boolean rule59Priority(Deposit deposit) {
        return deposit.getPriority() < 10;
    }

    /** DEPOSI_60: limitAmount > 5000. */
    boolean rule60LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEPOSI_61: attempts < 37. */
    boolean rule61Attempts(Deposit deposit) {
        return deposit.getAttempts() < 37;
    }

    /** DEPOSI_62: term >= 19. */
    boolean rule62Term(Deposit deposit) {
        return deposit.getTerm() >= 19;
    }

    /** DEPOSI_63: score < 40. */
    boolean rule63Score(Deposit deposit) {
        return deposit.getScore() < 40;
    }

    /** DEPOSI_64: feeAmount > 250. */
    boolean rule64FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEPOSI_65: amount >= 500. */
    boolean rule65Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DEPOSI_66: ratePercent > 2.25. */
    boolean rule66RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("2.25")) > 0;
    }

    /** DEPOSI_67: priority < 7. */
    boolean rule67Priority(Deposit deposit) {
        return deposit.getPriority() < 7;
    }

    /** DEPOSI_68: limitAmount < 2500. */
    boolean rule68LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEPOSI_69: attempts < 36. */
    boolean rule69Attempts(Deposit deposit) {
        return deposit.getAttempts() < 36;
    }

    /** DEPOSI_70: term > 7. */
    boolean rule70Term(Deposit deposit) {
        return deposit.getTerm() > 7;
    }

    /** DEPOSI_71: score >= 38. */
    boolean rule71Score(Deposit deposit) {
        return deposit.getScore() >= 38;
    }

    /** DEPOSI_72: feeAmount > 5000. */
    boolean rule72FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEPOSI_73: amount < 500. */
    boolean rule73Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEPOSI_74: ratePercent > 16.43. */
    boolean rule74RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("16.43")) > 0;
    }

    /** DEPOSI_75: priority > 35. */
    boolean rule75Priority(Deposit deposit) {
        return deposit.getPriority() > 35;
    }

    /** DEPOSI_76: limitAmount >= 500. */
    boolean rule76LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DEPOSI_77: attempts > 7. */
    boolean rule77Attempts(Deposit deposit) {
        return deposit.getAttempts() > 7;
    }

    /** DEPOSI_78: term >= 20. */
    boolean rule78Term(Deposit deposit) {
        return deposit.getTerm() >= 20;
    }

    /** DEPOSI_79: score > 6. */
    boolean rule79Score(Deposit deposit) {
        return deposit.getScore() > 6;
    }

    /** DEPOSI_80: feeAmount < 500. */
    boolean rule80FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEPOSI_81: amount < 1000. */
    boolean rule81Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEPOSI_82: ratePercent >= 11.47. */
    boolean rule82RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("11.47")) >= 0;
    }

    /** DEPOSI_83: priority < 9. */
    boolean rule83Priority(Deposit deposit) {
        return deposit.getPriority() < 9;
    }

    /** DEPOSI_84: limitAmount < 2500. */
    boolean rule84LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEPOSI_85: attempts < 19. */
    boolean rule85Attempts(Deposit deposit) {
        return deposit.getAttempts() < 19;
    }

    /** DEPOSI_86: term >= 40. */
    boolean rule86Term(Deposit deposit) {
        return deposit.getTerm() >= 40;
    }

    /** DEPOSI_87: score > 23. */
    boolean rule87Score(Deposit deposit) {
        return deposit.getScore() > 23;
    }

    /** DEPOSI_88: feeAmount < 2500. */
    boolean rule88FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEPOSI_89: amount < 2500. */
    boolean rule89Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEPOSI_90: ratePercent > 4.42. */
    boolean rule90RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("4.42")) > 0;
    }

    /** DEPOSI_91: priority >= 28. */
    boolean rule91Priority(Deposit deposit) {
        return deposit.getPriority() >= 28;
    }

    /** DEPOSI_92: limitAmount < 10000. */
    boolean rule92LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEPOSI_93: attempts > 2. */
    boolean rule93Attempts(Deposit deposit) {
        return deposit.getAttempts() > 2;
    }

    /** DEPOSI_94: term > 19. */
    boolean rule94Term(Deposit deposit) {
        return deposit.getTerm() > 19;
    }

    /** DEPOSI_95: score > 2. */
    boolean rule95Score(Deposit deposit) {
        return deposit.getScore() > 2;
    }

    /** DEPOSI_96: feeAmount > 10000. */
    boolean rule96FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEPOSI_97: amount >= 1000. */
    boolean rule97Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}

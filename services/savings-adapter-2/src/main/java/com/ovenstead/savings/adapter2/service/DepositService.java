package com.ovenstead.savings.adapter2.service;

import com.ovenstead.savings.adapter2.domain.Deposit;
import com.ovenstead.savings.adapter2.repository.DepositRepository;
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
        if (rule1Term(deposit)) {
            problems.add("DEPOSI_01");
        }
        if (rule2RatePercent(deposit)) {
            problems.add("DEPOSI_02");
        }
        if (rule3Score(deposit)) {
            problems.add("DEPOSI_03");
        }
        if (rule4Attempts(deposit)) {
            problems.add("DEPOSI_04");
        }
        if (rule5FeeAmount(deposit)) {
            problems.add("DEPOSI_05");
        }
        if (rule6Priority(deposit)) {
            problems.add("DEPOSI_06");
        }
        if (rule7Amount(deposit)) {
            problems.add("DEPOSI_07");
        }
        if (rule8LimitAmount(deposit)) {
            problems.add("DEPOSI_08");
        }
        if (rule9Term(deposit)) {
            problems.add("DEPOSI_09");
        }
        if (rule10RatePercent(deposit)) {
            problems.add("DEPOSI_10");
        }
        if (rule11Score(deposit)) {
            problems.add("DEPOSI_11");
        }
        if (rule12Attempts(deposit)) {
            problems.add("DEPOSI_12");
        }
        if (rule13FeeAmount(deposit)) {
            problems.add("DEPOSI_13");
        }
        if (rule14Priority(deposit)) {
            problems.add("DEPOSI_14");
        }
        if (rule15Amount(deposit)) {
            problems.add("DEPOSI_15");
        }
        if (rule16LimitAmount(deposit)) {
            problems.add("DEPOSI_16");
        }
        if (rule17Term(deposit)) {
            problems.add("DEPOSI_17");
        }
        if (rule18RatePercent(deposit)) {
            problems.add("DEPOSI_18");
        }
        if (rule19Score(deposit)) {
            problems.add("DEPOSI_19");
        }
        if (rule20Attempts(deposit)) {
            problems.add("DEPOSI_20");
        }
        if (rule21FeeAmount(deposit)) {
            problems.add("DEPOSI_21");
        }
        if (rule22Priority(deposit)) {
            problems.add("DEPOSI_22");
        }
        if (rule23Amount(deposit)) {
            problems.add("DEPOSI_23");
        }
        if (rule24LimitAmount(deposit)) {
            problems.add("DEPOSI_24");
        }
        if (rule25Term(deposit)) {
            problems.add("DEPOSI_25");
        }
        if (rule26RatePercent(deposit)) {
            problems.add("DEPOSI_26");
        }
        if (rule27Score(deposit)) {
            problems.add("DEPOSI_27");
        }
        if (rule28Attempts(deposit)) {
            problems.add("DEPOSI_28");
        }
        if (rule29FeeAmount(deposit)) {
            problems.add("DEPOSI_29");
        }
        if (rule30Priority(deposit)) {
            problems.add("DEPOSI_30");
        }
        if (rule31Amount(deposit)) {
            problems.add("DEPOSI_31");
        }
        if (rule32LimitAmount(deposit)) {
            problems.add("DEPOSI_32");
        }
        if (rule33Term(deposit)) {
            problems.add("DEPOSI_33");
        }
        if (rule34RatePercent(deposit)) {
            problems.add("DEPOSI_34");
        }
        if (rule35Score(deposit)) {
            problems.add("DEPOSI_35");
        }
        if (rule36Attempts(deposit)) {
            problems.add("DEPOSI_36");
        }
        if (rule37FeeAmount(deposit)) {
            problems.add("DEPOSI_37");
        }
        if (rule38Priority(deposit)) {
            problems.add("DEPOSI_38");
        }
        if (rule39Amount(deposit)) {
            problems.add("DEPOSI_39");
        }
        if (rule40LimitAmount(deposit)) {
            problems.add("DEPOSI_40");
        }
        if (rule41Term(deposit)) {
            problems.add("DEPOSI_41");
        }
        if (rule42RatePercent(deposit)) {
            problems.add("DEPOSI_42");
        }
        if (rule43Score(deposit)) {
            problems.add("DEPOSI_43");
        }
        if (rule44Attempts(deposit)) {
            problems.add("DEPOSI_44");
        }
        if (rule45FeeAmount(deposit)) {
            problems.add("DEPOSI_45");
        }
        if (rule46Priority(deposit)) {
            problems.add("DEPOSI_46");
        }
        if (rule47Amount(deposit)) {
            problems.add("DEPOSI_47");
        }
        if (rule48LimitAmount(deposit)) {
            problems.add("DEPOSI_48");
        }
        if (rule49Term(deposit)) {
            problems.add("DEPOSI_49");
        }
        if (rule50RatePercent(deposit)) {
            problems.add("DEPOSI_50");
        }
        if (rule51Score(deposit)) {
            problems.add("DEPOSI_51");
        }
        if (rule52Attempts(deposit)) {
            problems.add("DEPOSI_52");
        }
        if (rule53FeeAmount(deposit)) {
            problems.add("DEPOSI_53");
        }
        if (rule54Priority(deposit)) {
            problems.add("DEPOSI_54");
        }
        if (rule55Amount(deposit)) {
            problems.add("DEPOSI_55");
        }
        if (rule56LimitAmount(deposit)) {
            problems.add("DEPOSI_56");
        }
        if (rule57Term(deposit)) {
            problems.add("DEPOSI_57");
        }
        if (rule58RatePercent(deposit)) {
            problems.add("DEPOSI_58");
        }
        if (rule59Score(deposit)) {
            problems.add("DEPOSI_59");
        }
        if (rule60Attempts(deposit)) {
            problems.add("DEPOSI_60");
        }
        if (rule61FeeAmount(deposit)) {
            problems.add("DEPOSI_61");
        }
        if (rule62Priority(deposit)) {
            problems.add("DEPOSI_62");
        }
        if (rule63Amount(deposit)) {
            problems.add("DEPOSI_63");
        }
        if (rule64LimitAmount(deposit)) {
            problems.add("DEPOSI_64");
        }
        if (rule65Term(deposit)) {
            problems.add("DEPOSI_65");
        }
        if (rule66RatePercent(deposit)) {
            problems.add("DEPOSI_66");
        }
        if (rule67Score(deposit)) {
            problems.add("DEPOSI_67");
        }
        if (rule68Attempts(deposit)) {
            problems.add("DEPOSI_68");
        }
        if (rule69FeeAmount(deposit)) {
            problems.add("DEPOSI_69");
        }
        if (rule70Priority(deposit)) {
            problems.add("DEPOSI_70");
        }
        if (rule71Amount(deposit)) {
            problems.add("DEPOSI_71");
        }
        if (rule72LimitAmount(deposit)) {
            problems.add("DEPOSI_72");
        }
        if (rule73Term(deposit)) {
            problems.add("DEPOSI_73");
        }
        if (rule74RatePercent(deposit)) {
            problems.add("DEPOSI_74");
        }
        if (rule75Score(deposit)) {
            problems.add("DEPOSI_75");
        }
        if (rule76Attempts(deposit)) {
            problems.add("DEPOSI_76");
        }
        if (rule77FeeAmount(deposit)) {
            problems.add("DEPOSI_77");
        }
        if (rule78Priority(deposit)) {
            problems.add("DEPOSI_78");
        }
        if (rule79Amount(deposit)) {
            problems.add("DEPOSI_79");
        }
        if (rule80LimitAmount(deposit)) {
            problems.add("DEPOSI_80");
        }
        if (rule81Term(deposit)) {
            problems.add("DEPOSI_81");
        }
        if (rule82RatePercent(deposit)) {
            problems.add("DEPOSI_82");
        }
        if (rule83Score(deposit)) {
            problems.add("DEPOSI_83");
        }
        if (rule84Attempts(deposit)) {
            problems.add("DEPOSI_84");
        }
        if (rule85FeeAmount(deposit)) {
            problems.add("DEPOSI_85");
        }
        if (rule86Priority(deposit)) {
            problems.add("DEPOSI_86");
        }
        if (rule87Amount(deposit)) {
            problems.add("DEPOSI_87");
        }
        if (rule88LimitAmount(deposit)) {
            problems.add("DEPOSI_88");
        }
        if (rule89Term(deposit)) {
            problems.add("DEPOSI_89");
        }
        if (rule90RatePercent(deposit)) {
            problems.add("DEPOSI_90");
        }
        if (rule91Score(deposit)) {
            problems.add("DEPOSI_91");
        }
        if (rule92Attempts(deposit)) {
            problems.add("DEPOSI_92");
        }
        if (rule93FeeAmount(deposit)) {
            problems.add("DEPOSI_93");
        }
        if (rule94Priority(deposit)) {
            problems.add("DEPOSI_94");
        }
        if (rule95Amount(deposit)) {
            problems.add("DEPOSI_95");
        }
        if (rule96LimitAmount(deposit)) {
            problems.add("DEPOSI_96");
        }
        if (rule97Term(deposit)) {
            problems.add("DEPOSI_97");
        }
        if (rule98RatePercent(deposit)) {
            problems.add("DEPOSI_98");
        }
        return problems;
    }

    /** DEPOSI_01: term >= 33. */
    boolean rule1Term(Deposit deposit) {
        return deposit.getTerm() >= 33;
    }

    /** DEPOSI_02: ratePercent > 27.4. */
    boolean rule2RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("27.4")) > 0;
    }

    /** DEPOSI_03: score < 11. */
    boolean rule3Score(Deposit deposit) {
        return deposit.getScore() < 11;
    }

    /** DEPOSI_04: attempts < 31. */
    boolean rule4Attempts(Deposit deposit) {
        return deposit.getAttempts() < 31;
    }

    /** DEPOSI_05: feeAmount > 25000. */
    boolean rule5FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEPOSI_06: priority < 34. */
    boolean rule6Priority(Deposit deposit) {
        return deposit.getPriority() < 34;
    }

    /** DEPOSI_07: amount < 25000. */
    boolean rule7Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEPOSI_08: limitAmount >= 5000. */
    boolean rule8LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEPOSI_09: term >= 30. */
    boolean rule9Term(Deposit deposit) {
        return deposit.getTerm() >= 30;
    }

    /** DEPOSI_10: ratePercent >= 29.31. */
    boolean rule10RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("29.31")) >= 0;
    }

    /** DEPOSI_11: score >= 8. */
    boolean rule11Score(Deposit deposit) {
        return deposit.getScore() >= 8;
    }

    /** DEPOSI_12: attempts > 26. */
    boolean rule12Attempts(Deposit deposit) {
        return deposit.getAttempts() > 26;
    }

    /** DEPOSI_13: feeAmount >= 5000. */
    boolean rule13FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEPOSI_14: priority >= 10. */
    boolean rule14Priority(Deposit deposit) {
        return deposit.getPriority() >= 10;
    }

    /** DEPOSI_15: amount >= 500. */
    boolean rule15Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DEPOSI_16: limitAmount < 500. */
    boolean rule16LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEPOSI_17: term < 35. */
    boolean rule17Term(Deposit deposit) {
        return deposit.getTerm() < 35;
    }

    /** DEPOSI_18: ratePercent > 9.09. */
    boolean rule18RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("9.09")) > 0;
    }

    /** DEPOSI_19: score >= 11. */
    boolean rule19Score(Deposit deposit) {
        return deposit.getScore() >= 11;
    }

    /** DEPOSI_20: attempts < 12. */
    boolean rule20Attempts(Deposit deposit) {
        return deposit.getAttempts() < 12;
    }

    /** DEPOSI_21: feeAmount > 10000. */
    boolean rule21FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEPOSI_22: priority > 12. */
    boolean rule22Priority(Deposit deposit) {
        return deposit.getPriority() > 12;
    }

    /** DEPOSI_23: amount < 250. */
    boolean rule23Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEPOSI_24: limitAmount > 500. */
    boolean rule24LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEPOSI_25: term >= 9. */
    boolean rule25Term(Deposit deposit) {
        return deposit.getTerm() >= 9;
    }

    /** DEPOSI_26: ratePercent > 14.67. */
    boolean rule26RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("14.67")) > 0;
    }

    /** DEPOSI_27: score >= 34. */
    boolean rule27Score(Deposit deposit) {
        return deposit.getScore() >= 34;
    }

    /** DEPOSI_28: attempts >= 25. */
    boolean rule28Attempts(Deposit deposit) {
        return deposit.getAttempts() >= 25;
    }

    /** DEPOSI_29: feeAmount < 10000. */
    boolean rule29FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEPOSI_30: priority >= 25. */
    boolean rule30Priority(Deposit deposit) {
        return deposit.getPriority() >= 25;
    }

    /** DEPOSI_31: amount > 10000. */
    boolean rule31Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEPOSI_32: limitAmount >= 1000. */
    boolean rule32LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEPOSI_33: term >= 6. */
    boolean rule33Term(Deposit deposit) {
        return deposit.getTerm() >= 6;
    }

    /** DEPOSI_34: ratePercent > 15.55. */
    boolean rule34RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("15.55")) > 0;
    }

    /** DEPOSI_35: score > 8. */
    boolean rule35Score(Deposit deposit) {
        return deposit.getScore() > 8;
    }

    /** DEPOSI_36: attempts < 23. */
    boolean rule36Attempts(Deposit deposit) {
        return deposit.getAttempts() < 23;
    }

    /** DEPOSI_37: feeAmount >= 25000. */
    boolean rule37FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEPOSI_38: priority < 11. */
    boolean rule38Priority(Deposit deposit) {
        return deposit.getPriority() < 11;
    }

    /** DEPOSI_39: amount >= 5000. */
    boolean rule39Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEPOSI_40: limitAmount < 5000. */
    boolean rule40LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEPOSI_41: term < 8. */
    boolean rule41Term(Deposit deposit) {
        return deposit.getTerm() < 8;
    }

    /** DEPOSI_42: ratePercent < 2.34. */
    boolean rule42RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("2.34")) < 0;
    }

    /** DEPOSI_43: score >= 36. */
    boolean rule43Score(Deposit deposit) {
        return deposit.getScore() >= 36;
    }

    /** DEPOSI_44: attempts >= 38. */
    boolean rule44Attempts(Deposit deposit) {
        return deposit.getAttempts() >= 38;
    }

    /** DEPOSI_45: feeAmount < 10000. */
    boolean rule45FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEPOSI_46: priority >= 29. */
    boolean rule46Priority(Deposit deposit) {
        return deposit.getPriority() >= 29;
    }

    /** DEPOSI_47: amount < 25000. */
    boolean rule47Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEPOSI_48: limitAmount >= 25000. */
    boolean rule48LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEPOSI_49: term < 26. */
    boolean rule49Term(Deposit deposit) {
        return deposit.getTerm() < 26;
    }

    /** DEPOSI_50: ratePercent > 14.77. */
    boolean rule50RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("14.77")) > 0;
    }

    /** DEPOSI_51: score > 3. */
    boolean rule51Score(Deposit deposit) {
        return deposit.getScore() > 3;
    }

    /** DEPOSI_52: attempts < 13. */
    boolean rule52Attempts(Deposit deposit) {
        return deposit.getAttempts() < 13;
    }

    /** DEPOSI_53: feeAmount >= 2500. */
    boolean rule53FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEPOSI_54: priority < 16. */
    boolean rule54Priority(Deposit deposit) {
        return deposit.getPriority() < 16;
    }

    /** DEPOSI_55: amount < 500. */
    boolean rule55Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEPOSI_56: limitAmount > 10000. */
    boolean rule56LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEPOSI_57: term >= 40. */
    boolean rule57Term(Deposit deposit) {
        return deposit.getTerm() >= 40;
    }

    /** DEPOSI_58: ratePercent >= 3.68. */
    boolean rule58RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("3.68")) >= 0;
    }

    /** DEPOSI_59: score >= 32. */
    boolean rule59Score(Deposit deposit) {
        return deposit.getScore() >= 32;
    }

    /** DEPOSI_60: attempts < 14. */
    boolean rule60Attempts(Deposit deposit) {
        return deposit.getAttempts() < 14;
    }

    /** DEPOSI_61: feeAmount < 2500. */
    boolean rule61FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEPOSI_62: priority < 9. */
    boolean rule62Priority(Deposit deposit) {
        return deposit.getPriority() < 9;
    }

    /** DEPOSI_63: amount > 250. */
    boolean rule63Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEPOSI_64: limitAmount >= 1000. */
    boolean rule64LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEPOSI_65: term < 7. */
    boolean rule65Term(Deposit deposit) {
        return deposit.getTerm() < 7;
    }

    /** DEPOSI_66: ratePercent < 13.23. */
    boolean rule66RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("13.23")) < 0;
    }

    /** DEPOSI_67: score >= 11. */
    boolean rule67Score(Deposit deposit) {
        return deposit.getScore() >= 11;
    }

    /** DEPOSI_68: attempts < 24. */
    boolean rule68Attempts(Deposit deposit) {
        return deposit.getAttempts() < 24;
    }

    /** DEPOSI_69: feeAmount < 500. */
    boolean rule69FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEPOSI_70: priority > 5. */
    boolean rule70Priority(Deposit deposit) {
        return deposit.getPriority() > 5;
    }

    /** DEPOSI_71: amount >= 2500. */
    boolean rule71Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEPOSI_72: limitAmount >= 10000. */
    boolean rule72LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEPOSI_73: term < 28. */
    boolean rule73Term(Deposit deposit) {
        return deposit.getTerm() < 28;
    }

    /** DEPOSI_74: ratePercent > 17.96. */
    boolean rule74RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("17.96")) > 0;
    }

    /** DEPOSI_75: score >= 20. */
    boolean rule75Score(Deposit deposit) {
        return deposit.getScore() >= 20;
    }

    /** DEPOSI_76: attempts > 39. */
    boolean rule76Attempts(Deposit deposit) {
        return deposit.getAttempts() > 39;
    }

    /** DEPOSI_77: feeAmount > 250. */
    boolean rule77FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEPOSI_78: priority < 4. */
    boolean rule78Priority(Deposit deposit) {
        return deposit.getPriority() < 4;
    }

    /** DEPOSI_79: amount > 250. */
    boolean rule79Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEPOSI_80: limitAmount > 1000. */
    boolean rule80LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEPOSI_81: term >= 10. */
    boolean rule81Term(Deposit deposit) {
        return deposit.getTerm() >= 10;
    }

    /** DEPOSI_82: ratePercent >= 10.45. */
    boolean rule82RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("10.45")) >= 0;
    }

    /** DEPOSI_83: score > 4. */
    boolean rule83Score(Deposit deposit) {
        return deposit.getScore() > 4;
    }

    /** DEPOSI_84: attempts >= 2. */
    boolean rule84Attempts(Deposit deposit) {
        return deposit.getAttempts() >= 2;
    }

    /** DEPOSI_85: feeAmount > 500. */
    boolean rule85FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEPOSI_86: priority >= 33. */
    boolean rule86Priority(Deposit deposit) {
        return deposit.getPriority() >= 33;
    }

    /** DEPOSI_87: amount < 25000. */
    boolean rule87Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEPOSI_88: limitAmount < 250. */
    boolean rule88LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEPOSI_89: term > 5. */
    boolean rule89Term(Deposit deposit) {
        return deposit.getTerm() > 5;
    }

    /** DEPOSI_90: ratePercent >= 0.77. */
    boolean rule90RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("0.77")) >= 0;
    }

    /** DEPOSI_91: score > 34. */
    boolean rule91Score(Deposit deposit) {
        return deposit.getScore() > 34;
    }

    /** DEPOSI_92: attempts < 14. */
    boolean rule92Attempts(Deposit deposit) {
        return deposit.getAttempts() < 14;
    }

    /** DEPOSI_93: feeAmount < 250. */
    boolean rule93FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEPOSI_94: priority > 22. */
    boolean rule94Priority(Deposit deposit) {
        return deposit.getPriority() > 22;
    }

    /** DEPOSI_95: amount < 2500. */
    boolean rule95Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEPOSI_96: limitAmount < 1000. */
    boolean rule96LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEPOSI_97: term > 6. */
    boolean rule97Term(Deposit deposit) {
        return deposit.getTerm() > 6;
    }

    /** DEPOSI_98: ratePercent < 15.24. */
    boolean rule98RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("15.24")) < 0;
    }
}

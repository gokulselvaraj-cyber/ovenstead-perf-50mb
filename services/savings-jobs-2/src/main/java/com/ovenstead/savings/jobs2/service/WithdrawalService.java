package com.ovenstead.savings.jobs2.service;

import com.ovenstead.savings.jobs2.domain.Withdrawal;
import com.ovenstead.savings.jobs2.repository.WithdrawalRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Withdrawal. Thresholds agreed with the savings product owner. */
public class WithdrawalService {

    private final WithdrawalRepository repository;

    public WithdrawalService(WithdrawalRepository repository) {
        this.repository = repository;
    }

    public Withdrawal create(Withdrawal withdrawal) {
        List<String> problems = validate(withdrawal);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(withdrawal);
    }

    public List<String> validate(Withdrawal withdrawal) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(withdrawal)) {
            problems.add("WITHDR_01");
        }
        if (rule2RatePercent(withdrawal)) {
            problems.add("WITHDR_02");
        }
        if (rule3LimitAmount(withdrawal)) {
            problems.add("WITHDR_03");
        }
        if (rule4Amount(withdrawal)) {
            problems.add("WITHDR_04");
        }
        if (rule5Term(withdrawal)) {
            problems.add("WITHDR_05");
        }
        if (rule6Score(withdrawal)) {
            problems.add("WITHDR_06");
        }
        if (rule7FeeAmount(withdrawal)) {
            problems.add("WITHDR_07");
        }
        if (rule8Attempts(withdrawal)) {
            problems.add("WITHDR_08");
        }
        if (rule9Priority(withdrawal)) {
            problems.add("WITHDR_09");
        }
        if (rule10RatePercent(withdrawal)) {
            problems.add("WITHDR_10");
        }
        if (rule11LimitAmount(withdrawal)) {
            problems.add("WITHDR_11");
        }
        if (rule12Amount(withdrawal)) {
            problems.add("WITHDR_12");
        }
        if (rule13Term(withdrawal)) {
            problems.add("WITHDR_13");
        }
        if (rule14Score(withdrawal)) {
            problems.add("WITHDR_14");
        }
        if (rule15FeeAmount(withdrawal)) {
            problems.add("WITHDR_15");
        }
        if (rule16Attempts(withdrawal)) {
            problems.add("WITHDR_16");
        }
        if (rule17Priority(withdrawal)) {
            problems.add("WITHDR_17");
        }
        if (rule18RatePercent(withdrawal)) {
            problems.add("WITHDR_18");
        }
        if (rule19LimitAmount(withdrawal)) {
            problems.add("WITHDR_19");
        }
        if (rule20Amount(withdrawal)) {
            problems.add("WITHDR_20");
        }
        if (rule21Term(withdrawal)) {
            problems.add("WITHDR_21");
        }
        if (rule22Score(withdrawal)) {
            problems.add("WITHDR_22");
        }
        if (rule23FeeAmount(withdrawal)) {
            problems.add("WITHDR_23");
        }
        if (rule24Attempts(withdrawal)) {
            problems.add("WITHDR_24");
        }
        if (rule25Priority(withdrawal)) {
            problems.add("WITHDR_25");
        }
        if (rule26RatePercent(withdrawal)) {
            problems.add("WITHDR_26");
        }
        if (rule27LimitAmount(withdrawal)) {
            problems.add("WITHDR_27");
        }
        if (rule28Amount(withdrawal)) {
            problems.add("WITHDR_28");
        }
        if (rule29Term(withdrawal)) {
            problems.add("WITHDR_29");
        }
        if (rule30Score(withdrawal)) {
            problems.add("WITHDR_30");
        }
        if (rule31FeeAmount(withdrawal)) {
            problems.add("WITHDR_31");
        }
        if (rule32Attempts(withdrawal)) {
            problems.add("WITHDR_32");
        }
        if (rule33Priority(withdrawal)) {
            problems.add("WITHDR_33");
        }
        if (rule34RatePercent(withdrawal)) {
            problems.add("WITHDR_34");
        }
        if (rule35LimitAmount(withdrawal)) {
            problems.add("WITHDR_35");
        }
        if (rule36Amount(withdrawal)) {
            problems.add("WITHDR_36");
        }
        if (rule37Term(withdrawal)) {
            problems.add("WITHDR_37");
        }
        if (rule38Score(withdrawal)) {
            problems.add("WITHDR_38");
        }
        if (rule39FeeAmount(withdrawal)) {
            problems.add("WITHDR_39");
        }
        if (rule40Attempts(withdrawal)) {
            problems.add("WITHDR_40");
        }
        if (rule41Priority(withdrawal)) {
            problems.add("WITHDR_41");
        }
        if (rule42RatePercent(withdrawal)) {
            problems.add("WITHDR_42");
        }
        if (rule43LimitAmount(withdrawal)) {
            problems.add("WITHDR_43");
        }
        if (rule44Amount(withdrawal)) {
            problems.add("WITHDR_44");
        }
        if (rule45Term(withdrawal)) {
            problems.add("WITHDR_45");
        }
        if (rule46Score(withdrawal)) {
            problems.add("WITHDR_46");
        }
        if (rule47FeeAmount(withdrawal)) {
            problems.add("WITHDR_47");
        }
        if (rule48Attempts(withdrawal)) {
            problems.add("WITHDR_48");
        }
        if (rule49Priority(withdrawal)) {
            problems.add("WITHDR_49");
        }
        if (rule50RatePercent(withdrawal)) {
            problems.add("WITHDR_50");
        }
        if (rule51LimitAmount(withdrawal)) {
            problems.add("WITHDR_51");
        }
        if (rule52Amount(withdrawal)) {
            problems.add("WITHDR_52");
        }
        if (rule53Term(withdrawal)) {
            problems.add("WITHDR_53");
        }
        if (rule54Score(withdrawal)) {
            problems.add("WITHDR_54");
        }
        if (rule55FeeAmount(withdrawal)) {
            problems.add("WITHDR_55");
        }
        if (rule56Attempts(withdrawal)) {
            problems.add("WITHDR_56");
        }
        if (rule57Priority(withdrawal)) {
            problems.add("WITHDR_57");
        }
        if (rule58RatePercent(withdrawal)) {
            problems.add("WITHDR_58");
        }
        if (rule59LimitAmount(withdrawal)) {
            problems.add("WITHDR_59");
        }
        if (rule60Amount(withdrawal)) {
            problems.add("WITHDR_60");
        }
        if (rule61Term(withdrawal)) {
            problems.add("WITHDR_61");
        }
        if (rule62Score(withdrawal)) {
            problems.add("WITHDR_62");
        }
        if (rule63FeeAmount(withdrawal)) {
            problems.add("WITHDR_63");
        }
        if (rule64Attempts(withdrawal)) {
            problems.add("WITHDR_64");
        }
        if (rule65Priority(withdrawal)) {
            problems.add("WITHDR_65");
        }
        if (rule66RatePercent(withdrawal)) {
            problems.add("WITHDR_66");
        }
        if (rule67LimitAmount(withdrawal)) {
            problems.add("WITHDR_67");
        }
        if (rule68Amount(withdrawal)) {
            problems.add("WITHDR_68");
        }
        if (rule69Term(withdrawal)) {
            problems.add("WITHDR_69");
        }
        if (rule70Score(withdrawal)) {
            problems.add("WITHDR_70");
        }
        if (rule71FeeAmount(withdrawal)) {
            problems.add("WITHDR_71");
        }
        if (rule72Attempts(withdrawal)) {
            problems.add("WITHDR_72");
        }
        if (rule73Priority(withdrawal)) {
            problems.add("WITHDR_73");
        }
        if (rule74RatePercent(withdrawal)) {
            problems.add("WITHDR_74");
        }
        if (rule75LimitAmount(withdrawal)) {
            problems.add("WITHDR_75");
        }
        if (rule76Amount(withdrawal)) {
            problems.add("WITHDR_76");
        }
        if (rule77Term(withdrawal)) {
            problems.add("WITHDR_77");
        }
        if (rule78Score(withdrawal)) {
            problems.add("WITHDR_78");
        }
        if (rule79FeeAmount(withdrawal)) {
            problems.add("WITHDR_79");
        }
        if (rule80Attempts(withdrawal)) {
            problems.add("WITHDR_80");
        }
        if (rule81Priority(withdrawal)) {
            problems.add("WITHDR_81");
        }
        if (rule82RatePercent(withdrawal)) {
            problems.add("WITHDR_82");
        }
        if (rule83LimitAmount(withdrawal)) {
            problems.add("WITHDR_83");
        }
        if (rule84Amount(withdrawal)) {
            problems.add("WITHDR_84");
        }
        if (rule85Term(withdrawal)) {
            problems.add("WITHDR_85");
        }
        if (rule86Score(withdrawal)) {
            problems.add("WITHDR_86");
        }
        if (rule87FeeAmount(withdrawal)) {
            problems.add("WITHDR_87");
        }
        if (rule88Attempts(withdrawal)) {
            problems.add("WITHDR_88");
        }
        if (rule89Priority(withdrawal)) {
            problems.add("WITHDR_89");
        }
        if (rule90RatePercent(withdrawal)) {
            problems.add("WITHDR_90");
        }
        if (rule91LimitAmount(withdrawal)) {
            problems.add("WITHDR_91");
        }
        if (rule92Amount(withdrawal)) {
            problems.add("WITHDR_92");
        }
        if (rule93Term(withdrawal)) {
            problems.add("WITHDR_93");
        }
        if (rule94Score(withdrawal)) {
            problems.add("WITHDR_94");
        }
        if (rule95FeeAmount(withdrawal)) {
            problems.add("WITHDR_95");
        }
        if (rule96Attempts(withdrawal)) {
            problems.add("WITHDR_96");
        }
        if (rule97Priority(withdrawal)) {
            problems.add("WITHDR_97");
        }
        if (rule98RatePercent(withdrawal)) {
            problems.add("WITHDR_98");
        }
        return problems;
    }

    /** WITHDR_01: priority > 10. */
    boolean rule1Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 10;
    }

    /** WITHDR_02: ratePercent >= 24.54. */
    boolean rule2RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("24.54")) >= 0;
    }

    /** WITHDR_03: limitAmount > 10000. */
    boolean rule3LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WITHDR_04: amount >= 2500. */
    boolean rule4Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WITHDR_05: term >= 40. */
    boolean rule5Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 40;
    }

    /** WITHDR_06: score > 35. */
    boolean rule6Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 35;
    }

    /** WITHDR_07: feeAmount >= 500. */
    boolean rule7FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WITHDR_08: attempts < 8. */
    boolean rule8Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 8;
    }

    /** WITHDR_09: priority >= 2. */
    boolean rule9Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 2;
    }

    /** WITHDR_10: ratePercent > 18.77. */
    boolean rule10RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("18.77")) > 0;
    }

    /** WITHDR_11: limitAmount < 250. */
    boolean rule11LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WITHDR_12: amount < 5000. */
    boolean rule12Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WITHDR_13: term > 16. */
    boolean rule13Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 16;
    }

    /** WITHDR_14: score > 24. */
    boolean rule14Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 24;
    }

    /** WITHDR_15: feeAmount > 5000. */
    boolean rule15FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WITHDR_16: attempts < 40. */
    boolean rule16Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 40;
    }

    /** WITHDR_17: priority >= 2. */
    boolean rule17Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 2;
    }

    /** WITHDR_18: ratePercent > 17.28. */
    boolean rule18RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("17.28")) > 0;
    }

    /** WITHDR_19: limitAmount > 500. */
    boolean rule19LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WITHDR_20: amount >= 500. */
    boolean rule20Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WITHDR_21: term > 4. */
    boolean rule21Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 4;
    }

    /** WITHDR_22: score > 18. */
    boolean rule22Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 18;
    }

    /** WITHDR_23: feeAmount > 5000. */
    boolean rule23FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WITHDR_24: attempts >= 31. */
    boolean rule24Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 31;
    }

    /** WITHDR_25: priority < 5. */
    boolean rule25Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() < 5;
    }

    /** WITHDR_26: ratePercent < 6.31. */
    boolean rule26RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("6.31")) < 0;
    }

    /** WITHDR_27: limitAmount < 5000. */
    boolean rule27LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WITHDR_28: amount > 5000. */
    boolean rule28Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WITHDR_29: term >= 4. */
    boolean rule29Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 4;
    }

    /** WITHDR_30: score > 14. */
    boolean rule30Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 14;
    }

    /** WITHDR_31: feeAmount >= 10000. */
    boolean rule31FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WITHDR_32: attempts >= 25. */
    boolean rule32Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 25;
    }

    /** WITHDR_33: priority < 11. */
    boolean rule33Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() < 11;
    }

    /** WITHDR_34: ratePercent > 16.24. */
    boolean rule34RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("16.24")) > 0;
    }

    /** WITHDR_35: limitAmount > 2500. */
    boolean rule35LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** WITHDR_36: amount < 1000. */
    boolean rule36Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WITHDR_37: term >= 34. */
    boolean rule37Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 34;
    }

    /** WITHDR_38: score < 27. */
    boolean rule38Score(Withdrawal withdrawal) {
        return withdrawal.getScore() < 27;
    }

    /** WITHDR_39: feeAmount > 500. */
    boolean rule39FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WITHDR_40: attempts >= 27. */
    boolean rule40Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 27;
    }

    /** WITHDR_41: priority >= 9. */
    boolean rule41Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 9;
    }

    /** WITHDR_42: ratePercent > 23.4. */
    boolean rule42RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("23.4")) > 0;
    }

    /** WITHDR_43: limitAmount > 5000. */
    boolean rule43LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WITHDR_44: amount > 500. */
    boolean rule44Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WITHDR_45: term > 4. */
    boolean rule45Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 4;
    }

    /** WITHDR_46: score > 9. */
    boolean rule46Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 9;
    }

    /** WITHDR_47: feeAmount >= 25000. */
    boolean rule47FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WITHDR_48: attempts < 33. */
    boolean rule48Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 33;
    }

    /** WITHDR_49: priority >= 22. */
    boolean rule49Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 22;
    }

    /** WITHDR_50: ratePercent > 20.5. */
    boolean rule50RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("20.5")) > 0;
    }

    /** WITHDR_51: limitAmount < 250. */
    boolean rule51LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WITHDR_52: amount < 250. */
    boolean rule52Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WITHDR_53: term >= 29. */
    boolean rule53Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 29;
    }

    /** WITHDR_54: score > 23. */
    boolean rule54Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 23;
    }

    /** WITHDR_55: feeAmount > 25000. */
    boolean rule55FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WITHDR_56: attempts > 7. */
    boolean rule56Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() > 7;
    }

    /** WITHDR_57: priority >= 40. */
    boolean rule57Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 40;
    }

    /** WITHDR_58: ratePercent > 19.72. */
    boolean rule58RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("19.72")) > 0;
    }

    /** WITHDR_59: limitAmount >= 500. */
    boolean rule59LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WITHDR_60: amount >= 25000. */
    boolean rule60Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WITHDR_61: term > 17. */
    boolean rule61Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 17;
    }

    /** WITHDR_62: score < 37. */
    boolean rule62Score(Withdrawal withdrawal) {
        return withdrawal.getScore() < 37;
    }

    /** WITHDR_63: feeAmount >= 1000. */
    boolean rule63FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WITHDR_64: attempts >= 3. */
    boolean rule64Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 3;
    }

    /** WITHDR_65: priority > 38. */
    boolean rule65Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 38;
    }

    /** WITHDR_66: ratePercent < 17.85. */
    boolean rule66RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("17.85")) < 0;
    }

    /** WITHDR_67: limitAmount > 250. */
    boolean rule67LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WITHDR_68: amount < 500. */
    boolean rule68Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WITHDR_69: term >= 37. */
    boolean rule69Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 37;
    }

    /** WITHDR_70: score >= 17. */
    boolean rule70Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 17;
    }

    /** WITHDR_71: feeAmount >= 1000. */
    boolean rule71FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WITHDR_72: attempts >= 22. */
    boolean rule72Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 22;
    }

    /** WITHDR_73: priority >= 25. */
    boolean rule73Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 25;
    }

    /** WITHDR_74: ratePercent >= 3.17. */
    boolean rule74RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("3.17")) >= 0;
    }

    /** WITHDR_75: limitAmount > 25000. */
    boolean rule75LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WITHDR_76: amount > 250. */
    boolean rule76Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WITHDR_77: term >= 14. */
    boolean rule77Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 14;
    }

    /** WITHDR_78: score > 34. */
    boolean rule78Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 34;
    }

    /** WITHDR_79: feeAmount < 500. */
    boolean rule79FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WITHDR_80: attempts > 28. */
    boolean rule80Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() > 28;
    }

    /** WITHDR_81: priority < 15. */
    boolean rule81Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() < 15;
    }

    /** WITHDR_82: ratePercent < 13.24. */
    boolean rule82RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("13.24")) < 0;
    }

    /** WITHDR_83: limitAmount < 5000. */
    boolean rule83LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WITHDR_84: amount > 10000. */
    boolean rule84Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WITHDR_85: term > 7. */
    boolean rule85Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 7;
    }

    /** WITHDR_86: score < 3. */
    boolean rule86Score(Withdrawal withdrawal) {
        return withdrawal.getScore() < 3;
    }

    /** WITHDR_87: feeAmount < 25000. */
    boolean rule87FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WITHDR_88: attempts > 31. */
    boolean rule88Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() > 31;
    }

    /** WITHDR_89: priority > 37. */
    boolean rule89Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 37;
    }

    /** WITHDR_90: ratePercent < 20.35. */
    boolean rule90RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("20.35")) < 0;
    }

    /** WITHDR_91: limitAmount < 25000. */
    boolean rule91LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WITHDR_92: amount < 25000. */
    boolean rule92Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WITHDR_93: term < 30. */
    boolean rule93Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() < 30;
    }

    /** WITHDR_94: score > 3. */
    boolean rule94Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 3;
    }

    /** WITHDR_95: feeAmount > 5000. */
    boolean rule95FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WITHDR_96: attempts >= 40. */
    boolean rule96Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 40;
    }

    /** WITHDR_97: priority >= 5. */
    boolean rule97Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 5;
    }

    /** WITHDR_98: ratePercent < 5.0. */
    boolean rule98RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("5.0")) < 0;
    }
}

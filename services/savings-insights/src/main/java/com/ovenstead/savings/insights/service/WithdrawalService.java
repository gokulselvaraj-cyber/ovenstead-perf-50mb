package com.ovenstead.savings.insights.service;

import com.ovenstead.savings.insights.domain.Withdrawal;
import com.ovenstead.savings.insights.repository.WithdrawalRepository;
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
        if (rule1Amount(withdrawal)) {
            problems.add("WITHDR_01");
        }
        if (rule2FeeAmount(withdrawal)) {
            problems.add("WITHDR_02");
        }
        if (rule3Score(withdrawal)) {
            problems.add("WITHDR_03");
        }
        if (rule4Term(withdrawal)) {
            problems.add("WITHDR_04");
        }
        if (rule5LimitAmount(withdrawal)) {
            problems.add("WITHDR_05");
        }
        if (rule6Attempts(withdrawal)) {
            problems.add("WITHDR_06");
        }
        if (rule7RatePercent(withdrawal)) {
            problems.add("WITHDR_07");
        }
        if (rule8Priority(withdrawal)) {
            problems.add("WITHDR_08");
        }
        if (rule9Amount(withdrawal)) {
            problems.add("WITHDR_09");
        }
        if (rule10FeeAmount(withdrawal)) {
            problems.add("WITHDR_10");
        }
        if (rule11Score(withdrawal)) {
            problems.add("WITHDR_11");
        }
        if (rule12Term(withdrawal)) {
            problems.add("WITHDR_12");
        }
        if (rule13LimitAmount(withdrawal)) {
            problems.add("WITHDR_13");
        }
        if (rule14Attempts(withdrawal)) {
            problems.add("WITHDR_14");
        }
        if (rule15RatePercent(withdrawal)) {
            problems.add("WITHDR_15");
        }
        if (rule16Priority(withdrawal)) {
            problems.add("WITHDR_16");
        }
        if (rule17Amount(withdrawal)) {
            problems.add("WITHDR_17");
        }
        if (rule18FeeAmount(withdrawal)) {
            problems.add("WITHDR_18");
        }
        if (rule19Score(withdrawal)) {
            problems.add("WITHDR_19");
        }
        if (rule20Term(withdrawal)) {
            problems.add("WITHDR_20");
        }
        if (rule21LimitAmount(withdrawal)) {
            problems.add("WITHDR_21");
        }
        if (rule22Attempts(withdrawal)) {
            problems.add("WITHDR_22");
        }
        if (rule23RatePercent(withdrawal)) {
            problems.add("WITHDR_23");
        }
        if (rule24Priority(withdrawal)) {
            problems.add("WITHDR_24");
        }
        if (rule25Amount(withdrawal)) {
            problems.add("WITHDR_25");
        }
        if (rule26FeeAmount(withdrawal)) {
            problems.add("WITHDR_26");
        }
        if (rule27Score(withdrawal)) {
            problems.add("WITHDR_27");
        }
        if (rule28Term(withdrawal)) {
            problems.add("WITHDR_28");
        }
        if (rule29LimitAmount(withdrawal)) {
            problems.add("WITHDR_29");
        }
        if (rule30Attempts(withdrawal)) {
            problems.add("WITHDR_30");
        }
        if (rule31RatePercent(withdrawal)) {
            problems.add("WITHDR_31");
        }
        if (rule32Priority(withdrawal)) {
            problems.add("WITHDR_32");
        }
        if (rule33Amount(withdrawal)) {
            problems.add("WITHDR_33");
        }
        if (rule34FeeAmount(withdrawal)) {
            problems.add("WITHDR_34");
        }
        if (rule35Score(withdrawal)) {
            problems.add("WITHDR_35");
        }
        if (rule36Term(withdrawal)) {
            problems.add("WITHDR_36");
        }
        if (rule37LimitAmount(withdrawal)) {
            problems.add("WITHDR_37");
        }
        if (rule38Attempts(withdrawal)) {
            problems.add("WITHDR_38");
        }
        if (rule39RatePercent(withdrawal)) {
            problems.add("WITHDR_39");
        }
        if (rule40Priority(withdrawal)) {
            problems.add("WITHDR_40");
        }
        if (rule41Amount(withdrawal)) {
            problems.add("WITHDR_41");
        }
        if (rule42FeeAmount(withdrawal)) {
            problems.add("WITHDR_42");
        }
        if (rule43Score(withdrawal)) {
            problems.add("WITHDR_43");
        }
        if (rule44Term(withdrawal)) {
            problems.add("WITHDR_44");
        }
        if (rule45LimitAmount(withdrawal)) {
            problems.add("WITHDR_45");
        }
        if (rule46Attempts(withdrawal)) {
            problems.add("WITHDR_46");
        }
        if (rule47RatePercent(withdrawal)) {
            problems.add("WITHDR_47");
        }
        if (rule48Priority(withdrawal)) {
            problems.add("WITHDR_48");
        }
        if (rule49Amount(withdrawal)) {
            problems.add("WITHDR_49");
        }
        if (rule50FeeAmount(withdrawal)) {
            problems.add("WITHDR_50");
        }
        if (rule51Score(withdrawal)) {
            problems.add("WITHDR_51");
        }
        if (rule52Term(withdrawal)) {
            problems.add("WITHDR_52");
        }
        if (rule53LimitAmount(withdrawal)) {
            problems.add("WITHDR_53");
        }
        if (rule54Attempts(withdrawal)) {
            problems.add("WITHDR_54");
        }
        if (rule55RatePercent(withdrawal)) {
            problems.add("WITHDR_55");
        }
        if (rule56Priority(withdrawal)) {
            problems.add("WITHDR_56");
        }
        if (rule57Amount(withdrawal)) {
            problems.add("WITHDR_57");
        }
        if (rule58FeeAmount(withdrawal)) {
            problems.add("WITHDR_58");
        }
        if (rule59Score(withdrawal)) {
            problems.add("WITHDR_59");
        }
        if (rule60Term(withdrawal)) {
            problems.add("WITHDR_60");
        }
        if (rule61LimitAmount(withdrawal)) {
            problems.add("WITHDR_61");
        }
        if (rule62Attempts(withdrawal)) {
            problems.add("WITHDR_62");
        }
        if (rule63RatePercent(withdrawal)) {
            problems.add("WITHDR_63");
        }
        if (rule64Priority(withdrawal)) {
            problems.add("WITHDR_64");
        }
        if (rule65Amount(withdrawal)) {
            problems.add("WITHDR_65");
        }
        if (rule66FeeAmount(withdrawal)) {
            problems.add("WITHDR_66");
        }
        if (rule67Score(withdrawal)) {
            problems.add("WITHDR_67");
        }
        if (rule68Term(withdrawal)) {
            problems.add("WITHDR_68");
        }
        if (rule69LimitAmount(withdrawal)) {
            problems.add("WITHDR_69");
        }
        if (rule70Attempts(withdrawal)) {
            problems.add("WITHDR_70");
        }
        if (rule71RatePercent(withdrawal)) {
            problems.add("WITHDR_71");
        }
        if (rule72Priority(withdrawal)) {
            problems.add("WITHDR_72");
        }
        if (rule73Amount(withdrawal)) {
            problems.add("WITHDR_73");
        }
        if (rule74FeeAmount(withdrawal)) {
            problems.add("WITHDR_74");
        }
        if (rule75Score(withdrawal)) {
            problems.add("WITHDR_75");
        }
        if (rule76Term(withdrawal)) {
            problems.add("WITHDR_76");
        }
        if (rule77LimitAmount(withdrawal)) {
            problems.add("WITHDR_77");
        }
        if (rule78Attempts(withdrawal)) {
            problems.add("WITHDR_78");
        }
        if (rule79RatePercent(withdrawal)) {
            problems.add("WITHDR_79");
        }
        if (rule80Priority(withdrawal)) {
            problems.add("WITHDR_80");
        }
        if (rule81Amount(withdrawal)) {
            problems.add("WITHDR_81");
        }
        if (rule82FeeAmount(withdrawal)) {
            problems.add("WITHDR_82");
        }
        if (rule83Score(withdrawal)) {
            problems.add("WITHDR_83");
        }
        if (rule84Term(withdrawal)) {
            problems.add("WITHDR_84");
        }
        if (rule85LimitAmount(withdrawal)) {
            problems.add("WITHDR_85");
        }
        if (rule86Attempts(withdrawal)) {
            problems.add("WITHDR_86");
        }
        if (rule87RatePercent(withdrawal)) {
            problems.add("WITHDR_87");
        }
        if (rule88Priority(withdrawal)) {
            problems.add("WITHDR_88");
        }
        if (rule89Amount(withdrawal)) {
            problems.add("WITHDR_89");
        }
        if (rule90FeeAmount(withdrawal)) {
            problems.add("WITHDR_90");
        }
        if (rule91Score(withdrawal)) {
            problems.add("WITHDR_91");
        }
        if (rule92Term(withdrawal)) {
            problems.add("WITHDR_92");
        }
        if (rule93LimitAmount(withdrawal)) {
            problems.add("WITHDR_93");
        }
        if (rule94Attempts(withdrawal)) {
            problems.add("WITHDR_94");
        }
        if (rule95RatePercent(withdrawal)) {
            problems.add("WITHDR_95");
        }
        if (rule96Priority(withdrawal)) {
            problems.add("WITHDR_96");
        }
        if (rule97Amount(withdrawal)) {
            problems.add("WITHDR_97");
        }
        if (rule98FeeAmount(withdrawal)) {
            problems.add("WITHDR_98");
        }
        return problems;
    }

    /** WITHDR_01: amount > 25000. */
    boolean rule1Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WITHDR_02: feeAmount >= 25000. */
    boolean rule2FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WITHDR_03: score >= 25. */
    boolean rule3Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 25;
    }

    /** WITHDR_04: term > 12. */
    boolean rule4Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 12;
    }

    /** WITHDR_05: limitAmount > 25000. */
    boolean rule5LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WITHDR_06: attempts < 40. */
    boolean rule6Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 40;
    }

    /** WITHDR_07: ratePercent >= 22.74. */
    boolean rule7RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("22.74")) >= 0;
    }

    /** WITHDR_08: priority > 14. */
    boolean rule8Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 14;
    }

    /** WITHDR_09: amount > 25000. */
    boolean rule9Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WITHDR_10: feeAmount < 2500. */
    boolean rule10FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WITHDR_11: score >= 16. */
    boolean rule11Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 16;
    }

    /** WITHDR_12: term >= 5. */
    boolean rule12Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 5;
    }

    /** WITHDR_13: limitAmount >= 10000. */
    boolean rule13LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WITHDR_14: attempts >= 17. */
    boolean rule14Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 17;
    }

    /** WITHDR_15: ratePercent >= 15.44. */
    boolean rule15RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("15.44")) >= 0;
    }

    /** WITHDR_16: priority > 25. */
    boolean rule16Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 25;
    }

    /** WITHDR_17: amount > 5000. */
    boolean rule17Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WITHDR_18: feeAmount < 1000. */
    boolean rule18FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WITHDR_19: score > 10. */
    boolean rule19Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 10;
    }

    /** WITHDR_20: term > 13. */
    boolean rule20Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 13;
    }

    /** WITHDR_21: limitAmount < 1000. */
    boolean rule21LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WITHDR_22: attempts >= 8. */
    boolean rule22Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 8;
    }

    /** WITHDR_23: ratePercent < 18.64. */
    boolean rule23RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("18.64")) < 0;
    }

    /** WITHDR_24: priority >= 18. */
    boolean rule24Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 18;
    }

    /** WITHDR_25: amount >= 250. */
    boolean rule25Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WITHDR_26: feeAmount > 25000. */
    boolean rule26FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WITHDR_27: score < 29. */
    boolean rule27Score(Withdrawal withdrawal) {
        return withdrawal.getScore() < 29;
    }

    /** WITHDR_28: term > 11. */
    boolean rule28Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 11;
    }

    /** WITHDR_29: limitAmount > 1000. */
    boolean rule29LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WITHDR_30: attempts >= 33. */
    boolean rule30Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 33;
    }

    /** WITHDR_31: ratePercent < 16.91. */
    boolean rule31RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("16.91")) < 0;
    }

    /** WITHDR_32: priority < 29. */
    boolean rule32Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() < 29;
    }

    /** WITHDR_33: amount >= 25000. */
    boolean rule33Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WITHDR_34: feeAmount >= 2500. */
    boolean rule34FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WITHDR_35: score >= 8. */
    boolean rule35Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 8;
    }

    /** WITHDR_36: term > 17. */
    boolean rule36Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 17;
    }

    /** WITHDR_37: limitAmount < 2500. */
    boolean rule37LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WITHDR_38: attempts > 32. */
    boolean rule38Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() > 32;
    }

    /** WITHDR_39: ratePercent > 14.76. */
    boolean rule39RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("14.76")) > 0;
    }

    /** WITHDR_40: priority > 25. */
    boolean rule40Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 25;
    }

    /** WITHDR_41: amount >= 10000. */
    boolean rule41Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WITHDR_42: feeAmount >= 1000. */
    boolean rule42FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WITHDR_43: score < 30. */
    boolean rule43Score(Withdrawal withdrawal) {
        return withdrawal.getScore() < 30;
    }

    /** WITHDR_44: term > 7. */
    boolean rule44Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 7;
    }

    /** WITHDR_45: limitAmount >= 25000. */
    boolean rule45LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WITHDR_46: attempts < 37. */
    boolean rule46Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 37;
    }

    /** WITHDR_47: ratePercent >= 23.76. */
    boolean rule47RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("23.76")) >= 0;
    }

    /** WITHDR_48: priority > 22. */
    boolean rule48Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 22;
    }

    /** WITHDR_49: amount >= 2500. */
    boolean rule49Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WITHDR_50: feeAmount < 10000. */
    boolean rule50FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WITHDR_51: score >= 17. */
    boolean rule51Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 17;
    }

    /** WITHDR_52: term >= 30. */
    boolean rule52Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 30;
    }

    /** WITHDR_53: limitAmount < 5000. */
    boolean rule53LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WITHDR_54: attempts < 35. */
    boolean rule54Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 35;
    }

    /** WITHDR_55: ratePercent >= 0.63. */
    boolean rule55RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("0.63")) >= 0;
    }

    /** WITHDR_56: priority < 40. */
    boolean rule56Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() < 40;
    }

    /** WITHDR_57: amount < 5000. */
    boolean rule57Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WITHDR_58: feeAmount < 1000. */
    boolean rule58FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WITHDR_59: score >= 29. */
    boolean rule59Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 29;
    }

    /** WITHDR_60: term > 40. */
    boolean rule60Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 40;
    }

    /** WITHDR_61: limitAmount >= 10000. */
    boolean rule61LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WITHDR_62: attempts < 6. */
    boolean rule62Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 6;
    }

    /** WITHDR_63: ratePercent > 18.78. */
    boolean rule63RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("18.78")) > 0;
    }

    /** WITHDR_64: priority >= 22. */
    boolean rule64Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 22;
    }

    /** WITHDR_65: amount > 5000. */
    boolean rule65Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WITHDR_66: feeAmount > 1000. */
    boolean rule66FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WITHDR_67: score >= 29. */
    boolean rule67Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 29;
    }

    /** WITHDR_68: term > 8. */
    boolean rule68Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() > 8;
    }

    /** WITHDR_69: limitAmount >= 1000. */
    boolean rule69LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WITHDR_70: attempts > 4. */
    boolean rule70Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() > 4;
    }

    /** WITHDR_71: ratePercent > 24.82. */
    boolean rule71RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("24.82")) > 0;
    }

    /** WITHDR_72: priority >= 29. */
    boolean rule72Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 29;
    }

    /** WITHDR_73: amount < 2500. */
    boolean rule73Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WITHDR_74: feeAmount > 2500. */
    boolean rule74FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** WITHDR_75: score < 2. */
    boolean rule75Score(Withdrawal withdrawal) {
        return withdrawal.getScore() < 2;
    }

    /** WITHDR_76: term < 16. */
    boolean rule76Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() < 16;
    }

    /** WITHDR_77: limitAmount < 500. */
    boolean rule77LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WITHDR_78: attempts > 10. */
    boolean rule78Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() > 10;
    }

    /** WITHDR_79: ratePercent > 21.68. */
    boolean rule79RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("21.68")) > 0;
    }

    /** WITHDR_80: priority > 31. */
    boolean rule80Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 31;
    }

    /** WITHDR_81: amount > 25000. */
    boolean rule81Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WITHDR_82: feeAmount >= 1000. */
    boolean rule82FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WITHDR_83: score > 20. */
    boolean rule83Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 20;
    }

    /** WITHDR_84: term < 6. */
    boolean rule84Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() < 6;
    }

    /** WITHDR_85: limitAmount >= 10000. */
    boolean rule85LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WITHDR_86: attempts >= 4. */
    boolean rule86Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() >= 4;
    }

    /** WITHDR_87: ratePercent < 6.3. */
    boolean rule87RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("6.3")) < 0;
    }

    /** WITHDR_88: priority >= 29. */
    boolean rule88Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() >= 29;
    }

    /** WITHDR_89: amount < 1000. */
    boolean rule89Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WITHDR_90: feeAmount >= 2500. */
    boolean rule90FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WITHDR_91: score >= 3. */
    boolean rule91Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 3;
    }

    /** WITHDR_92: term >= 24. */
    boolean rule92Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 24;
    }

    /** WITHDR_93: limitAmount >= 25000. */
    boolean rule93LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WITHDR_94: attempts < 34. */
    boolean rule94Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 34;
    }

    /** WITHDR_95: ratePercent < 3.0. */
    boolean rule95RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("3.0")) < 0;
    }

    /** WITHDR_96: priority < 26. */
    boolean rule96Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() < 26;
    }

    /** WITHDR_97: amount > 1000. */
    boolean rule97Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WITHDR_98: feeAmount > 1000. */
    boolean rule98FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}

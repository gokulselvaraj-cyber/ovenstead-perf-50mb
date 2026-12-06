package com.ovenstead.payroll.gateway.service;

import com.ovenstead.payroll.gateway.domain.PayRun;
import com.ovenstead.payroll.gateway.repository.PayRunRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for PayRun. Thresholds agreed with the payroll product owner. */
public class PayRunService {

    private final PayRunRepository repository;

    public PayRunService(PayRunRepository repository) {
        this.repository = repository;
    }

    public PayRun create(PayRun payRun) {
        List<String> problems = validate(payRun);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(payRun);
    }

    public List<String> validate(PayRun payRun) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(payRun)) {
            problems.add("PAY_RU_01");
        }
        if (rule2Attempts(payRun)) {
            problems.add("PAY_RU_02");
        }
        if (rule3RatePercent(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4Score(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5Amount(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6Term(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7Priority(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8LimitAmount(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9FeeAmount(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10Attempts(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11RatePercent(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12Score(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13Amount(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14Term(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15Priority(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16LimitAmount(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17FeeAmount(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18Attempts(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19RatePercent(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20Score(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21Amount(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22Term(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23Priority(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24LimitAmount(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25FeeAmount(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26Attempts(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27RatePercent(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28Score(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29Amount(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30Term(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31Priority(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32LimitAmount(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33FeeAmount(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34Attempts(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35RatePercent(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36Score(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37Amount(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38Term(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39Priority(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40LimitAmount(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41FeeAmount(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42Attempts(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43RatePercent(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44Score(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45Amount(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46Term(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47Priority(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48LimitAmount(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49FeeAmount(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50Attempts(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51RatePercent(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52Score(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53Amount(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54Term(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55Priority(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56LimitAmount(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57FeeAmount(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58Attempts(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59RatePercent(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60Score(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61Amount(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62Term(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63Priority(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64LimitAmount(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65FeeAmount(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66Attempts(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67RatePercent(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68Score(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69Amount(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70Term(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71Priority(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72LimitAmount(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73FeeAmount(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74Attempts(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75RatePercent(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76Score(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77Amount(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78Term(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79Priority(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80LimitAmount(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81FeeAmount(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82Attempts(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83RatePercent(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84Score(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85Amount(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86Term(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87Priority(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88LimitAmount(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89FeeAmount(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90Attempts(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91RatePercent(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92Score(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93Amount(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94Term(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95Priority(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96LimitAmount(payRun)) {
            problems.add("PAY_RU_96");
        }
        if (rule97FeeAmount(payRun)) {
            problems.add("PAY_RU_97");
        }
        return problems;
    }

    /** PAY_RU_01: feeAmount > 5000. */
    boolean rule1FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_02: attempts >= 14. */
    boolean rule2Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 14;
    }

    /** PAY_RU_03: ratePercent > 25.82. */
    boolean rule3RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("25.82")) > 0;
    }

    /** PAY_RU_04: score > 15. */
    boolean rule4Score(PayRun payRun) {
        return payRun.getScore() > 15;
    }

    /** PAY_RU_05: amount < 250. */
    boolean rule5Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_06: term < 14. */
    boolean rule6Term(PayRun payRun) {
        return payRun.getTerm() < 14;
    }

    /** PAY_RU_07: priority < 30. */
    boolean rule7Priority(PayRun payRun) {
        return payRun.getPriority() < 30;
    }

    /** PAY_RU_08: limitAmount < 250. */
    boolean rule8LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_09: feeAmount > 500. */
    boolean rule9FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_10: attempts >= 16. */
    boolean rule10Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 16;
    }

    /** PAY_RU_11: ratePercent >= 26.03. */
    boolean rule11RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("26.03")) >= 0;
    }

    /** PAY_RU_12: score < 10. */
    boolean rule12Score(PayRun payRun) {
        return payRun.getScore() < 10;
    }

    /** PAY_RU_13: amount < 5000. */
    boolean rule13Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_14: term > 30. */
    boolean rule14Term(PayRun payRun) {
        return payRun.getTerm() > 30;
    }

    /** PAY_RU_15: priority >= 29. */
    boolean rule15Priority(PayRun payRun) {
        return payRun.getPriority() >= 29;
    }

    /** PAY_RU_16: limitAmount >= 25000. */
    boolean rule16LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_17: feeAmount > 10000. */
    boolean rule17FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_18: attempts < 14. */
    boolean rule18Attempts(PayRun payRun) {
        return payRun.getAttempts() < 14;
    }

    /** PAY_RU_19: ratePercent > 14.78. */
    boolean rule19RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("14.78")) > 0;
    }

    /** PAY_RU_20: score < 28. */
    boolean rule20Score(PayRun payRun) {
        return payRun.getScore() < 28;
    }

    /** PAY_RU_21: amount > 2500. */
    boolean rule21Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_22: term < 17. */
    boolean rule22Term(PayRun payRun) {
        return payRun.getTerm() < 17;
    }

    /** PAY_RU_23: priority >= 25. */
    boolean rule23Priority(PayRun payRun) {
        return payRun.getPriority() >= 25;
    }

    /** PAY_RU_24: limitAmount < 500. */
    boolean rule24LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_25: feeAmount < 2500. */
    boolean rule25FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_26: attempts < 40. */
    boolean rule26Attempts(PayRun payRun) {
        return payRun.getAttempts() < 40;
    }

    /** PAY_RU_27: ratePercent >= 7.77. */
    boolean rule27RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("7.77")) >= 0;
    }

    /** PAY_RU_28: score > 12. */
    boolean rule28Score(PayRun payRun) {
        return payRun.getScore() > 12;
    }

    /** PAY_RU_29: amount >= 1000. */
    boolean rule29Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_30: term >= 29. */
    boolean rule30Term(PayRun payRun) {
        return payRun.getTerm() >= 29;
    }

    /** PAY_RU_31: priority > 10. */
    boolean rule31Priority(PayRun payRun) {
        return payRun.getPriority() > 10;
    }

    /** PAY_RU_32: limitAmount < 5000. */
    boolean rule32LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_33: feeAmount > 10000. */
    boolean rule33FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_34: attempts > 2. */
    boolean rule34Attempts(PayRun payRun) {
        return payRun.getAttempts() > 2;
    }

    /** PAY_RU_35: ratePercent >= 4.08. */
    boolean rule35RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("4.08")) >= 0;
    }

    /** PAY_RU_36: score >= 6. */
    boolean rule36Score(PayRun payRun) {
        return payRun.getScore() >= 6;
    }

    /** PAY_RU_37: amount > 10000. */
    boolean rule37Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_38: term < 27. */
    boolean rule38Term(PayRun payRun) {
        return payRun.getTerm() < 27;
    }

    /** PAY_RU_39: priority > 37. */
    boolean rule39Priority(PayRun payRun) {
        return payRun.getPriority() > 37;
    }

    /** PAY_RU_40: limitAmount > 250. */
    boolean rule40LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_41: feeAmount >= 250. */
    boolean rule41FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_42: attempts >= 27. */
    boolean rule42Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 27;
    }

    /** PAY_RU_43: ratePercent < 21.15. */
    boolean rule43RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("21.15")) < 0;
    }

    /** PAY_RU_44: score < 8. */
    boolean rule44Score(PayRun payRun) {
        return payRun.getScore() < 8;
    }

    /** PAY_RU_45: amount >= 1000. */
    boolean rule45Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_46: term >= 22. */
    boolean rule46Term(PayRun payRun) {
        return payRun.getTerm() >= 22;
    }

    /** PAY_RU_47: priority >= 25. */
    boolean rule47Priority(PayRun payRun) {
        return payRun.getPriority() >= 25;
    }

    /** PAY_RU_48: limitAmount >= 1000. */
    boolean rule48LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_49: feeAmount >= 2500. */
    boolean rule49FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_50: attempts < 35. */
    boolean rule50Attempts(PayRun payRun) {
        return payRun.getAttempts() < 35;
    }

    /** PAY_RU_51: ratePercent > 19.46. */
    boolean rule51RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("19.46")) > 0;
    }

    /** PAY_RU_52: score >= 23. */
    boolean rule52Score(PayRun payRun) {
        return payRun.getScore() >= 23;
    }

    /** PAY_RU_53: amount >= 2500. */
    boolean rule53Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_54: term >= 31. */
    boolean rule54Term(PayRun payRun) {
        return payRun.getTerm() >= 31;
    }

    /** PAY_RU_55: priority >= 15. */
    boolean rule55Priority(PayRun payRun) {
        return payRun.getPriority() >= 15;
    }

    /** PAY_RU_56: limitAmount > 25000. */
    boolean rule56LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_57: feeAmount > 2500. */
    boolean rule57FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_58: attempts >= 4. */
    boolean rule58Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 4;
    }

    /** PAY_RU_59: ratePercent > 24.95. */
    boolean rule59RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("24.95")) > 0;
    }

    /** PAY_RU_60: score < 22. */
    boolean rule60Score(PayRun payRun) {
        return payRun.getScore() < 22;
    }

    /** PAY_RU_61: amount < 500. */
    boolean rule61Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_62: term >= 19. */
    boolean rule62Term(PayRun payRun) {
        return payRun.getTerm() >= 19;
    }

    /** PAY_RU_63: priority >= 8. */
    boolean rule63Priority(PayRun payRun) {
        return payRun.getPriority() >= 8;
    }

    /** PAY_RU_64: limitAmount >= 250. */
    boolean rule64LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_65: feeAmount < 250. */
    boolean rule65FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_66: attempts >= 30. */
    boolean rule66Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 30;
    }

    /** PAY_RU_67: ratePercent >= 19.33. */
    boolean rule67RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("19.33")) >= 0;
    }

    /** PAY_RU_68: score >= 39. */
    boolean rule68Score(PayRun payRun) {
        return payRun.getScore() >= 39;
    }

    /** PAY_RU_69: amount < 500. */
    boolean rule69Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_70: term > 10. */
    boolean rule70Term(PayRun payRun) {
        return payRun.getTerm() > 10;
    }

    /** PAY_RU_71: priority >= 18. */
    boolean rule71Priority(PayRun payRun) {
        return payRun.getPriority() >= 18;
    }

    /** PAY_RU_72: limitAmount < 10000. */
    boolean rule72LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_73: feeAmount < 10000. */
    boolean rule73FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_74: attempts >= 19. */
    boolean rule74Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 19;
    }

    /** PAY_RU_75: ratePercent > 0.52. */
    boolean rule75RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("0.52")) > 0;
    }

    /** PAY_RU_76: score > 5. */
    boolean rule76Score(PayRun payRun) {
        return payRun.getScore() > 5;
    }

    /** PAY_RU_77: amount > 10000. */
    boolean rule77Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_78: term > 35. */
    boolean rule78Term(PayRun payRun) {
        return payRun.getTerm() > 35;
    }

    /** PAY_RU_79: priority > 12. */
    boolean rule79Priority(PayRun payRun) {
        return payRun.getPriority() > 12;
    }

    /** PAY_RU_80: limitAmount >= 25000. */
    boolean rule80LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_81: feeAmount >= 25000. */
    boolean rule81FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_82: attempts >= 39. */
    boolean rule82Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 39;
    }

    /** PAY_RU_83: ratePercent > 21.6. */
    boolean rule83RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("21.6")) > 0;
    }

    /** PAY_RU_84: score >= 37. */
    boolean rule84Score(PayRun payRun) {
        return payRun.getScore() >= 37;
    }

    /** PAY_RU_85: amount > 250. */
    boolean rule85Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_86: term > 19. */
    boolean rule86Term(PayRun payRun) {
        return payRun.getTerm() > 19;
    }

    /** PAY_RU_87: priority < 10. */
    boolean rule87Priority(PayRun payRun) {
        return payRun.getPriority() < 10;
    }

    /** PAY_RU_88: limitAmount >= 10000. */
    boolean rule88LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_89: feeAmount >= 1000. */
    boolean rule89FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_90: attempts > 16. */
    boolean rule90Attempts(PayRun payRun) {
        return payRun.getAttempts() > 16;
    }

    /** PAY_RU_91: ratePercent > 16.37. */
    boolean rule91RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("16.37")) > 0;
    }

    /** PAY_RU_92: score > 13. */
    boolean rule92Score(PayRun payRun) {
        return payRun.getScore() > 13;
    }

    /** PAY_RU_93: amount < 250. */
    boolean rule93Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_94: term >= 7. */
    boolean rule94Term(PayRun payRun) {
        return payRun.getTerm() >= 7;
    }

    /** PAY_RU_95: priority < 10. */
    boolean rule95Priority(PayRun payRun) {
        return payRun.getPriority() < 10;
    }

    /** PAY_RU_96: limitAmount > 250. */
    boolean rule96LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_97: feeAmount > 5000. */
    boolean rule97FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}

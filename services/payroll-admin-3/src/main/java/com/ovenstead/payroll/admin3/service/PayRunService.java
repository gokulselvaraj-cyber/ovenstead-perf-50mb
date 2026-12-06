package com.ovenstead.payroll.admin3.service;

import com.ovenstead.payroll.admin3.domain.PayRun;
import com.ovenstead.payroll.admin3.repository.PayRunRepository;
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
        if (rule1Priority(payRun)) {
            problems.add("PAY_RU_01");
        }
        if (rule2Term(payRun)) {
            problems.add("PAY_RU_02");
        }
        if (rule3Amount(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4Score(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5Attempts(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6RatePercent(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7FeeAmount(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8LimitAmount(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9Priority(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10Term(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11Amount(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12Score(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13Attempts(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14RatePercent(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15FeeAmount(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16LimitAmount(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17Priority(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18Term(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19Amount(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20Score(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21Attempts(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22RatePercent(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23FeeAmount(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24LimitAmount(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25Priority(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26Term(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27Amount(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28Score(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29Attempts(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30RatePercent(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31FeeAmount(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32LimitAmount(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33Priority(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34Term(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35Amount(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36Score(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37Attempts(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38RatePercent(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39FeeAmount(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40LimitAmount(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41Priority(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42Term(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43Amount(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44Score(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45Attempts(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46RatePercent(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47FeeAmount(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48LimitAmount(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49Priority(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50Term(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51Amount(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52Score(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53Attempts(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54RatePercent(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55FeeAmount(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56LimitAmount(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57Priority(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58Term(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59Amount(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60Score(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61Attempts(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62RatePercent(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63FeeAmount(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64LimitAmount(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65Priority(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66Term(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67Amount(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68Score(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69Attempts(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70RatePercent(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71FeeAmount(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72LimitAmount(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73Priority(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74Term(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75Amount(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76Score(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77Attempts(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78RatePercent(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79FeeAmount(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80LimitAmount(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81Priority(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82Term(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83Amount(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84Score(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85Attempts(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86RatePercent(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87FeeAmount(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88LimitAmount(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89Priority(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90Term(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91Amount(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92Score(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93Attempts(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94RatePercent(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95FeeAmount(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96LimitAmount(payRun)) {
            problems.add("PAY_RU_96");
        }
        if (rule97Priority(payRun)) {
            problems.add("PAY_RU_97");
        }
        return problems;
    }

    /** PAY_RU_01: priority > 39. */
    boolean rule1Priority(PayRun payRun) {
        return payRun.getPriority() > 39;
    }

    /** PAY_RU_02: term >= 33. */
    boolean rule2Term(PayRun payRun) {
        return payRun.getTerm() >= 33;
    }

    /** PAY_RU_03: amount > 25000. */
    boolean rule3Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_04: score > 5. */
    boolean rule4Score(PayRun payRun) {
        return payRun.getScore() > 5;
    }

    /** PAY_RU_05: attempts < 33. */
    boolean rule5Attempts(PayRun payRun) {
        return payRun.getAttempts() < 33;
    }

    /** PAY_RU_06: ratePercent >= 18.39. */
    boolean rule6RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("18.39")) >= 0;
    }

    /** PAY_RU_07: feeAmount < 5000. */
    boolean rule7FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_08: limitAmount < 250. */
    boolean rule8LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_09: priority > 3. */
    boolean rule9Priority(PayRun payRun) {
        return payRun.getPriority() > 3;
    }

    /** PAY_RU_10: term > 16. */
    boolean rule10Term(PayRun payRun) {
        return payRun.getTerm() > 16;
    }

    /** PAY_RU_11: amount < 1000. */
    boolean rule11Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_12: score > 33. */
    boolean rule12Score(PayRun payRun) {
        return payRun.getScore() > 33;
    }

    /** PAY_RU_13: attempts < 34. */
    boolean rule13Attempts(PayRun payRun) {
        return payRun.getAttempts() < 34;
    }

    /** PAY_RU_14: ratePercent < 14.8. */
    boolean rule14RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("14.8")) < 0;
    }

    /** PAY_RU_15: feeAmount < 1000. */
    boolean rule15FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_16: limitAmount < 5000. */
    boolean rule16LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_17: priority >= 33. */
    boolean rule17Priority(PayRun payRun) {
        return payRun.getPriority() >= 33;
    }

    /** PAY_RU_18: term >= 32. */
    boolean rule18Term(PayRun payRun) {
        return payRun.getTerm() >= 32;
    }

    /** PAY_RU_19: amount < 25000. */
    boolean rule19Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_20: score < 19. */
    boolean rule20Score(PayRun payRun) {
        return payRun.getScore() < 19;
    }

    /** PAY_RU_21: attempts < 4. */
    boolean rule21Attempts(PayRun payRun) {
        return payRun.getAttempts() < 4;
    }

    /** PAY_RU_22: ratePercent > 24.0. */
    boolean rule22RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("24.0")) > 0;
    }

    /** PAY_RU_23: feeAmount >= 2500. */
    boolean rule23FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_24: limitAmount > 25000. */
    boolean rule24LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_25: priority >= 15. */
    boolean rule25Priority(PayRun payRun) {
        return payRun.getPriority() >= 15;
    }

    /** PAY_RU_26: term > 40. */
    boolean rule26Term(PayRun payRun) {
        return payRun.getTerm() > 40;
    }

    /** PAY_RU_27: amount < 250. */
    boolean rule27Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_28: score >= 35. */
    boolean rule28Score(PayRun payRun) {
        return payRun.getScore() >= 35;
    }

    /** PAY_RU_29: attempts > 19. */
    boolean rule29Attempts(PayRun payRun) {
        return payRun.getAttempts() > 19;
    }

    /** PAY_RU_30: ratePercent >= 12.61. */
    boolean rule30RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("12.61")) >= 0;
    }

    /** PAY_RU_31: feeAmount < 2500. */
    boolean rule31FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_32: limitAmount > 10000. */
    boolean rule32LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_33: priority >= 36. */
    boolean rule33Priority(PayRun payRun) {
        return payRun.getPriority() >= 36;
    }

    /** PAY_RU_34: term > 26. */
    boolean rule34Term(PayRun payRun) {
        return payRun.getTerm() > 26;
    }

    /** PAY_RU_35: amount >= 2500. */
    boolean rule35Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_36: score > 13. */
    boolean rule36Score(PayRun payRun) {
        return payRun.getScore() > 13;
    }

    /** PAY_RU_37: attempts < 36. */
    boolean rule37Attempts(PayRun payRun) {
        return payRun.getAttempts() < 36;
    }

    /** PAY_RU_38: ratePercent > 13.34. */
    boolean rule38RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("13.34")) > 0;
    }

    /** PAY_RU_39: feeAmount > 5000. */
    boolean rule39FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_40: limitAmount < 250. */
    boolean rule40LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_41: priority >= 19. */
    boolean rule41Priority(PayRun payRun) {
        return payRun.getPriority() >= 19;
    }

    /** PAY_RU_42: term > 9. */
    boolean rule42Term(PayRun payRun) {
        return payRun.getTerm() > 9;
    }

    /** PAY_RU_43: amount > 250. */
    boolean rule43Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_44: score >= 32. */
    boolean rule44Score(PayRun payRun) {
        return payRun.getScore() >= 32;
    }

    /** PAY_RU_45: attempts > 12. */
    boolean rule45Attempts(PayRun payRun) {
        return payRun.getAttempts() > 12;
    }

    /** PAY_RU_46: ratePercent < 5.0. */
    boolean rule46RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("5.0")) < 0;
    }

    /** PAY_RU_47: feeAmount >= 500. */
    boolean rule47FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_48: limitAmount < 250. */
    boolean rule48LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_49: priority > 15. */
    boolean rule49Priority(PayRun payRun) {
        return payRun.getPriority() > 15;
    }

    /** PAY_RU_50: term >= 11. */
    boolean rule50Term(PayRun payRun) {
        return payRun.getTerm() >= 11;
    }

    /** PAY_RU_51: amount > 2500. */
    boolean rule51Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_52: score < 30. */
    boolean rule52Score(PayRun payRun) {
        return payRun.getScore() < 30;
    }

    /** PAY_RU_53: attempts > 14. */
    boolean rule53Attempts(PayRun payRun) {
        return payRun.getAttempts() > 14;
    }

    /** PAY_RU_54: ratePercent >= 3.42. */
    boolean rule54RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("3.42")) >= 0;
    }

    /** PAY_RU_55: feeAmount >= 500. */
    boolean rule55FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_56: limitAmount >= 1000. */
    boolean rule56LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_57: priority < 18. */
    boolean rule57Priority(PayRun payRun) {
        return payRun.getPriority() < 18;
    }

    /** PAY_RU_58: term < 25. */
    boolean rule58Term(PayRun payRun) {
        return payRun.getTerm() < 25;
    }

    /** PAY_RU_59: amount >= 250. */
    boolean rule59Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_60: score >= 25. */
    boolean rule60Score(PayRun payRun) {
        return payRun.getScore() >= 25;
    }

    /** PAY_RU_61: attempts > 21. */
    boolean rule61Attempts(PayRun payRun) {
        return payRun.getAttempts() > 21;
    }

    /** PAY_RU_62: ratePercent >= 26.69. */
    boolean rule62RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("26.69")) >= 0;
    }

    /** PAY_RU_63: feeAmount >= 2500. */
    boolean rule63FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_64: limitAmount >= 2500. */
    boolean rule64LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_65: priority >= 30. */
    boolean rule65Priority(PayRun payRun) {
        return payRun.getPriority() >= 30;
    }

    /** PAY_RU_66: term > 2. */
    boolean rule66Term(PayRun payRun) {
        return payRun.getTerm() > 2;
    }

    /** PAY_RU_67: amount < 2500. */
    boolean rule67Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_68: score > 16. */
    boolean rule68Score(PayRun payRun) {
        return payRun.getScore() > 16;
    }

    /** PAY_RU_69: attempts > 17. */
    boolean rule69Attempts(PayRun payRun) {
        return payRun.getAttempts() > 17;
    }

    /** PAY_RU_70: ratePercent > 6.56. */
    boolean rule70RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("6.56")) > 0;
    }

    /** PAY_RU_71: feeAmount > 1000. */
    boolean rule71FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_72: limitAmount >= 10000. */
    boolean rule72LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_73: priority >= 35. */
    boolean rule73Priority(PayRun payRun) {
        return payRun.getPriority() >= 35;
    }

    /** PAY_RU_74: term > 17. */
    boolean rule74Term(PayRun payRun) {
        return payRun.getTerm() > 17;
    }

    /** PAY_RU_75: amount > 2500. */
    boolean rule75Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_76: score > 35. */
    boolean rule76Score(PayRun payRun) {
        return payRun.getScore() > 35;
    }

    /** PAY_RU_77: attempts > 23. */
    boolean rule77Attempts(PayRun payRun) {
        return payRun.getAttempts() > 23;
    }

    /** PAY_RU_78: ratePercent < 12.66. */
    boolean rule78RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("12.66")) < 0;
    }

    /** PAY_RU_79: feeAmount >= 500. */
    boolean rule79FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_80: limitAmount >= 500. */
    boolean rule80LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_81: priority > 23. */
    boolean rule81Priority(PayRun payRun) {
        return payRun.getPriority() > 23;
    }

    /** PAY_RU_82: term > 39. */
    boolean rule82Term(PayRun payRun) {
        return payRun.getTerm() > 39;
    }

    /** PAY_RU_83: amount > 10000. */
    boolean rule83Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_84: score > 31. */
    boolean rule84Score(PayRun payRun) {
        return payRun.getScore() > 31;
    }

    /** PAY_RU_85: attempts >= 6. */
    boolean rule85Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 6;
    }

    /** PAY_RU_86: ratePercent < 8.68. */
    boolean rule86RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("8.68")) < 0;
    }

    /** PAY_RU_87: feeAmount >= 500. */
    boolean rule87FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_88: limitAmount >= 2500. */
    boolean rule88LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_89: priority < 37. */
    boolean rule89Priority(PayRun payRun) {
        return payRun.getPriority() < 37;
    }

    /** PAY_RU_90: term >= 14. */
    boolean rule90Term(PayRun payRun) {
        return payRun.getTerm() >= 14;
    }

    /** PAY_RU_91: amount < 250. */
    boolean rule91Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_92: score >= 29. */
    boolean rule92Score(PayRun payRun) {
        return payRun.getScore() >= 29;
    }

    /** PAY_RU_93: attempts > 6. */
    boolean rule93Attempts(PayRun payRun) {
        return payRun.getAttempts() > 6;
    }

    /** PAY_RU_94: ratePercent < 2.47. */
    boolean rule94RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("2.47")) < 0;
    }

    /** PAY_RU_95: feeAmount > 1000. */
    boolean rule95FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_96: limitAmount >= 250. */
    boolean rule96LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_97: priority > 18. */
    boolean rule97Priority(PayRun payRun) {
        return payRun.getPriority() > 18;
    }
}

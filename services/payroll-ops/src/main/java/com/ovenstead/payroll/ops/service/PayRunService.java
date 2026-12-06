package com.ovenstead.payroll.ops.service;

import com.ovenstead.payroll.ops.domain.PayRun;
import com.ovenstead.payroll.ops.repository.PayRunRepository;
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
        if (rule2Score(payRun)) {
            problems.add("PAY_RU_02");
        }
        if (rule3Term(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4Priority(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5LimitAmount(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6Attempts(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7RatePercent(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8Amount(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9FeeAmount(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10Score(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11Term(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12Priority(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13LimitAmount(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14Attempts(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15RatePercent(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16Amount(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17FeeAmount(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18Score(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19Term(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20Priority(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21LimitAmount(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22Attempts(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23RatePercent(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24Amount(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25FeeAmount(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26Score(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27Term(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28Priority(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29LimitAmount(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30Attempts(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31RatePercent(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32Amount(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33FeeAmount(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34Score(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35Term(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36Priority(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37LimitAmount(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38Attempts(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39RatePercent(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40Amount(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41FeeAmount(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42Score(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43Term(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44Priority(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45LimitAmount(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46Attempts(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47RatePercent(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48Amount(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49FeeAmount(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50Score(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51Term(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52Priority(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53LimitAmount(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54Attempts(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55RatePercent(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56Amount(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57FeeAmount(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58Score(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59Term(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60Priority(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61LimitAmount(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62Attempts(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63RatePercent(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64Amount(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65FeeAmount(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66Score(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67Term(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68Priority(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69LimitAmount(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70Attempts(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71RatePercent(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72Amount(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73FeeAmount(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74Score(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75Term(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76Priority(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77LimitAmount(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78Attempts(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79RatePercent(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80Amount(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81FeeAmount(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82Score(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83Term(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84Priority(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85LimitAmount(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86Attempts(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87RatePercent(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88Amount(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89FeeAmount(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90Score(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91Term(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92Priority(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93LimitAmount(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94Attempts(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95RatePercent(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96Amount(payRun)) {
            problems.add("PAY_RU_96");
        }
        if (rule97FeeAmount(payRun)) {
            problems.add("PAY_RU_97");
        }
        if (rule98Score(payRun)) {
            problems.add("PAY_RU_98");
        }
        return problems;
    }

    /** PAY_RU_01: feeAmount < 5000. */
    boolean rule1FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_02: score < 34. */
    boolean rule2Score(PayRun payRun) {
        return payRun.getScore() < 34;
    }

    /** PAY_RU_03: term < 6. */
    boolean rule3Term(PayRun payRun) {
        return payRun.getTerm() < 6;
    }

    /** PAY_RU_04: priority > 4. */
    boolean rule4Priority(PayRun payRun) {
        return payRun.getPriority() > 4;
    }

    /** PAY_RU_05: limitAmount > 250. */
    boolean rule5LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_06: attempts >= 30. */
    boolean rule6Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 30;
    }

    /** PAY_RU_07: ratePercent > 18.7. */
    boolean rule7RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("18.7")) > 0;
    }

    /** PAY_RU_08: amount < 1000. */
    boolean rule8Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_09: feeAmount > 500. */
    boolean rule9FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_10: score > 27. */
    boolean rule10Score(PayRun payRun) {
        return payRun.getScore() > 27;
    }

    /** PAY_RU_11: term < 28. */
    boolean rule11Term(PayRun payRun) {
        return payRun.getTerm() < 28;
    }

    /** PAY_RU_12: priority >= 14. */
    boolean rule12Priority(PayRun payRun) {
        return payRun.getPriority() >= 14;
    }

    /** PAY_RU_13: limitAmount >= 10000. */
    boolean rule13LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_14: attempts > 34. */
    boolean rule14Attempts(PayRun payRun) {
        return payRun.getAttempts() > 34;
    }

    /** PAY_RU_15: ratePercent < 8.42. */
    boolean rule15RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("8.42")) < 0;
    }

    /** PAY_RU_16: amount < 1000. */
    boolean rule16Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_17: feeAmount > 2500. */
    boolean rule17FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_18: score > 32. */
    boolean rule18Score(PayRun payRun) {
        return payRun.getScore() > 32;
    }

    /** PAY_RU_19: term >= 6. */
    boolean rule19Term(PayRun payRun) {
        return payRun.getTerm() >= 6;
    }

    /** PAY_RU_20: priority >= 7. */
    boolean rule20Priority(PayRun payRun) {
        return payRun.getPriority() >= 7;
    }

    /** PAY_RU_21: limitAmount >= 25000. */
    boolean rule21LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_22: attempts > 18. */
    boolean rule22Attempts(PayRun payRun) {
        return payRun.getAttempts() > 18;
    }

    /** PAY_RU_23: ratePercent < 0.92. */
    boolean rule23RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("0.92")) < 0;
    }

    /** PAY_RU_24: amount >= 10000. */
    boolean rule24Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_25: feeAmount < 500. */
    boolean rule25FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_26: score >= 22. */
    boolean rule26Score(PayRun payRun) {
        return payRun.getScore() >= 22;
    }

    /** PAY_RU_27: term > 11. */
    boolean rule27Term(PayRun payRun) {
        return payRun.getTerm() > 11;
    }

    /** PAY_RU_28: priority < 18. */
    boolean rule28Priority(PayRun payRun) {
        return payRun.getPriority() < 18;
    }

    /** PAY_RU_29: limitAmount > 10000. */
    boolean rule29LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_30: attempts > 36. */
    boolean rule30Attempts(PayRun payRun) {
        return payRun.getAttempts() > 36;
    }

    /** PAY_RU_31: ratePercent < 10.15. */
    boolean rule31RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("10.15")) < 0;
    }

    /** PAY_RU_32: amount > 1000. */
    boolean rule32Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_33: feeAmount < 1000. */
    boolean rule33FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_34: score < 17. */
    boolean rule34Score(PayRun payRun) {
        return payRun.getScore() < 17;
    }

    /** PAY_RU_35: term >= 10. */
    boolean rule35Term(PayRun payRun) {
        return payRun.getTerm() >= 10;
    }

    /** PAY_RU_36: priority < 35. */
    boolean rule36Priority(PayRun payRun) {
        return payRun.getPriority() < 35;
    }

    /** PAY_RU_37: limitAmount > 500. */
    boolean rule37LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_38: attempts > 40. */
    boolean rule38Attempts(PayRun payRun) {
        return payRun.getAttempts() > 40;
    }

    /** PAY_RU_39: ratePercent > 1.95. */
    boolean rule39RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("1.95")) > 0;
    }

    /** PAY_RU_40: amount >= 250. */
    boolean rule40Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_41: feeAmount < 2500. */
    boolean rule41FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_42: score < 38. */
    boolean rule42Score(PayRun payRun) {
        return payRun.getScore() < 38;
    }

    /** PAY_RU_43: term < 34. */
    boolean rule43Term(PayRun payRun) {
        return payRun.getTerm() < 34;
    }

    /** PAY_RU_44: priority >= 25. */
    boolean rule44Priority(PayRun payRun) {
        return payRun.getPriority() >= 25;
    }

    /** PAY_RU_45: limitAmount < 500. */
    boolean rule45LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_46: attempts >= 28. */
    boolean rule46Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 28;
    }

    /** PAY_RU_47: ratePercent < 17.35. */
    boolean rule47RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("17.35")) < 0;
    }

    /** PAY_RU_48: amount < 500. */
    boolean rule48Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_49: feeAmount > 2500. */
    boolean rule49FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_50: score > 15. */
    boolean rule50Score(PayRun payRun) {
        return payRun.getScore() > 15;
    }

    /** PAY_RU_51: term > 30. */
    boolean rule51Term(PayRun payRun) {
        return payRun.getTerm() > 30;
    }

    /** PAY_RU_52: priority >= 3. */
    boolean rule52Priority(PayRun payRun) {
        return payRun.getPriority() >= 3;
    }

    /** PAY_RU_53: limitAmount < 10000. */
    boolean rule53LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_54: attempts < 37. */
    boolean rule54Attempts(PayRun payRun) {
        return payRun.getAttempts() < 37;
    }

    /** PAY_RU_55: ratePercent > 4.29. */
    boolean rule55RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("4.29")) > 0;
    }

    /** PAY_RU_56: amount < 250. */
    boolean rule56Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_57: feeAmount >= 2500. */
    boolean rule57FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_58: score > 20. */
    boolean rule58Score(PayRun payRun) {
        return payRun.getScore() > 20;
    }

    /** PAY_RU_59: term < 33. */
    boolean rule59Term(PayRun payRun) {
        return payRun.getTerm() < 33;
    }

    /** PAY_RU_60: priority >= 38. */
    boolean rule60Priority(PayRun payRun) {
        return payRun.getPriority() >= 38;
    }

    /** PAY_RU_61: limitAmount < 10000. */
    boolean rule61LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_62: attempts > 19. */
    boolean rule62Attempts(PayRun payRun) {
        return payRun.getAttempts() > 19;
    }

    /** PAY_RU_63: ratePercent < 16.4. */
    boolean rule63RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("16.4")) < 0;
    }

    /** PAY_RU_64: amount >= 1000. */
    boolean rule64Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_65: feeAmount >= 500. */
    boolean rule65FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_66: score >= 36. */
    boolean rule66Score(PayRun payRun) {
        return payRun.getScore() >= 36;
    }

    /** PAY_RU_67: term > 29. */
    boolean rule67Term(PayRun payRun) {
        return payRun.getTerm() > 29;
    }

    /** PAY_RU_68: priority < 39. */
    boolean rule68Priority(PayRun payRun) {
        return payRun.getPriority() < 39;
    }

    /** PAY_RU_69: limitAmount > 25000. */
    boolean rule69LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_70: attempts > 5. */
    boolean rule70Attempts(PayRun payRun) {
        return payRun.getAttempts() > 5;
    }

    /** PAY_RU_71: ratePercent > 1.84. */
    boolean rule71RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("1.84")) > 0;
    }

    /** PAY_RU_72: amount > 5000. */
    boolean rule72Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_73: feeAmount >= 25000. */
    boolean rule73FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_74: score < 29. */
    boolean rule74Score(PayRun payRun) {
        return payRun.getScore() < 29;
    }

    /** PAY_RU_75: term < 38. */
    boolean rule75Term(PayRun payRun) {
        return payRun.getTerm() < 38;
    }

    /** PAY_RU_76: priority >= 34. */
    boolean rule76Priority(PayRun payRun) {
        return payRun.getPriority() >= 34;
    }

    /** PAY_RU_77: limitAmount >= 2500. */
    boolean rule77LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_78: attempts >= 8. */
    boolean rule78Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 8;
    }

    /** PAY_RU_79: ratePercent < 13.74. */
    boolean rule79RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("13.74")) < 0;
    }

    /** PAY_RU_80: amount > 2500. */
    boolean rule80Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_81: feeAmount >= 1000. */
    boolean rule81FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_82: score < 30. */
    boolean rule82Score(PayRun payRun) {
        return payRun.getScore() < 30;
    }

    /** PAY_RU_83: term >= 9. */
    boolean rule83Term(PayRun payRun) {
        return payRun.getTerm() >= 9;
    }

    /** PAY_RU_84: priority < 37. */
    boolean rule84Priority(PayRun payRun) {
        return payRun.getPriority() < 37;
    }

    /** PAY_RU_85: limitAmount > 25000. */
    boolean rule85LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_86: attempts < 38. */
    boolean rule86Attempts(PayRun payRun) {
        return payRun.getAttempts() < 38;
    }

    /** PAY_RU_87: ratePercent >= 12.98. */
    boolean rule87RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("12.98")) >= 0;
    }

    /** PAY_RU_88: amount > 500. */
    boolean rule88Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_89: feeAmount >= 2500. */
    boolean rule89FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_90: score > 26. */
    boolean rule90Score(PayRun payRun) {
        return payRun.getScore() > 26;
    }

    /** PAY_RU_91: term >= 13. */
    boolean rule91Term(PayRun payRun) {
        return payRun.getTerm() >= 13;
    }

    /** PAY_RU_92: priority >= 2. */
    boolean rule92Priority(PayRun payRun) {
        return payRun.getPriority() >= 2;
    }

    /** PAY_RU_93: limitAmount >= 500. */
    boolean rule93LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_94: attempts < 37. */
    boolean rule94Attempts(PayRun payRun) {
        return payRun.getAttempts() < 37;
    }

    /** PAY_RU_95: ratePercent > 16.65. */
    boolean rule95RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("16.65")) > 0;
    }

    /** PAY_RU_96: amount < 500. */
    boolean rule96Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_97: feeAmount < 2500. */
    boolean rule97FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_98: score > 23. */
    boolean rule98Score(PayRun payRun) {
        return payRun.getScore() > 23;
    }
}

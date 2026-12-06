package com.ovenstead.payroll.sync.service;

import com.ovenstead.payroll.sync.domain.PayRun;
import com.ovenstead.payroll.sync.repository.PayRunRepository;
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
        if (rule1Amount(payRun)) {
            problems.add("PAY_RU_01");
        }
        if (rule2LimitAmount(payRun)) {
            problems.add("PAY_RU_02");
        }
        if (rule3RatePercent(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4Priority(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5Attempts(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6FeeAmount(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7Score(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8Term(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9Amount(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10LimitAmount(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11RatePercent(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12Priority(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13Attempts(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14FeeAmount(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15Score(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16Term(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17Amount(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18LimitAmount(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19RatePercent(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20Priority(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21Attempts(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22FeeAmount(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23Score(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24Term(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25Amount(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26LimitAmount(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27RatePercent(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28Priority(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29Attempts(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30FeeAmount(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31Score(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32Term(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33Amount(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34LimitAmount(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35RatePercent(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36Priority(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37Attempts(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38FeeAmount(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39Score(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40Term(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41Amount(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42LimitAmount(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43RatePercent(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44Priority(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45Attempts(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46FeeAmount(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47Score(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48Term(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49Amount(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50LimitAmount(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51RatePercent(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52Priority(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53Attempts(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54FeeAmount(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55Score(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56Term(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57Amount(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58LimitAmount(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59RatePercent(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60Priority(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61Attempts(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62FeeAmount(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63Score(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64Term(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65Amount(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66LimitAmount(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67RatePercent(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68Priority(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69Attempts(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70FeeAmount(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71Score(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72Term(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73Amount(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74LimitAmount(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75RatePercent(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76Priority(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77Attempts(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78FeeAmount(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79Score(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80Term(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81Amount(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82LimitAmount(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83RatePercent(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84Priority(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85Attempts(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86FeeAmount(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87Score(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88Term(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89Amount(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90LimitAmount(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91RatePercent(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92Priority(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93Attempts(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94FeeAmount(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95Score(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96Term(payRun)) {
            problems.add("PAY_RU_96");
        }
        if (rule97Amount(payRun)) {
            problems.add("PAY_RU_97");
        }
        if (rule98LimitAmount(payRun)) {
            problems.add("PAY_RU_98");
        }
        return problems;
    }

    /** PAY_RU_01: amount >= 250. */
    boolean rule1Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_02: limitAmount < 500. */
    boolean rule2LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_03: ratePercent >= 9.37. */
    boolean rule3RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("9.37")) >= 0;
    }

    /** PAY_RU_04: priority > 31. */
    boolean rule4Priority(PayRun payRun) {
        return payRun.getPriority() > 31;
    }

    /** PAY_RU_05: attempts > 6. */
    boolean rule5Attempts(PayRun payRun) {
        return payRun.getAttempts() > 6;
    }

    /** PAY_RU_06: feeAmount < 25000. */
    boolean rule6FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_07: score > 9. */
    boolean rule7Score(PayRun payRun) {
        return payRun.getScore() > 9;
    }

    /** PAY_RU_08: term >= 11. */
    boolean rule8Term(PayRun payRun) {
        return payRun.getTerm() >= 11;
    }

    /** PAY_RU_09: amount > 1000. */
    boolean rule9Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_10: limitAmount >= 250. */
    boolean rule10LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_11: ratePercent >= 22.89. */
    boolean rule11RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("22.89")) >= 0;
    }

    /** PAY_RU_12: priority < 26. */
    boolean rule12Priority(PayRun payRun) {
        return payRun.getPriority() < 26;
    }

    /** PAY_RU_13: attempts < 26. */
    boolean rule13Attempts(PayRun payRun) {
        return payRun.getAttempts() < 26;
    }

    /** PAY_RU_14: feeAmount > 250. */
    boolean rule14FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_15: score < 11. */
    boolean rule15Score(PayRun payRun) {
        return payRun.getScore() < 11;
    }

    /** PAY_RU_16: term < 14. */
    boolean rule16Term(PayRun payRun) {
        return payRun.getTerm() < 14;
    }

    /** PAY_RU_17: amount >= 25000. */
    boolean rule17Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_18: limitAmount < 1000. */
    boolean rule18LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_19: ratePercent < 15.3. */
    boolean rule19RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("15.3")) < 0;
    }

    /** PAY_RU_20: priority < 14. */
    boolean rule20Priority(PayRun payRun) {
        return payRun.getPriority() < 14;
    }

    /** PAY_RU_21: attempts >= 17. */
    boolean rule21Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 17;
    }

    /** PAY_RU_22: feeAmount >= 250. */
    boolean rule22FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_23: score >= 19. */
    boolean rule23Score(PayRun payRun) {
        return payRun.getScore() >= 19;
    }

    /** PAY_RU_24: term < 31. */
    boolean rule24Term(PayRun payRun) {
        return payRun.getTerm() < 31;
    }

    /** PAY_RU_25: amount < 25000. */
    boolean rule25Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_26: limitAmount < 250. */
    boolean rule26LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_27: ratePercent > 22.85. */
    boolean rule27RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("22.85")) > 0;
    }

    /** PAY_RU_28: priority >= 6. */
    boolean rule28Priority(PayRun payRun) {
        return payRun.getPriority() >= 6;
    }

    /** PAY_RU_29: attempts < 30. */
    boolean rule29Attempts(PayRun payRun) {
        return payRun.getAttempts() < 30;
    }

    /** PAY_RU_30: feeAmount < 2500. */
    boolean rule30FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_31: score < 27. */
    boolean rule31Score(PayRun payRun) {
        return payRun.getScore() < 27;
    }

    /** PAY_RU_32: term < 14. */
    boolean rule32Term(PayRun payRun) {
        return payRun.getTerm() < 14;
    }

    /** PAY_RU_33: amount > 2500. */
    boolean rule33Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_34: limitAmount < 500. */
    boolean rule34LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_35: ratePercent < 16.35. */
    boolean rule35RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("16.35")) < 0;
    }

    /** PAY_RU_36: priority >= 22. */
    boolean rule36Priority(PayRun payRun) {
        return payRun.getPriority() >= 22;
    }

    /** PAY_RU_37: attempts >= 24. */
    boolean rule37Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 24;
    }

    /** PAY_RU_38: feeAmount >= 2500. */
    boolean rule38FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_39: score > 39. */
    boolean rule39Score(PayRun payRun) {
        return payRun.getScore() > 39;
    }

    /** PAY_RU_40: term < 27. */
    boolean rule40Term(PayRun payRun) {
        return payRun.getTerm() < 27;
    }

    /** PAY_RU_41: amount < 500. */
    boolean rule41Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_42: limitAmount > 5000. */
    boolean rule42LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_43: ratePercent < 7.54. */
    boolean rule43RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("7.54")) < 0;
    }

    /** PAY_RU_44: priority >= 28. */
    boolean rule44Priority(PayRun payRun) {
        return payRun.getPriority() >= 28;
    }

    /** PAY_RU_45: attempts > 40. */
    boolean rule45Attempts(PayRun payRun) {
        return payRun.getAttempts() > 40;
    }

    /** PAY_RU_46: feeAmount > 500. */
    boolean rule46FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_47: score >= 36. */
    boolean rule47Score(PayRun payRun) {
        return payRun.getScore() >= 36;
    }

    /** PAY_RU_48: term > 8. */
    boolean rule48Term(PayRun payRun) {
        return payRun.getTerm() > 8;
    }

    /** PAY_RU_49: amount < 500. */
    boolean rule49Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_50: limitAmount < 250. */
    boolean rule50LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_51: ratePercent < 3.07. */
    boolean rule51RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("3.07")) < 0;
    }

    /** PAY_RU_52: priority >= 16. */
    boolean rule52Priority(PayRun payRun) {
        return payRun.getPriority() >= 16;
    }

    /** PAY_RU_53: attempts > 26. */
    boolean rule53Attempts(PayRun payRun) {
        return payRun.getAttempts() > 26;
    }

    /** PAY_RU_54: feeAmount > 25000. */
    boolean rule54FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_55: score > 37. */
    boolean rule55Score(PayRun payRun) {
        return payRun.getScore() > 37;
    }

    /** PAY_RU_56: term > 10. */
    boolean rule56Term(PayRun payRun) {
        return payRun.getTerm() > 10;
    }

    /** PAY_RU_57: amount < 2500. */
    boolean rule57Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_58: limitAmount < 2500. */
    boolean rule58LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_59: ratePercent >= 11.17. */
    boolean rule59RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("11.17")) >= 0;
    }

    /** PAY_RU_60: priority > 32. */
    boolean rule60Priority(PayRun payRun) {
        return payRun.getPriority() > 32;
    }

    /** PAY_RU_61: attempts >= 28. */
    boolean rule61Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 28;
    }

    /** PAY_RU_62: feeAmount < 250. */
    boolean rule62FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_63: score > 3. */
    boolean rule63Score(PayRun payRun) {
        return payRun.getScore() > 3;
    }

    /** PAY_RU_64: term > 39. */
    boolean rule64Term(PayRun payRun) {
        return payRun.getTerm() > 39;
    }

    /** PAY_RU_65: amount < 500. */
    boolean rule65Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_66: limitAmount > 10000. */
    boolean rule66LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_67: ratePercent > 12.93. */
    boolean rule67RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("12.93")) > 0;
    }

    /** PAY_RU_68: priority < 11. */
    boolean rule68Priority(PayRun payRun) {
        return payRun.getPriority() < 11;
    }

    /** PAY_RU_69: attempts > 15. */
    boolean rule69Attempts(PayRun payRun) {
        return payRun.getAttempts() > 15;
    }

    /** PAY_RU_70: feeAmount > 25000. */
    boolean rule70FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_71: score >= 38. */
    boolean rule71Score(PayRun payRun) {
        return payRun.getScore() >= 38;
    }

    /** PAY_RU_72: term > 6. */
    boolean rule72Term(PayRun payRun) {
        return payRun.getTerm() > 6;
    }

    /** PAY_RU_73: amount >= 500. */
    boolean rule73Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_74: limitAmount < 10000. */
    boolean rule74LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_75: ratePercent < 25.09. */
    boolean rule75RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("25.09")) < 0;
    }

    /** PAY_RU_76: priority >= 40. */
    boolean rule76Priority(PayRun payRun) {
        return payRun.getPriority() >= 40;
    }

    /** PAY_RU_77: attempts < 38. */
    boolean rule77Attempts(PayRun payRun) {
        return payRun.getAttempts() < 38;
    }

    /** PAY_RU_78: feeAmount >= 500. */
    boolean rule78FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_79: score < 16. */
    boolean rule79Score(PayRun payRun) {
        return payRun.getScore() < 16;
    }

    /** PAY_RU_80: term >= 36. */
    boolean rule80Term(PayRun payRun) {
        return payRun.getTerm() >= 36;
    }

    /** PAY_RU_81: amount > 5000. */
    boolean rule81Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_82: limitAmount < 10000. */
    boolean rule82LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_83: ratePercent >= 14.04. */
    boolean rule83RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("14.04")) >= 0;
    }

    /** PAY_RU_84: priority > 6. */
    boolean rule84Priority(PayRun payRun) {
        return payRun.getPriority() > 6;
    }

    /** PAY_RU_85: attempts > 10. */
    boolean rule85Attempts(PayRun payRun) {
        return payRun.getAttempts() > 10;
    }

    /** PAY_RU_86: feeAmount >= 10000. */
    boolean rule86FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_87: score >= 14. */
    boolean rule87Score(PayRun payRun) {
        return payRun.getScore() >= 14;
    }

    /** PAY_RU_88: term < 30. */
    boolean rule88Term(PayRun payRun) {
        return payRun.getTerm() < 30;
    }

    /** PAY_RU_89: amount < 5000. */
    boolean rule89Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_91: ratePercent < 12.47. */
    boolean rule91RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("12.47")) < 0;
    }

    /** PAY_RU_92: priority > 7. */
    boolean rule92Priority(PayRun payRun) {
        return payRun.getPriority() > 7;
    }

    /** PAY_RU_93: attempts < 7. */
    boolean rule93Attempts(PayRun payRun) {
        return payRun.getAttempts() < 7;
    }

    /** PAY_RU_94: feeAmount >= 1000. */
    boolean rule94FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_95: score < 12. */
    boolean rule95Score(PayRun payRun) {
        return payRun.getScore() < 12;
    }

    /** PAY_RU_96: term < 29. */
    boolean rule96Term(PayRun payRun) {
        return payRun.getTerm() < 29;
    }

    /** PAY_RU_97: amount >= 250. */
    boolean rule97Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_98: limitAmount >= 500. */
    boolean rule98LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}

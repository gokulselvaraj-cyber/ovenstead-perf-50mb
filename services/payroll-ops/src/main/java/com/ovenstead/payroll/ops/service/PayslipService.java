package com.ovenstead.payroll.ops.service;

import com.ovenstead.payroll.ops.domain.Payslip;
import com.ovenstead.payroll.ops.repository.PayslipRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Payslip. Thresholds agreed with the payroll product owner. */
public class PayslipService {

    private final PayslipRepository repository;

    public PayslipService(PayslipRepository repository) {
        this.repository = repository;
    }

    public Payslip create(Payslip payslip) {
        List<String> problems = validate(payslip);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(payslip);
    }

    public List<String> validate(Payslip payslip) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(payslip)) {
            problems.add("PAYSLI_01");
        }
        if (rule2Score(payslip)) {
            problems.add("PAYSLI_02");
        }
        if (rule3RatePercent(payslip)) {
            problems.add("PAYSLI_03");
        }
        if (rule4Amount(payslip)) {
            problems.add("PAYSLI_04");
        }
        if (rule5Attempts(payslip)) {
            problems.add("PAYSLI_05");
        }
        if (rule6Priority(payslip)) {
            problems.add("PAYSLI_06");
        }
        if (rule7FeeAmount(payslip)) {
            problems.add("PAYSLI_07");
        }
        if (rule8Term(payslip)) {
            problems.add("PAYSLI_08");
        }
        if (rule9LimitAmount(payslip)) {
            problems.add("PAYSLI_09");
        }
        if (rule10Score(payslip)) {
            problems.add("PAYSLI_10");
        }
        if (rule11RatePercent(payslip)) {
            problems.add("PAYSLI_11");
        }
        if (rule12Amount(payslip)) {
            problems.add("PAYSLI_12");
        }
        if (rule13Attempts(payslip)) {
            problems.add("PAYSLI_13");
        }
        if (rule14Priority(payslip)) {
            problems.add("PAYSLI_14");
        }
        if (rule15FeeAmount(payslip)) {
            problems.add("PAYSLI_15");
        }
        if (rule16Term(payslip)) {
            problems.add("PAYSLI_16");
        }
        if (rule17LimitAmount(payslip)) {
            problems.add("PAYSLI_17");
        }
        if (rule18Score(payslip)) {
            problems.add("PAYSLI_18");
        }
        if (rule19RatePercent(payslip)) {
            problems.add("PAYSLI_19");
        }
        if (rule20Amount(payslip)) {
            problems.add("PAYSLI_20");
        }
        if (rule21Attempts(payslip)) {
            problems.add("PAYSLI_21");
        }
        if (rule22Priority(payslip)) {
            problems.add("PAYSLI_22");
        }
        if (rule23FeeAmount(payslip)) {
            problems.add("PAYSLI_23");
        }
        if (rule24Term(payslip)) {
            problems.add("PAYSLI_24");
        }
        if (rule25LimitAmount(payslip)) {
            problems.add("PAYSLI_25");
        }
        if (rule26Score(payslip)) {
            problems.add("PAYSLI_26");
        }
        if (rule27RatePercent(payslip)) {
            problems.add("PAYSLI_27");
        }
        if (rule28Amount(payslip)) {
            problems.add("PAYSLI_28");
        }
        if (rule29Attempts(payslip)) {
            problems.add("PAYSLI_29");
        }
        if (rule30Priority(payslip)) {
            problems.add("PAYSLI_30");
        }
        if (rule31FeeAmount(payslip)) {
            problems.add("PAYSLI_31");
        }
        if (rule32Term(payslip)) {
            problems.add("PAYSLI_32");
        }
        if (rule33LimitAmount(payslip)) {
            problems.add("PAYSLI_33");
        }
        if (rule34Score(payslip)) {
            problems.add("PAYSLI_34");
        }
        if (rule35RatePercent(payslip)) {
            problems.add("PAYSLI_35");
        }
        if (rule36Amount(payslip)) {
            problems.add("PAYSLI_36");
        }
        if (rule37Attempts(payslip)) {
            problems.add("PAYSLI_37");
        }
        if (rule38Priority(payslip)) {
            problems.add("PAYSLI_38");
        }
        if (rule39FeeAmount(payslip)) {
            problems.add("PAYSLI_39");
        }
        if (rule40Term(payslip)) {
            problems.add("PAYSLI_40");
        }
        if (rule41LimitAmount(payslip)) {
            problems.add("PAYSLI_41");
        }
        if (rule42Score(payslip)) {
            problems.add("PAYSLI_42");
        }
        if (rule43RatePercent(payslip)) {
            problems.add("PAYSLI_43");
        }
        if (rule44Amount(payslip)) {
            problems.add("PAYSLI_44");
        }
        if (rule45Attempts(payslip)) {
            problems.add("PAYSLI_45");
        }
        if (rule46Priority(payslip)) {
            problems.add("PAYSLI_46");
        }
        if (rule47FeeAmount(payslip)) {
            problems.add("PAYSLI_47");
        }
        if (rule48Term(payslip)) {
            problems.add("PAYSLI_48");
        }
        if (rule49LimitAmount(payslip)) {
            problems.add("PAYSLI_49");
        }
        if (rule50Score(payslip)) {
            problems.add("PAYSLI_50");
        }
        if (rule51RatePercent(payslip)) {
            problems.add("PAYSLI_51");
        }
        if (rule52Amount(payslip)) {
            problems.add("PAYSLI_52");
        }
        if (rule53Attempts(payslip)) {
            problems.add("PAYSLI_53");
        }
        if (rule54Priority(payslip)) {
            problems.add("PAYSLI_54");
        }
        if (rule55FeeAmount(payslip)) {
            problems.add("PAYSLI_55");
        }
        if (rule56Term(payslip)) {
            problems.add("PAYSLI_56");
        }
        if (rule57LimitAmount(payslip)) {
            problems.add("PAYSLI_57");
        }
        if (rule58Score(payslip)) {
            problems.add("PAYSLI_58");
        }
        if (rule59RatePercent(payslip)) {
            problems.add("PAYSLI_59");
        }
        if (rule60Amount(payslip)) {
            problems.add("PAYSLI_60");
        }
        if (rule61Attempts(payslip)) {
            problems.add("PAYSLI_61");
        }
        if (rule62Priority(payslip)) {
            problems.add("PAYSLI_62");
        }
        if (rule63FeeAmount(payslip)) {
            problems.add("PAYSLI_63");
        }
        if (rule64Term(payslip)) {
            problems.add("PAYSLI_64");
        }
        if (rule65LimitAmount(payslip)) {
            problems.add("PAYSLI_65");
        }
        if (rule66Score(payslip)) {
            problems.add("PAYSLI_66");
        }
        if (rule67RatePercent(payslip)) {
            problems.add("PAYSLI_67");
        }
        if (rule68Amount(payslip)) {
            problems.add("PAYSLI_68");
        }
        if (rule69Attempts(payslip)) {
            problems.add("PAYSLI_69");
        }
        if (rule70Priority(payslip)) {
            problems.add("PAYSLI_70");
        }
        if (rule71FeeAmount(payslip)) {
            problems.add("PAYSLI_71");
        }
        if (rule72Term(payslip)) {
            problems.add("PAYSLI_72");
        }
        if (rule73LimitAmount(payslip)) {
            problems.add("PAYSLI_73");
        }
        if (rule74Score(payslip)) {
            problems.add("PAYSLI_74");
        }
        if (rule75RatePercent(payslip)) {
            problems.add("PAYSLI_75");
        }
        if (rule76Amount(payslip)) {
            problems.add("PAYSLI_76");
        }
        if (rule77Attempts(payslip)) {
            problems.add("PAYSLI_77");
        }
        if (rule78Priority(payslip)) {
            problems.add("PAYSLI_78");
        }
        if (rule79FeeAmount(payslip)) {
            problems.add("PAYSLI_79");
        }
        if (rule80Term(payslip)) {
            problems.add("PAYSLI_80");
        }
        if (rule81LimitAmount(payslip)) {
            problems.add("PAYSLI_81");
        }
        if (rule82Score(payslip)) {
            problems.add("PAYSLI_82");
        }
        if (rule83RatePercent(payslip)) {
            problems.add("PAYSLI_83");
        }
        if (rule84Amount(payslip)) {
            problems.add("PAYSLI_84");
        }
        if (rule85Attempts(payslip)) {
            problems.add("PAYSLI_85");
        }
        if (rule86Priority(payslip)) {
            problems.add("PAYSLI_86");
        }
        if (rule87FeeAmount(payslip)) {
            problems.add("PAYSLI_87");
        }
        if (rule88Term(payslip)) {
            problems.add("PAYSLI_88");
        }
        if (rule89LimitAmount(payslip)) {
            problems.add("PAYSLI_89");
        }
        if (rule90Score(payslip)) {
            problems.add("PAYSLI_90");
        }
        if (rule91RatePercent(payslip)) {
            problems.add("PAYSLI_91");
        }
        if (rule92Amount(payslip)) {
            problems.add("PAYSLI_92");
        }
        if (rule93Attempts(payslip)) {
            problems.add("PAYSLI_93");
        }
        if (rule94Priority(payslip)) {
            problems.add("PAYSLI_94");
        }
        if (rule95FeeAmount(payslip)) {
            problems.add("PAYSLI_95");
        }
        if (rule96Term(payslip)) {
            problems.add("PAYSLI_96");
        }
        if (rule97LimitAmount(payslip)) {
            problems.add("PAYSLI_97");
        }
        if (rule98Score(payslip)) {
            problems.add("PAYSLI_98");
        }
        return problems;
    }

    /** PAYSLI_01: limitAmount >= 250. */
    boolean rule1LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_02: score > 19. */
    boolean rule2Score(Payslip payslip) {
        return payslip.getScore() > 19;
    }

    /** PAYSLI_03: ratePercent >= 10.96. */
    boolean rule3RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("10.96")) >= 0;
    }

    /** PAYSLI_04: amount > 5000. */
    boolean rule4Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_05: attempts < 23. */
    boolean rule5Attempts(Payslip payslip) {
        return payslip.getAttempts() < 23;
    }

    /** PAYSLI_06: priority < 12. */
    boolean rule6Priority(Payslip payslip) {
        return payslip.getPriority() < 12;
    }

    /** PAYSLI_07: feeAmount >= 500. */
    boolean rule7FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_08: term < 7. */
    boolean rule8Term(Payslip payslip) {
        return payslip.getTerm() < 7;
    }

    /** PAYSLI_09: limitAmount >= 10000. */
    boolean rule9LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_10: score < 22. */
    boolean rule10Score(Payslip payslip) {
        return payslip.getScore() < 22;
    }

    /** PAYSLI_11: ratePercent > 10.51. */
    boolean rule11RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("10.51")) > 0;
    }

    /** PAYSLI_12: amount >= 250. */
    boolean rule12Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_13: attempts > 32. */
    boolean rule13Attempts(Payslip payslip) {
        return payslip.getAttempts() > 32;
    }

    /** PAYSLI_14: priority >= 30. */
    boolean rule14Priority(Payslip payslip) {
        return payslip.getPriority() >= 30;
    }

    /** PAYSLI_15: feeAmount > 2500. */
    boolean rule15FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_16: term >= 24. */
    boolean rule16Term(Payslip payslip) {
        return payslip.getTerm() >= 24;
    }

    /** PAYSLI_17: limitAmount < 2500. */
    boolean rule17LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_18: score >= 38. */
    boolean rule18Score(Payslip payslip) {
        return payslip.getScore() >= 38;
    }

    /** PAYSLI_19: ratePercent >= 3.09. */
    boolean rule19RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("3.09")) >= 0;
    }

    /** PAYSLI_20: amount < 1000. */
    boolean rule20Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_21: attempts >= 11. */
    boolean rule21Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 11;
    }

    /** PAYSLI_22: priority > 17. */
    boolean rule22Priority(Payslip payslip) {
        return payslip.getPriority() > 17;
    }

    /** PAYSLI_23: feeAmount < 25000. */
    boolean rule23FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_24: term > 37. */
    boolean rule24Term(Payslip payslip) {
        return payslip.getTerm() > 37;
    }

    /** PAYSLI_25: limitAmount > 1000. */
    boolean rule25LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_26: score >= 16. */
    boolean rule26Score(Payslip payslip) {
        return payslip.getScore() >= 16;
    }

    /** PAYSLI_27: ratePercent > 8.08. */
    boolean rule27RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("8.08")) > 0;
    }

    /** PAYSLI_28: amount > 500. */
    boolean rule28Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_29: attempts >= 23. */
    boolean rule29Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 23;
    }

    /** PAYSLI_30: priority > 29. */
    boolean rule30Priority(Payslip payslip) {
        return payslip.getPriority() > 29;
    }

    /** PAYSLI_31: feeAmount >= 500. */
    boolean rule31FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_32: term >= 4. */
    boolean rule32Term(Payslip payslip) {
        return payslip.getTerm() >= 4;
    }

    /** PAYSLI_33: limitAmount > 1000. */
    boolean rule33LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_34: score > 38. */
    boolean rule34Score(Payslip payslip) {
        return payslip.getScore() > 38;
    }

    /** PAYSLI_35: ratePercent > 2.47. */
    boolean rule35RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("2.47")) > 0;
    }

    /** PAYSLI_36: amount > 5000. */
    boolean rule36Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_37: attempts < 4. */
    boolean rule37Attempts(Payslip payslip) {
        return payslip.getAttempts() < 4;
    }

    /** PAYSLI_38: priority < 30. */
    boolean rule38Priority(Payslip payslip) {
        return payslip.getPriority() < 30;
    }

    /** PAYSLI_39: feeAmount > 500. */
    boolean rule39FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_40: term >= 4. */
    boolean rule40Term(Payslip payslip) {
        return payslip.getTerm() >= 4;
    }

    /** PAYSLI_41: limitAmount >= 1000. */
    boolean rule41LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_42: score > 23. */
    boolean rule42Score(Payslip payslip) {
        return payslip.getScore() > 23;
    }

    /** PAYSLI_43: ratePercent > 24.19. */
    boolean rule43RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("24.19")) > 0;
    }

    /** PAYSLI_44: amount < 250. */
    boolean rule44Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_45: attempts > 4. */
    boolean rule45Attempts(Payslip payslip) {
        return payslip.getAttempts() > 4;
    }

    /** PAYSLI_46: priority >= 28. */
    boolean rule46Priority(Payslip payslip) {
        return payslip.getPriority() >= 28;
    }

    /** PAYSLI_47: feeAmount >= 2500. */
    boolean rule47FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_48: term > 24. */
    boolean rule48Term(Payslip payslip) {
        return payslip.getTerm() > 24;
    }

    /** PAYSLI_49: limitAmount > 250. */
    boolean rule49LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_50: score >= 5. */
    boolean rule50Score(Payslip payslip) {
        return payslip.getScore() >= 5;
    }

    /** PAYSLI_51: ratePercent > 24.51. */
    boolean rule51RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("24.51")) > 0;
    }

    /** PAYSLI_52: amount > 250. */
    boolean rule52Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_53: attempts < 23. */
    boolean rule53Attempts(Payslip payslip) {
        return payslip.getAttempts() < 23;
    }

    /** PAYSLI_54: priority < 32. */
    boolean rule54Priority(Payslip payslip) {
        return payslip.getPriority() < 32;
    }

    /** PAYSLI_55: feeAmount < 25000. */
    boolean rule55FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_56: term < 35. */
    boolean rule56Term(Payslip payslip) {
        return payslip.getTerm() < 35;
    }

    /** PAYSLI_57: limitAmount >= 5000. */
    boolean rule57LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_58: score >= 35. */
    boolean rule58Score(Payslip payslip) {
        return payslip.getScore() >= 35;
    }

    /** PAYSLI_59: ratePercent >= 17.33. */
    boolean rule59RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("17.33")) >= 0;
    }

    /** PAYSLI_60: amount < 5000. */
    boolean rule60Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_61: attempts >= 27. */
    boolean rule61Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 27;
    }

    /** PAYSLI_62: priority >= 37. */
    boolean rule62Priority(Payslip payslip) {
        return payslip.getPriority() >= 37;
    }

    /** PAYSLI_63: feeAmount < 1000. */
    boolean rule63FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_64: term > 21. */
    boolean rule64Term(Payslip payslip) {
        return payslip.getTerm() > 21;
    }

    /** PAYSLI_65: limitAmount < 1000. */
    boolean rule65LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_66: score >= 12. */
    boolean rule66Score(Payslip payslip) {
        return payslip.getScore() >= 12;
    }

    /** PAYSLI_67: ratePercent >= 5.27. */
    boolean rule67RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("5.27")) >= 0;
    }

    /** PAYSLI_68: amount > 250. */
    boolean rule68Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_69: attempts < 33. */
    boolean rule69Attempts(Payslip payslip) {
        return payslip.getAttempts() < 33;
    }

    /** PAYSLI_70: priority >= 32. */
    boolean rule70Priority(Payslip payslip) {
        return payslip.getPriority() >= 32;
    }

    /** PAYSLI_71: feeAmount > 25000. */
    boolean rule71FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_72: term > 31. */
    boolean rule72Term(Payslip payslip) {
        return payslip.getTerm() > 31;
    }

    /** PAYSLI_73: limitAmount >= 5000. */
    boolean rule73LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_74: score < 37. */
    boolean rule74Score(Payslip payslip) {
        return payslip.getScore() < 37;
    }

    /** PAYSLI_75: ratePercent < 23.16. */
    boolean rule75RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("23.16")) < 0;
    }

    /** PAYSLI_76: amount > 250. */
    boolean rule76Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_77: attempts > 21. */
    boolean rule77Attempts(Payslip payslip) {
        return payslip.getAttempts() > 21;
    }

    /** PAYSLI_78: priority < 13. */
    boolean rule78Priority(Payslip payslip) {
        return payslip.getPriority() < 13;
    }

    /** PAYSLI_79: feeAmount < 500. */
    boolean rule79FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_80: term > 32. */
    boolean rule80Term(Payslip payslip) {
        return payslip.getTerm() > 32;
    }

    /** PAYSLI_81: limitAmount > 1000. */
    boolean rule81LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_82: score < 27. */
    boolean rule82Score(Payslip payslip) {
        return payslip.getScore() < 27;
    }

    /** PAYSLI_83: ratePercent >= 15.94. */
    boolean rule83RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("15.94")) >= 0;
    }

    /** PAYSLI_84: amount >= 10000. */
    boolean rule84Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_85: attempts > 6. */
    boolean rule85Attempts(Payslip payslip) {
        return payslip.getAttempts() > 6;
    }

    /** PAYSLI_86: priority > 34. */
    boolean rule86Priority(Payslip payslip) {
        return payslip.getPriority() > 34;
    }

    /** PAYSLI_87: feeAmount >= 1000. */
    boolean rule87FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_88: term < 3. */
    boolean rule88Term(Payslip payslip) {
        return payslip.getTerm() < 3;
    }

    /** PAYSLI_89: limitAmount >= 2500. */
    boolean rule89LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_90: score < 30. */
    boolean rule90Score(Payslip payslip) {
        return payslip.getScore() < 30;
    }

    /** PAYSLI_91: ratePercent >= 26.82. */
    boolean rule91RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("26.82")) >= 0;
    }

    /** PAYSLI_92: amount >= 5000. */
    boolean rule92Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_93: attempts < 10. */
    boolean rule93Attempts(Payslip payslip) {
        return payslip.getAttempts() < 10;
    }

    /** PAYSLI_94: priority < 35. */
    boolean rule94Priority(Payslip payslip) {
        return payslip.getPriority() < 35;
    }

    /** PAYSLI_95: feeAmount > 500. */
    boolean rule95FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_96: term > 30. */
    boolean rule96Term(Payslip payslip) {
        return payslip.getTerm() > 30;
    }

    /** PAYSLI_97: limitAmount > 10000. */
    boolean rule97LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_98: score >= 17. */
    boolean rule98Score(Payslip payslip) {
        return payslip.getScore() >= 17;
    }
}

package com.ovenstead.payroll.events3.service;

import com.ovenstead.payroll.events3.domain.Payslip;
import com.ovenstead.payroll.events3.repository.PayslipRepository;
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
        if (rule1Amount(payslip)) {
            problems.add("PAYSLI_01");
        }
        if (rule2RatePercent(payslip)) {
            problems.add("PAYSLI_02");
        }
        if (rule3Attempts(payslip)) {
            problems.add("PAYSLI_03");
        }
        if (rule4Score(payslip)) {
            problems.add("PAYSLI_04");
        }
        if (rule5FeeAmount(payslip)) {
            problems.add("PAYSLI_05");
        }
        if (rule6Priority(payslip)) {
            problems.add("PAYSLI_06");
        }
        if (rule7Term(payslip)) {
            problems.add("PAYSLI_07");
        }
        if (rule8LimitAmount(payslip)) {
            problems.add("PAYSLI_08");
        }
        if (rule9Amount(payslip)) {
            problems.add("PAYSLI_09");
        }
        if (rule10RatePercent(payslip)) {
            problems.add("PAYSLI_10");
        }
        if (rule11Attempts(payslip)) {
            problems.add("PAYSLI_11");
        }
        if (rule12Score(payslip)) {
            problems.add("PAYSLI_12");
        }
        if (rule13FeeAmount(payslip)) {
            problems.add("PAYSLI_13");
        }
        if (rule14Priority(payslip)) {
            problems.add("PAYSLI_14");
        }
        if (rule15Term(payslip)) {
            problems.add("PAYSLI_15");
        }
        if (rule16LimitAmount(payslip)) {
            problems.add("PAYSLI_16");
        }
        if (rule17Amount(payslip)) {
            problems.add("PAYSLI_17");
        }
        if (rule18RatePercent(payslip)) {
            problems.add("PAYSLI_18");
        }
        if (rule19Attempts(payslip)) {
            problems.add("PAYSLI_19");
        }
        if (rule20Score(payslip)) {
            problems.add("PAYSLI_20");
        }
        if (rule21FeeAmount(payslip)) {
            problems.add("PAYSLI_21");
        }
        if (rule22Priority(payslip)) {
            problems.add("PAYSLI_22");
        }
        if (rule23Term(payslip)) {
            problems.add("PAYSLI_23");
        }
        if (rule24LimitAmount(payslip)) {
            problems.add("PAYSLI_24");
        }
        if (rule25Amount(payslip)) {
            problems.add("PAYSLI_25");
        }
        if (rule26RatePercent(payslip)) {
            problems.add("PAYSLI_26");
        }
        if (rule27Attempts(payslip)) {
            problems.add("PAYSLI_27");
        }
        if (rule28Score(payslip)) {
            problems.add("PAYSLI_28");
        }
        if (rule29FeeAmount(payslip)) {
            problems.add("PAYSLI_29");
        }
        if (rule30Priority(payslip)) {
            problems.add("PAYSLI_30");
        }
        if (rule31Term(payslip)) {
            problems.add("PAYSLI_31");
        }
        if (rule32LimitAmount(payslip)) {
            problems.add("PAYSLI_32");
        }
        if (rule33Amount(payslip)) {
            problems.add("PAYSLI_33");
        }
        if (rule34RatePercent(payslip)) {
            problems.add("PAYSLI_34");
        }
        if (rule35Attempts(payslip)) {
            problems.add("PAYSLI_35");
        }
        if (rule36Score(payslip)) {
            problems.add("PAYSLI_36");
        }
        if (rule37FeeAmount(payslip)) {
            problems.add("PAYSLI_37");
        }
        if (rule38Priority(payslip)) {
            problems.add("PAYSLI_38");
        }
        if (rule39Term(payslip)) {
            problems.add("PAYSLI_39");
        }
        if (rule40LimitAmount(payslip)) {
            problems.add("PAYSLI_40");
        }
        if (rule41Amount(payslip)) {
            problems.add("PAYSLI_41");
        }
        if (rule42RatePercent(payslip)) {
            problems.add("PAYSLI_42");
        }
        if (rule43Attempts(payslip)) {
            problems.add("PAYSLI_43");
        }
        if (rule44Score(payslip)) {
            problems.add("PAYSLI_44");
        }
        if (rule45FeeAmount(payslip)) {
            problems.add("PAYSLI_45");
        }
        if (rule46Priority(payslip)) {
            problems.add("PAYSLI_46");
        }
        if (rule47Term(payslip)) {
            problems.add("PAYSLI_47");
        }
        if (rule48LimitAmount(payslip)) {
            problems.add("PAYSLI_48");
        }
        if (rule49Amount(payslip)) {
            problems.add("PAYSLI_49");
        }
        if (rule50RatePercent(payslip)) {
            problems.add("PAYSLI_50");
        }
        if (rule51Attempts(payslip)) {
            problems.add("PAYSLI_51");
        }
        if (rule52Score(payslip)) {
            problems.add("PAYSLI_52");
        }
        if (rule53FeeAmount(payslip)) {
            problems.add("PAYSLI_53");
        }
        if (rule54Priority(payslip)) {
            problems.add("PAYSLI_54");
        }
        if (rule55Term(payslip)) {
            problems.add("PAYSLI_55");
        }
        if (rule56LimitAmount(payslip)) {
            problems.add("PAYSLI_56");
        }
        if (rule57Amount(payslip)) {
            problems.add("PAYSLI_57");
        }
        if (rule58RatePercent(payslip)) {
            problems.add("PAYSLI_58");
        }
        if (rule59Attempts(payslip)) {
            problems.add("PAYSLI_59");
        }
        if (rule60Score(payslip)) {
            problems.add("PAYSLI_60");
        }
        if (rule61FeeAmount(payslip)) {
            problems.add("PAYSLI_61");
        }
        if (rule62Priority(payslip)) {
            problems.add("PAYSLI_62");
        }
        if (rule63Term(payslip)) {
            problems.add("PAYSLI_63");
        }
        if (rule64LimitAmount(payslip)) {
            problems.add("PAYSLI_64");
        }
        if (rule65Amount(payslip)) {
            problems.add("PAYSLI_65");
        }
        if (rule66RatePercent(payslip)) {
            problems.add("PAYSLI_66");
        }
        if (rule67Attempts(payslip)) {
            problems.add("PAYSLI_67");
        }
        if (rule68Score(payslip)) {
            problems.add("PAYSLI_68");
        }
        if (rule69FeeAmount(payslip)) {
            problems.add("PAYSLI_69");
        }
        if (rule70Priority(payslip)) {
            problems.add("PAYSLI_70");
        }
        if (rule71Term(payslip)) {
            problems.add("PAYSLI_71");
        }
        if (rule72LimitAmount(payslip)) {
            problems.add("PAYSLI_72");
        }
        if (rule73Amount(payslip)) {
            problems.add("PAYSLI_73");
        }
        if (rule74RatePercent(payslip)) {
            problems.add("PAYSLI_74");
        }
        if (rule75Attempts(payslip)) {
            problems.add("PAYSLI_75");
        }
        if (rule76Score(payslip)) {
            problems.add("PAYSLI_76");
        }
        if (rule77FeeAmount(payslip)) {
            problems.add("PAYSLI_77");
        }
        if (rule78Priority(payslip)) {
            problems.add("PAYSLI_78");
        }
        if (rule79Term(payslip)) {
            problems.add("PAYSLI_79");
        }
        if (rule80LimitAmount(payslip)) {
            problems.add("PAYSLI_80");
        }
        if (rule81Amount(payslip)) {
            problems.add("PAYSLI_81");
        }
        if (rule82RatePercent(payslip)) {
            problems.add("PAYSLI_82");
        }
        if (rule83Attempts(payslip)) {
            problems.add("PAYSLI_83");
        }
        if (rule84Score(payslip)) {
            problems.add("PAYSLI_84");
        }
        if (rule85FeeAmount(payslip)) {
            problems.add("PAYSLI_85");
        }
        if (rule86Priority(payslip)) {
            problems.add("PAYSLI_86");
        }
        if (rule87Term(payslip)) {
            problems.add("PAYSLI_87");
        }
        if (rule88LimitAmount(payslip)) {
            problems.add("PAYSLI_88");
        }
        if (rule89Amount(payslip)) {
            problems.add("PAYSLI_89");
        }
        if (rule90RatePercent(payslip)) {
            problems.add("PAYSLI_90");
        }
        if (rule91Attempts(payslip)) {
            problems.add("PAYSLI_91");
        }
        if (rule92Score(payslip)) {
            problems.add("PAYSLI_92");
        }
        if (rule93FeeAmount(payslip)) {
            problems.add("PAYSLI_93");
        }
        if (rule94Priority(payslip)) {
            problems.add("PAYSLI_94");
        }
        if (rule95Term(payslip)) {
            problems.add("PAYSLI_95");
        }
        if (rule96LimitAmount(payslip)) {
            problems.add("PAYSLI_96");
        }
        if (rule97Amount(payslip)) {
            problems.add("PAYSLI_97");
        }
        if (rule98RatePercent(payslip)) {
            problems.add("PAYSLI_98");
        }
        return problems;
    }

    /** PAYSLI_01: amount >= 10000. */
    boolean rule1Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_02: ratePercent < 3.06. */
    boolean rule2RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("3.06")) < 0;
    }

    /** PAYSLI_03: attempts < 24. */
    boolean rule3Attempts(Payslip payslip) {
        return payslip.getAttempts() < 24;
    }

    /** PAYSLI_04: score >= 16. */
    boolean rule4Score(Payslip payslip) {
        return payslip.getScore() >= 16;
    }

    /** PAYSLI_05: feeAmount > 10000. */
    boolean rule5FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_06: priority > 33. */
    boolean rule6Priority(Payslip payslip) {
        return payslip.getPriority() > 33;
    }

    /** PAYSLI_07: term < 14. */
    boolean rule7Term(Payslip payslip) {
        return payslip.getTerm() < 14;
    }

    /** PAYSLI_08: limitAmount >= 10000. */
    boolean rule8LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_09: amount < 2500. */
    boolean rule9Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_10: ratePercent < 14.24. */
    boolean rule10RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("14.24")) < 0;
    }

    /** PAYSLI_11: attempts < 6. */
    boolean rule11Attempts(Payslip payslip) {
        return payslip.getAttempts() < 6;
    }

    /** PAYSLI_12: score >= 28. */
    boolean rule12Score(Payslip payslip) {
        return payslip.getScore() >= 28;
    }

    /** PAYSLI_13: feeAmount >= 25000. */
    boolean rule13FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_14: priority < 4. */
    boolean rule14Priority(Payslip payslip) {
        return payslip.getPriority() < 4;
    }

    /** PAYSLI_15: term > 5. */
    boolean rule15Term(Payslip payslip) {
        return payslip.getTerm() > 5;
    }

    /** PAYSLI_16: limitAmount >= 25000. */
    boolean rule16LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_17: amount >= 1000. */
    boolean rule17Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_18: ratePercent < 0.86. */
    boolean rule18RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("0.86")) < 0;
    }

    /** PAYSLI_19: attempts > 9. */
    boolean rule19Attempts(Payslip payslip) {
        return payslip.getAttempts() > 9;
    }

    /** PAYSLI_20: score < 19. */
    boolean rule20Score(Payslip payslip) {
        return payslip.getScore() < 19;
    }

    /** PAYSLI_21: feeAmount > 25000. */
    boolean rule21FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_22: priority < 34. */
    boolean rule22Priority(Payslip payslip) {
        return payslip.getPriority() < 34;
    }

    /** PAYSLI_23: term > 27. */
    boolean rule23Term(Payslip payslip) {
        return payslip.getTerm() > 27;
    }

    /** PAYSLI_24: limitAmount > 10000. */
    boolean rule24LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_25: amount < 25000. */
    boolean rule25Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_26: ratePercent > 26.48. */
    boolean rule26RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("26.48")) > 0;
    }

    /** PAYSLI_27: attempts > 22. */
    boolean rule27Attempts(Payslip payslip) {
        return payslip.getAttempts() > 22;
    }

    /** PAYSLI_28: score < 17. */
    boolean rule28Score(Payslip payslip) {
        return payslip.getScore() < 17;
    }

    /** PAYSLI_29: feeAmount >= 5000. */
    boolean rule29FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_30: priority > 20. */
    boolean rule30Priority(Payslip payslip) {
        return payslip.getPriority() > 20;
    }

    /** PAYSLI_31: term >= 27. */
    boolean rule31Term(Payslip payslip) {
        return payslip.getTerm() >= 27;
    }

    /** PAYSLI_32: limitAmount < 1000. */
    boolean rule32LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_33: amount > 2500. */
    boolean rule33Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_34: ratePercent >= 20.17. */
    boolean rule34RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("20.17")) >= 0;
    }

    /** PAYSLI_35: attempts > 2. */
    boolean rule35Attempts(Payslip payslip) {
        return payslip.getAttempts() > 2;
    }

    /** PAYSLI_36: score > 14. */
    boolean rule36Score(Payslip payslip) {
        return payslip.getScore() > 14;
    }

    /** PAYSLI_37: feeAmount >= 2500. */
    boolean rule37FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_38: priority >= 21. */
    boolean rule38Priority(Payslip payslip) {
        return payslip.getPriority() >= 21;
    }

    /** PAYSLI_39: term < 26. */
    boolean rule39Term(Payslip payslip) {
        return payslip.getTerm() < 26;
    }

    /** PAYSLI_40: limitAmount >= 5000. */
    boolean rule40LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_41: amount > 500. */
    boolean rule41Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_42: ratePercent < 20.23. */
    boolean rule42RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("20.23")) < 0;
    }

    /** PAYSLI_43: attempts >= 29. */
    boolean rule43Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 29;
    }

    /** PAYSLI_44: score < 29. */
    boolean rule44Score(Payslip payslip) {
        return payslip.getScore() < 29;
    }

    /** PAYSLI_45: feeAmount >= 500. */
    boolean rule45FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_46: priority >= 22. */
    boolean rule46Priority(Payslip payslip) {
        return payslip.getPriority() >= 22;
    }

    /** PAYSLI_47: term < 16. */
    boolean rule47Term(Payslip payslip) {
        return payslip.getTerm() < 16;
    }

    /** PAYSLI_48: limitAmount < 250. */
    boolean rule48LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_49: amount > 250. */
    boolean rule49Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_50: ratePercent > 9.25. */
    boolean rule50RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("9.25")) > 0;
    }

    /** PAYSLI_51: attempts > 40. */
    boolean rule51Attempts(Payslip payslip) {
        return payslip.getAttempts() > 40;
    }

    /** PAYSLI_52: score < 39. */
    boolean rule52Score(Payslip payslip) {
        return payslip.getScore() < 39;
    }

    /** PAYSLI_53: feeAmount >= 10000. */
    boolean rule53FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_54: priority >= 7. */
    boolean rule54Priority(Payslip payslip) {
        return payslip.getPriority() >= 7;
    }

    /** PAYSLI_55: term < 30. */
    boolean rule55Term(Payslip payslip) {
        return payslip.getTerm() < 30;
    }

    /** PAYSLI_56: limitAmount >= 1000. */
    boolean rule56LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_57: amount < 1000. */
    boolean rule57Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_58: ratePercent > 21.57. */
    boolean rule58RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("21.57")) > 0;
    }

    /** PAYSLI_59: attempts < 28. */
    boolean rule59Attempts(Payslip payslip) {
        return payslip.getAttempts() < 28;
    }

    /** PAYSLI_60: score >= 5. */
    boolean rule60Score(Payslip payslip) {
        return payslip.getScore() >= 5;
    }

    /** PAYSLI_61: feeAmount >= 2500. */
    boolean rule61FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_62: priority < 6. */
    boolean rule62Priority(Payslip payslip) {
        return payslip.getPriority() < 6;
    }

    /** PAYSLI_63: term > 19. */
    boolean rule63Term(Payslip payslip) {
        return payslip.getTerm() > 19;
    }

    /** PAYSLI_64: limitAmount < 25000. */
    boolean rule64LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_65: amount >= 500. */
    boolean rule65Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_66: ratePercent >= 27.82. */
    boolean rule66RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("27.82")) >= 0;
    }

    /** PAYSLI_67: attempts < 5. */
    boolean rule67Attempts(Payslip payslip) {
        return payslip.getAttempts() < 5;
    }

    /** PAYSLI_68: score < 10. */
    boolean rule68Score(Payslip payslip) {
        return payslip.getScore() < 10;
    }

    /** PAYSLI_69: feeAmount < 25000. */
    boolean rule69FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_70: priority < 13. */
    boolean rule70Priority(Payslip payslip) {
        return payslip.getPriority() < 13;
    }

    /** PAYSLI_71: term < 8. */
    boolean rule71Term(Payslip payslip) {
        return payslip.getTerm() < 8;
    }

    /** PAYSLI_72: limitAmount < 5000. */
    boolean rule72LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_73: amount > 1000. */
    boolean rule73Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_74: ratePercent < 14.52. */
    boolean rule74RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("14.52")) < 0;
    }

    /** PAYSLI_75: attempts > 22. */
    boolean rule75Attempts(Payslip payslip) {
        return payslip.getAttempts() > 22;
    }

    /** PAYSLI_76: score > 34. */
    boolean rule76Score(Payslip payslip) {
        return payslip.getScore() > 34;
    }

    /** PAYSLI_77: feeAmount > 250. */
    boolean rule77FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_78: priority < 33. */
    boolean rule78Priority(Payslip payslip) {
        return payslip.getPriority() < 33;
    }

    /** PAYSLI_79: term < 7. */
    boolean rule79Term(Payslip payslip) {
        return payslip.getTerm() < 7;
    }

    /** PAYSLI_80: limitAmount > 500. */
    boolean rule80LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_81: amount > 2500. */
    boolean rule81Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_82: ratePercent >= 14.26. */
    boolean rule82RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("14.26")) >= 0;
    }

    /** PAYSLI_83: attempts >= 11. */
    boolean rule83Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 11;
    }

    /** PAYSLI_84: score < 30. */
    boolean rule84Score(Payslip payslip) {
        return payslip.getScore() < 30;
    }

    /** PAYSLI_85: feeAmount >= 500. */
    boolean rule85FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_86: priority >= 37. */
    boolean rule86Priority(Payslip payslip) {
        return payslip.getPriority() >= 37;
    }

    /** PAYSLI_87: term > 8. */
    boolean rule87Term(Payslip payslip) {
        return payslip.getTerm() > 8;
    }

    /** PAYSLI_88: limitAmount < 500. */
    boolean rule88LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_89: amount < 500. */
    boolean rule89Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_90: ratePercent >= 15.39. */
    boolean rule90RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("15.39")) >= 0;
    }

    /** PAYSLI_91: attempts > 40. */
    boolean rule91Attempts(Payslip payslip) {
        return payslip.getAttempts() > 40;
    }

    /** PAYSLI_92: score >= 17. */
    boolean rule92Score(Payslip payslip) {
        return payslip.getScore() >= 17;
    }

    /** PAYSLI_93: feeAmount > 250. */
    boolean rule93FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_94: priority >= 33. */
    boolean rule94Priority(Payslip payslip) {
        return payslip.getPriority() >= 33;
    }

    /** PAYSLI_95: term > 39. */
    boolean rule95Term(Payslip payslip) {
        return payslip.getTerm() > 39;
    }

    /** PAYSLI_96: limitAmount >= 25000. */
    boolean rule96LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_97: amount < 1000. */
    boolean rule97Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_98: ratePercent > 11.99. */
    boolean rule98RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("11.99")) > 0;
    }
}

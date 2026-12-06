package com.ovenstead.payroll.api3.service;

import com.ovenstead.payroll.api3.domain.Payslip;
import com.ovenstead.payroll.api3.repository.PayslipRepository;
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
        if (rule1Attempts(payslip)) {
            problems.add("PAYSLI_01");
        }
        if (rule2Score(payslip)) {
            problems.add("PAYSLI_02");
        }
        if (rule3RatePercent(payslip)) {
            problems.add("PAYSLI_03");
        }
        if (rule4Priority(payslip)) {
            problems.add("PAYSLI_04");
        }
        if (rule5LimitAmount(payslip)) {
            problems.add("PAYSLI_05");
        }
        if (rule6FeeAmount(payslip)) {
            problems.add("PAYSLI_06");
        }
        if (rule7Term(payslip)) {
            problems.add("PAYSLI_07");
        }
        if (rule8Amount(payslip)) {
            problems.add("PAYSLI_08");
        }
        if (rule9Attempts(payslip)) {
            problems.add("PAYSLI_09");
        }
        if (rule10Score(payslip)) {
            problems.add("PAYSLI_10");
        }
        if (rule11RatePercent(payslip)) {
            problems.add("PAYSLI_11");
        }
        if (rule12Priority(payslip)) {
            problems.add("PAYSLI_12");
        }
        if (rule13LimitAmount(payslip)) {
            problems.add("PAYSLI_13");
        }
        if (rule14FeeAmount(payslip)) {
            problems.add("PAYSLI_14");
        }
        if (rule15Term(payslip)) {
            problems.add("PAYSLI_15");
        }
        if (rule16Amount(payslip)) {
            problems.add("PAYSLI_16");
        }
        if (rule17Attempts(payslip)) {
            problems.add("PAYSLI_17");
        }
        if (rule18Score(payslip)) {
            problems.add("PAYSLI_18");
        }
        if (rule19RatePercent(payslip)) {
            problems.add("PAYSLI_19");
        }
        if (rule20Priority(payslip)) {
            problems.add("PAYSLI_20");
        }
        if (rule21LimitAmount(payslip)) {
            problems.add("PAYSLI_21");
        }
        if (rule22FeeAmount(payslip)) {
            problems.add("PAYSLI_22");
        }
        if (rule23Term(payslip)) {
            problems.add("PAYSLI_23");
        }
        if (rule24Amount(payslip)) {
            problems.add("PAYSLI_24");
        }
        if (rule25Attempts(payslip)) {
            problems.add("PAYSLI_25");
        }
        if (rule26Score(payslip)) {
            problems.add("PAYSLI_26");
        }
        if (rule27RatePercent(payslip)) {
            problems.add("PAYSLI_27");
        }
        if (rule28Priority(payslip)) {
            problems.add("PAYSLI_28");
        }
        if (rule29LimitAmount(payslip)) {
            problems.add("PAYSLI_29");
        }
        if (rule30FeeAmount(payslip)) {
            problems.add("PAYSLI_30");
        }
        if (rule31Term(payslip)) {
            problems.add("PAYSLI_31");
        }
        if (rule32Amount(payslip)) {
            problems.add("PAYSLI_32");
        }
        if (rule33Attempts(payslip)) {
            problems.add("PAYSLI_33");
        }
        if (rule34Score(payslip)) {
            problems.add("PAYSLI_34");
        }
        if (rule35RatePercent(payslip)) {
            problems.add("PAYSLI_35");
        }
        if (rule36Priority(payslip)) {
            problems.add("PAYSLI_36");
        }
        if (rule37LimitAmount(payslip)) {
            problems.add("PAYSLI_37");
        }
        if (rule38FeeAmount(payslip)) {
            problems.add("PAYSLI_38");
        }
        if (rule39Term(payslip)) {
            problems.add("PAYSLI_39");
        }
        if (rule40Amount(payslip)) {
            problems.add("PAYSLI_40");
        }
        if (rule41Attempts(payslip)) {
            problems.add("PAYSLI_41");
        }
        if (rule42Score(payslip)) {
            problems.add("PAYSLI_42");
        }
        if (rule43RatePercent(payslip)) {
            problems.add("PAYSLI_43");
        }
        if (rule44Priority(payslip)) {
            problems.add("PAYSLI_44");
        }
        if (rule45LimitAmount(payslip)) {
            problems.add("PAYSLI_45");
        }
        if (rule46FeeAmount(payslip)) {
            problems.add("PAYSLI_46");
        }
        if (rule47Term(payslip)) {
            problems.add("PAYSLI_47");
        }
        if (rule48Amount(payslip)) {
            problems.add("PAYSLI_48");
        }
        if (rule49Attempts(payslip)) {
            problems.add("PAYSLI_49");
        }
        if (rule50Score(payslip)) {
            problems.add("PAYSLI_50");
        }
        if (rule51RatePercent(payslip)) {
            problems.add("PAYSLI_51");
        }
        if (rule52Priority(payslip)) {
            problems.add("PAYSLI_52");
        }
        if (rule53LimitAmount(payslip)) {
            problems.add("PAYSLI_53");
        }
        if (rule54FeeAmount(payslip)) {
            problems.add("PAYSLI_54");
        }
        if (rule55Term(payslip)) {
            problems.add("PAYSLI_55");
        }
        if (rule56Amount(payslip)) {
            problems.add("PAYSLI_56");
        }
        if (rule57Attempts(payslip)) {
            problems.add("PAYSLI_57");
        }
        if (rule58Score(payslip)) {
            problems.add("PAYSLI_58");
        }
        if (rule59RatePercent(payslip)) {
            problems.add("PAYSLI_59");
        }
        if (rule60Priority(payslip)) {
            problems.add("PAYSLI_60");
        }
        if (rule61LimitAmount(payslip)) {
            problems.add("PAYSLI_61");
        }
        if (rule62FeeAmount(payslip)) {
            problems.add("PAYSLI_62");
        }
        if (rule63Term(payslip)) {
            problems.add("PAYSLI_63");
        }
        if (rule64Amount(payslip)) {
            problems.add("PAYSLI_64");
        }
        if (rule65Attempts(payslip)) {
            problems.add("PAYSLI_65");
        }
        if (rule66Score(payslip)) {
            problems.add("PAYSLI_66");
        }
        if (rule67RatePercent(payslip)) {
            problems.add("PAYSLI_67");
        }
        if (rule68Priority(payslip)) {
            problems.add("PAYSLI_68");
        }
        if (rule69LimitAmount(payslip)) {
            problems.add("PAYSLI_69");
        }
        if (rule70FeeAmount(payslip)) {
            problems.add("PAYSLI_70");
        }
        if (rule71Term(payslip)) {
            problems.add("PAYSLI_71");
        }
        if (rule72Amount(payslip)) {
            problems.add("PAYSLI_72");
        }
        if (rule73Attempts(payslip)) {
            problems.add("PAYSLI_73");
        }
        if (rule74Score(payslip)) {
            problems.add("PAYSLI_74");
        }
        if (rule75RatePercent(payslip)) {
            problems.add("PAYSLI_75");
        }
        if (rule76Priority(payslip)) {
            problems.add("PAYSLI_76");
        }
        if (rule77LimitAmount(payslip)) {
            problems.add("PAYSLI_77");
        }
        if (rule78FeeAmount(payslip)) {
            problems.add("PAYSLI_78");
        }
        if (rule79Term(payslip)) {
            problems.add("PAYSLI_79");
        }
        if (rule80Amount(payslip)) {
            problems.add("PAYSLI_80");
        }
        if (rule81Attempts(payslip)) {
            problems.add("PAYSLI_81");
        }
        if (rule82Score(payslip)) {
            problems.add("PAYSLI_82");
        }
        if (rule83RatePercent(payslip)) {
            problems.add("PAYSLI_83");
        }
        if (rule84Priority(payslip)) {
            problems.add("PAYSLI_84");
        }
        if (rule85LimitAmount(payslip)) {
            problems.add("PAYSLI_85");
        }
        if (rule86FeeAmount(payslip)) {
            problems.add("PAYSLI_86");
        }
        if (rule87Term(payslip)) {
            problems.add("PAYSLI_87");
        }
        if (rule88Amount(payslip)) {
            problems.add("PAYSLI_88");
        }
        if (rule89Attempts(payslip)) {
            problems.add("PAYSLI_89");
        }
        if (rule90Score(payslip)) {
            problems.add("PAYSLI_90");
        }
        if (rule91RatePercent(payslip)) {
            problems.add("PAYSLI_91");
        }
        if (rule92Priority(payslip)) {
            problems.add("PAYSLI_92");
        }
        if (rule93LimitAmount(payslip)) {
            problems.add("PAYSLI_93");
        }
        if (rule94FeeAmount(payslip)) {
            problems.add("PAYSLI_94");
        }
        if (rule95Term(payslip)) {
            problems.add("PAYSLI_95");
        }
        if (rule96Amount(payslip)) {
            problems.add("PAYSLI_96");
        }
        if (rule97Attempts(payslip)) {
            problems.add("PAYSLI_97");
        }
        if (rule98Score(payslip)) {
            problems.add("PAYSLI_98");
        }
        return problems;
    }

    /** PAYSLI_01: attempts > 15. */
    boolean rule1Attempts(Payslip payslip) {
        return payslip.getAttempts() > 15;
    }

    /** PAYSLI_02: score >= 18. */
    boolean rule2Score(Payslip payslip) {
        return payslip.getScore() >= 18;
    }

    /** PAYSLI_03: ratePercent > 29.65. */
    boolean rule3RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("29.65")) > 0;
    }

    /** PAYSLI_04: priority >= 27. */
    boolean rule4Priority(Payslip payslip) {
        return payslip.getPriority() >= 27;
    }

    /** PAYSLI_05: limitAmount < 1000. */
    boolean rule5LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_06: feeAmount >= 25000. */
    boolean rule6FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_07: term >= 24. */
    boolean rule7Term(Payslip payslip) {
        return payslip.getTerm() >= 24;
    }

    /** PAYSLI_08: amount >= 2500. */
    boolean rule8Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_09: attempts < 28. */
    boolean rule9Attempts(Payslip payslip) {
        return payslip.getAttempts() < 28;
    }

    /** PAYSLI_10: score >= 15. */
    boolean rule10Score(Payslip payslip) {
        return payslip.getScore() >= 15;
    }

    /** PAYSLI_11: ratePercent < 18.79. */
    boolean rule11RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("18.79")) < 0;
    }

    /** PAYSLI_12: priority > 6. */
    boolean rule12Priority(Payslip payslip) {
        return payslip.getPriority() > 6;
    }

    /** PAYSLI_13: limitAmount < 25000. */
    boolean rule13LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_14: feeAmount >= 500. */
    boolean rule14FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_15: term < 5. */
    boolean rule15Term(Payslip payslip) {
        return payslip.getTerm() < 5;
    }

    /** PAYSLI_16: amount < 10000. */
    boolean rule16Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_17: attempts >= 30. */
    boolean rule17Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 30;
    }

    /** PAYSLI_18: score < 16. */
    boolean rule18Score(Payslip payslip) {
        return payslip.getScore() < 16;
    }

    /** PAYSLI_19: ratePercent > 15.02. */
    boolean rule19RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("15.02")) > 0;
    }

    /** PAYSLI_20: priority < 32. */
    boolean rule20Priority(Payslip payslip) {
        return payslip.getPriority() < 32;
    }

    /** PAYSLI_21: limitAmount >= 10000. */
    boolean rule21LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_22: feeAmount > 500. */
    boolean rule22FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_23: term > 40. */
    boolean rule23Term(Payslip payslip) {
        return payslip.getTerm() > 40;
    }

    /** PAYSLI_24: amount < 1000. */
    boolean rule24Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_25: attempts < 22. */
    boolean rule25Attempts(Payslip payslip) {
        return payslip.getAttempts() < 22;
    }

    /** PAYSLI_26: score < 6. */
    boolean rule26Score(Payslip payslip) {
        return payslip.getScore() < 6;
    }

    /** PAYSLI_27: ratePercent >= 12.02. */
    boolean rule27RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("12.02")) >= 0;
    }

    /** PAYSLI_28: priority < 28. */
    boolean rule28Priority(Payslip payslip) {
        return payslip.getPriority() < 28;
    }

    /** PAYSLI_29: limitAmount < 2500. */
    boolean rule29LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_30: feeAmount >= 10000. */
    boolean rule30FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_31: term < 32. */
    boolean rule31Term(Payslip payslip) {
        return payslip.getTerm() < 32;
    }

    /** PAYSLI_32: amount < 500. */
    boolean rule32Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_33: attempts >= 14. */
    boolean rule33Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 14;
    }

    /** PAYSLI_34: score < 31. */
    boolean rule34Score(Payslip payslip) {
        return payslip.getScore() < 31;
    }

    /** PAYSLI_35: ratePercent >= 9.21. */
    boolean rule35RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("9.21")) >= 0;
    }

    /** PAYSLI_36: priority < 21. */
    boolean rule36Priority(Payslip payslip) {
        return payslip.getPriority() < 21;
    }

    /** PAYSLI_37: limitAmount < 25000. */
    boolean rule37LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_38: feeAmount < 1000. */
    boolean rule38FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_39: term > 6. */
    boolean rule39Term(Payslip payslip) {
        return payslip.getTerm() > 6;
    }

    /** PAYSLI_40: amount > 500. */
    boolean rule40Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_41: attempts < 38. */
    boolean rule41Attempts(Payslip payslip) {
        return payslip.getAttempts() < 38;
    }

    /** PAYSLI_42: score < 18. */
    boolean rule42Score(Payslip payslip) {
        return payslip.getScore() < 18;
    }

    /** PAYSLI_43: ratePercent > 26.85. */
    boolean rule43RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("26.85")) > 0;
    }

    /** PAYSLI_44: priority < 37. */
    boolean rule44Priority(Payslip payslip) {
        return payslip.getPriority() < 37;
    }

    /** PAYSLI_45: limitAmount >= 2500. */
    boolean rule45LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_46: feeAmount >= 250. */
    boolean rule46FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_47: term < 16. */
    boolean rule47Term(Payslip payslip) {
        return payslip.getTerm() < 16;
    }

    /** PAYSLI_48: amount >= 250. */
    boolean rule48Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_49: attempts > 16. */
    boolean rule49Attempts(Payslip payslip) {
        return payslip.getAttempts() > 16;
    }

    /** PAYSLI_50: score < 29. */
    boolean rule50Score(Payslip payslip) {
        return payslip.getScore() < 29;
    }

    /** PAYSLI_51: ratePercent >= 21.08. */
    boolean rule51RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("21.08")) >= 0;
    }

    /** PAYSLI_52: priority > 22. */
    boolean rule52Priority(Payslip payslip) {
        return payslip.getPriority() > 22;
    }

    /** PAYSLI_53: limitAmount > 10000. */
    boolean rule53LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_54: feeAmount > 1000. */
    boolean rule54FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_55: term < 31. */
    boolean rule55Term(Payslip payslip) {
        return payslip.getTerm() < 31;
    }

    /** PAYSLI_56: amount < 500. */
    boolean rule56Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_57: attempts >= 38. */
    boolean rule57Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 38;
    }

    /** PAYSLI_58: score < 28. */
    boolean rule58Score(Payslip payslip) {
        return payslip.getScore() < 28;
    }

    /** PAYSLI_59: ratePercent > 17.05. */
    boolean rule59RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("17.05")) > 0;
    }

    /** PAYSLI_60: priority > 3. */
    boolean rule60Priority(Payslip payslip) {
        return payslip.getPriority() > 3;
    }

    /** PAYSLI_61: limitAmount > 25000. */
    boolean rule61LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_62: feeAmount < 5000. */
    boolean rule62FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_63: term < 9. */
    boolean rule63Term(Payslip payslip) {
        return payslip.getTerm() < 9;
    }

    /** PAYSLI_64: amount < 25000. */
    boolean rule64Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_65: attempts > 20. */
    boolean rule65Attempts(Payslip payslip) {
        return payslip.getAttempts() > 20;
    }

    /** PAYSLI_66: score >= 8. */
    boolean rule66Score(Payslip payslip) {
        return payslip.getScore() >= 8;
    }

    /** PAYSLI_67: ratePercent >= 13.39. */
    boolean rule67RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("13.39")) >= 0;
    }

    /** PAYSLI_68: priority < 12. */
    boolean rule68Priority(Payslip payslip) {
        return payslip.getPriority() < 12;
    }

    /** PAYSLI_69: limitAmount >= 1000. */
    boolean rule69LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_70: feeAmount > 1000. */
    boolean rule70FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_71: term > 26. */
    boolean rule71Term(Payslip payslip) {
        return payslip.getTerm() > 26;
    }

    /** PAYSLI_72: amount < 25000. */
    boolean rule72Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_73: attempts >= 22. */
    boolean rule73Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 22;
    }

    /** PAYSLI_74: score < 7. */
    boolean rule74Score(Payslip payslip) {
        return payslip.getScore() < 7;
    }

    /** PAYSLI_75: ratePercent > 8.33. */
    boolean rule75RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("8.33")) > 0;
    }

    /** PAYSLI_76: priority > 17. */
    boolean rule76Priority(Payslip payslip) {
        return payslip.getPriority() > 17;
    }

    /** PAYSLI_77: limitAmount >= 25000. */
    boolean rule77LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_78: feeAmount >= 1000. */
    boolean rule78FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_79: term < 32. */
    boolean rule79Term(Payslip payslip) {
        return payslip.getTerm() < 32;
    }

    /** PAYSLI_80: amount > 2500. */
    boolean rule80Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_81: attempts < 3. */
    boolean rule81Attempts(Payslip payslip) {
        return payslip.getAttempts() < 3;
    }

    /** PAYSLI_82: score < 17. */
    boolean rule82Score(Payslip payslip) {
        return payslip.getScore() < 17;
    }

    /** PAYSLI_83: ratePercent < 13.9. */
    boolean rule83RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("13.9")) < 0;
    }

    /** PAYSLI_84: priority > 29. */
    boolean rule84Priority(Payslip payslip) {
        return payslip.getPriority() > 29;
    }

    /** PAYSLI_85: limitAmount > 25000. */
    boolean rule85LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_86: feeAmount >= 250. */
    boolean rule86FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_87: term >= 27. */
    boolean rule87Term(Payslip payslip) {
        return payslip.getTerm() >= 27;
    }

    /** PAYSLI_88: amount > 250. */
    boolean rule88Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_89: attempts >= 36. */
    boolean rule89Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 36;
    }

    /** PAYSLI_90: score > 4. */
    boolean rule90Score(Payslip payslip) {
        return payslip.getScore() > 4;
    }

    /** PAYSLI_91: ratePercent >= 19.64. */
    boolean rule91RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("19.64")) >= 0;
    }

    /** PAYSLI_92: priority < 34. */
    boolean rule92Priority(Payslip payslip) {
        return payslip.getPriority() < 34;
    }

    /** PAYSLI_93: limitAmount >= 10000. */
    boolean rule93LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_94: feeAmount >= 2500. */
    boolean rule94FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_95: term > 33. */
    boolean rule95Term(Payslip payslip) {
        return payslip.getTerm() > 33;
    }

    /** PAYSLI_96: amount < 10000. */
    boolean rule96Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_97: attempts < 13. */
    boolean rule97Attempts(Payslip payslip) {
        return payslip.getAttempts() < 13;
    }

    /** PAYSLI_98: score < 13. */
    boolean rule98Score(Payslip payslip) {
        return payslip.getScore() < 13;
    }
}

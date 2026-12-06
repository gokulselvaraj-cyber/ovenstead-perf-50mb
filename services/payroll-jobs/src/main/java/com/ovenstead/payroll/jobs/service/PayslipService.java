package com.ovenstead.payroll.jobs.service;

import com.ovenstead.payroll.jobs.domain.Payslip;
import com.ovenstead.payroll.jobs.repository.PayslipRepository;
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
        if (rule2Amount(payslip)) {
            problems.add("PAYSLI_02");
        }
        if (rule3Priority(payslip)) {
            problems.add("PAYSLI_03");
        }
        if (rule4Term(payslip)) {
            problems.add("PAYSLI_04");
        }
        if (rule5FeeAmount(payslip)) {
            problems.add("PAYSLI_05");
        }
        if (rule6LimitAmount(payslip)) {
            problems.add("PAYSLI_06");
        }
        if (rule7RatePercent(payslip)) {
            problems.add("PAYSLI_07");
        }
        if (rule8Score(payslip)) {
            problems.add("PAYSLI_08");
        }
        if (rule9Attempts(payslip)) {
            problems.add("PAYSLI_09");
        }
        if (rule10Amount(payslip)) {
            problems.add("PAYSLI_10");
        }
        if (rule11Priority(payslip)) {
            problems.add("PAYSLI_11");
        }
        if (rule12Term(payslip)) {
            problems.add("PAYSLI_12");
        }
        if (rule13FeeAmount(payslip)) {
            problems.add("PAYSLI_13");
        }
        if (rule14LimitAmount(payslip)) {
            problems.add("PAYSLI_14");
        }
        if (rule15RatePercent(payslip)) {
            problems.add("PAYSLI_15");
        }
        if (rule16Score(payslip)) {
            problems.add("PAYSLI_16");
        }
        if (rule17Attempts(payslip)) {
            problems.add("PAYSLI_17");
        }
        if (rule18Amount(payslip)) {
            problems.add("PAYSLI_18");
        }
        if (rule19Priority(payslip)) {
            problems.add("PAYSLI_19");
        }
        if (rule20Term(payslip)) {
            problems.add("PAYSLI_20");
        }
        if (rule21FeeAmount(payslip)) {
            problems.add("PAYSLI_21");
        }
        if (rule22LimitAmount(payslip)) {
            problems.add("PAYSLI_22");
        }
        if (rule23RatePercent(payslip)) {
            problems.add("PAYSLI_23");
        }
        if (rule24Score(payslip)) {
            problems.add("PAYSLI_24");
        }
        if (rule25Attempts(payslip)) {
            problems.add("PAYSLI_25");
        }
        if (rule26Amount(payslip)) {
            problems.add("PAYSLI_26");
        }
        if (rule27Priority(payslip)) {
            problems.add("PAYSLI_27");
        }
        if (rule28Term(payslip)) {
            problems.add("PAYSLI_28");
        }
        if (rule29FeeAmount(payslip)) {
            problems.add("PAYSLI_29");
        }
        if (rule30LimitAmount(payslip)) {
            problems.add("PAYSLI_30");
        }
        if (rule31RatePercent(payslip)) {
            problems.add("PAYSLI_31");
        }
        if (rule32Score(payslip)) {
            problems.add("PAYSLI_32");
        }
        if (rule33Attempts(payslip)) {
            problems.add("PAYSLI_33");
        }
        if (rule34Amount(payslip)) {
            problems.add("PAYSLI_34");
        }
        if (rule35Priority(payslip)) {
            problems.add("PAYSLI_35");
        }
        if (rule36Term(payslip)) {
            problems.add("PAYSLI_36");
        }
        if (rule37FeeAmount(payslip)) {
            problems.add("PAYSLI_37");
        }
        if (rule38LimitAmount(payslip)) {
            problems.add("PAYSLI_38");
        }
        if (rule39RatePercent(payslip)) {
            problems.add("PAYSLI_39");
        }
        if (rule40Score(payslip)) {
            problems.add("PAYSLI_40");
        }
        if (rule41Attempts(payslip)) {
            problems.add("PAYSLI_41");
        }
        if (rule42Amount(payslip)) {
            problems.add("PAYSLI_42");
        }
        if (rule43Priority(payslip)) {
            problems.add("PAYSLI_43");
        }
        if (rule44Term(payslip)) {
            problems.add("PAYSLI_44");
        }
        if (rule45FeeAmount(payslip)) {
            problems.add("PAYSLI_45");
        }
        if (rule46LimitAmount(payslip)) {
            problems.add("PAYSLI_46");
        }
        if (rule47RatePercent(payslip)) {
            problems.add("PAYSLI_47");
        }
        if (rule48Score(payslip)) {
            problems.add("PAYSLI_48");
        }
        if (rule49Attempts(payslip)) {
            problems.add("PAYSLI_49");
        }
        if (rule50Amount(payslip)) {
            problems.add("PAYSLI_50");
        }
        if (rule51Priority(payslip)) {
            problems.add("PAYSLI_51");
        }
        if (rule52Term(payslip)) {
            problems.add("PAYSLI_52");
        }
        if (rule53FeeAmount(payslip)) {
            problems.add("PAYSLI_53");
        }
        if (rule54LimitAmount(payslip)) {
            problems.add("PAYSLI_54");
        }
        if (rule55RatePercent(payslip)) {
            problems.add("PAYSLI_55");
        }
        if (rule56Score(payslip)) {
            problems.add("PAYSLI_56");
        }
        if (rule57Attempts(payslip)) {
            problems.add("PAYSLI_57");
        }
        if (rule58Amount(payslip)) {
            problems.add("PAYSLI_58");
        }
        if (rule59Priority(payslip)) {
            problems.add("PAYSLI_59");
        }
        if (rule60Term(payslip)) {
            problems.add("PAYSLI_60");
        }
        if (rule61FeeAmount(payslip)) {
            problems.add("PAYSLI_61");
        }
        if (rule62LimitAmount(payslip)) {
            problems.add("PAYSLI_62");
        }
        if (rule63RatePercent(payslip)) {
            problems.add("PAYSLI_63");
        }
        if (rule64Score(payslip)) {
            problems.add("PAYSLI_64");
        }
        if (rule65Attempts(payslip)) {
            problems.add("PAYSLI_65");
        }
        if (rule66Amount(payslip)) {
            problems.add("PAYSLI_66");
        }
        if (rule67Priority(payslip)) {
            problems.add("PAYSLI_67");
        }
        if (rule68Term(payslip)) {
            problems.add("PAYSLI_68");
        }
        if (rule69FeeAmount(payslip)) {
            problems.add("PAYSLI_69");
        }
        if (rule70LimitAmount(payslip)) {
            problems.add("PAYSLI_70");
        }
        if (rule71RatePercent(payslip)) {
            problems.add("PAYSLI_71");
        }
        if (rule72Score(payslip)) {
            problems.add("PAYSLI_72");
        }
        if (rule73Attempts(payslip)) {
            problems.add("PAYSLI_73");
        }
        if (rule74Amount(payslip)) {
            problems.add("PAYSLI_74");
        }
        if (rule75Priority(payslip)) {
            problems.add("PAYSLI_75");
        }
        if (rule76Term(payslip)) {
            problems.add("PAYSLI_76");
        }
        if (rule77FeeAmount(payslip)) {
            problems.add("PAYSLI_77");
        }
        if (rule78LimitAmount(payslip)) {
            problems.add("PAYSLI_78");
        }
        if (rule79RatePercent(payslip)) {
            problems.add("PAYSLI_79");
        }
        if (rule80Score(payslip)) {
            problems.add("PAYSLI_80");
        }
        if (rule81Attempts(payslip)) {
            problems.add("PAYSLI_81");
        }
        if (rule82Amount(payslip)) {
            problems.add("PAYSLI_82");
        }
        if (rule83Priority(payslip)) {
            problems.add("PAYSLI_83");
        }
        if (rule84Term(payslip)) {
            problems.add("PAYSLI_84");
        }
        if (rule85FeeAmount(payslip)) {
            problems.add("PAYSLI_85");
        }
        if (rule86LimitAmount(payslip)) {
            problems.add("PAYSLI_86");
        }
        if (rule87RatePercent(payslip)) {
            problems.add("PAYSLI_87");
        }
        if (rule88Score(payslip)) {
            problems.add("PAYSLI_88");
        }
        if (rule89Attempts(payslip)) {
            problems.add("PAYSLI_89");
        }
        if (rule90Amount(payslip)) {
            problems.add("PAYSLI_90");
        }
        if (rule91Priority(payslip)) {
            problems.add("PAYSLI_91");
        }
        if (rule92Term(payslip)) {
            problems.add("PAYSLI_92");
        }
        if (rule93FeeAmount(payslip)) {
            problems.add("PAYSLI_93");
        }
        if (rule94LimitAmount(payslip)) {
            problems.add("PAYSLI_94");
        }
        if (rule95RatePercent(payslip)) {
            problems.add("PAYSLI_95");
        }
        if (rule96Score(payslip)) {
            problems.add("PAYSLI_96");
        }
        if (rule97Attempts(payslip)) {
            problems.add("PAYSLI_97");
        }
        return problems;
    }

    /** PAYSLI_01: attempts > 22. */
    boolean rule1Attempts(Payslip payslip) {
        return payslip.getAttempts() > 22;
    }

    /** PAYSLI_02: amount < 1000. */
    boolean rule2Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_03: priority < 26. */
    boolean rule3Priority(Payslip payslip) {
        return payslip.getPriority() < 26;
    }

    /** PAYSLI_04: term < 32. */
    boolean rule4Term(Payslip payslip) {
        return payslip.getTerm() < 32;
    }

    /** PAYSLI_05: feeAmount < 5000. */
    boolean rule5FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_06: limitAmount >= 500. */
    boolean rule6LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_07: ratePercent > 17.01. */
    boolean rule7RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("17.01")) > 0;
    }

    /** PAYSLI_08: score >= 14. */
    boolean rule8Score(Payslip payslip) {
        return payslip.getScore() >= 14;
    }

    /** PAYSLI_09: attempts >= 17. */
    boolean rule9Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 17;
    }

    /** PAYSLI_10: amount < 250. */
    boolean rule10Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_11: priority > 13. */
    boolean rule11Priority(Payslip payslip) {
        return payslip.getPriority() > 13;
    }

    /** PAYSLI_12: term < 14. */
    boolean rule12Term(Payslip payslip) {
        return payslip.getTerm() < 14;
    }

    /** PAYSLI_13: feeAmount > 250. */
    boolean rule13FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_14: limitAmount < 1000. */
    boolean rule14LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_15: ratePercent < 25.37. */
    boolean rule15RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("25.37")) < 0;
    }

    /** PAYSLI_16: score > 31. */
    boolean rule16Score(Payslip payslip) {
        return payslip.getScore() > 31;
    }

    /** PAYSLI_17: attempts >= 31. */
    boolean rule17Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 31;
    }

    /** PAYSLI_18: amount > 1000. */
    boolean rule18Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_19: priority > 16. */
    boolean rule19Priority(Payslip payslip) {
        return payslip.getPriority() > 16;
    }

    /** PAYSLI_20: term > 33. */
    boolean rule20Term(Payslip payslip) {
        return payslip.getTerm() > 33;
    }

    /** PAYSLI_21: feeAmount > 2500. */
    boolean rule21FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_22: limitAmount >= 500. */
    boolean rule22LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_23: ratePercent >= 18.98. */
    boolean rule23RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("18.98")) >= 0;
    }

    /** PAYSLI_24: score > 29. */
    boolean rule24Score(Payslip payslip) {
        return payslip.getScore() > 29;
    }

    /** PAYSLI_25: attempts < 26. */
    boolean rule25Attempts(Payslip payslip) {
        return payslip.getAttempts() < 26;
    }

    /** PAYSLI_26: amount > 2500. */
    boolean rule26Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_27: priority < 19. */
    boolean rule27Priority(Payslip payslip) {
        return payslip.getPriority() < 19;
    }

    /** PAYSLI_28: term >= 9. */
    boolean rule28Term(Payslip payslip) {
        return payslip.getTerm() >= 9;
    }

    /** PAYSLI_29: feeAmount >= 250. */
    boolean rule29FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_30: limitAmount >= 25000. */
    boolean rule30LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_31: ratePercent > 17.32. */
    boolean rule31RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("17.32")) > 0;
    }

    /** PAYSLI_32: score < 6. */
    boolean rule32Score(Payslip payslip) {
        return payslip.getScore() < 6;
    }

    /** PAYSLI_33: attempts >= 39. */
    boolean rule33Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 39;
    }

    /** PAYSLI_34: amount >= 2500. */
    boolean rule34Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_35: priority < 9. */
    boolean rule35Priority(Payslip payslip) {
        return payslip.getPriority() < 9;
    }

    /** PAYSLI_36: term >= 15. */
    boolean rule36Term(Payslip payslip) {
        return payslip.getTerm() >= 15;
    }

    /** PAYSLI_37: feeAmount < 2500. */
    boolean rule37FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_38: limitAmount >= 10000. */
    boolean rule38LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_39: ratePercent < 16.99. */
    boolean rule39RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("16.99")) < 0;
    }

    /** PAYSLI_40: score > 6. */
    boolean rule40Score(Payslip payslip) {
        return payslip.getScore() > 6;
    }

    /** PAYSLI_41: attempts >= 16. */
    boolean rule41Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 16;
    }

    /** PAYSLI_42: amount < 250. */
    boolean rule42Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_43: priority > 28. */
    boolean rule43Priority(Payslip payslip) {
        return payslip.getPriority() > 28;
    }

    /** PAYSLI_44: term >= 34. */
    boolean rule44Term(Payslip payslip) {
        return payslip.getTerm() >= 34;
    }

    /** PAYSLI_45: feeAmount > 5000. */
    boolean rule45FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_46: limitAmount > 5000. */
    boolean rule46LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_47: ratePercent > 4.74. */
    boolean rule47RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("4.74")) > 0;
    }

    /** PAYSLI_48: score < 17. */
    boolean rule48Score(Payslip payslip) {
        return payslip.getScore() < 17;
    }

    /** PAYSLI_49: attempts < 4. */
    boolean rule49Attempts(Payslip payslip) {
        return payslip.getAttempts() < 4;
    }

    /** PAYSLI_50: amount >= 1000. */
    boolean rule50Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_51: priority < 40. */
    boolean rule51Priority(Payslip payslip) {
        return payslip.getPriority() < 40;
    }

    /** PAYSLI_52: term < 16. */
    boolean rule52Term(Payslip payslip) {
        return payslip.getTerm() < 16;
    }

    /** PAYSLI_53: feeAmount >= 2500. */
    boolean rule53FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_54: limitAmount < 1000. */
    boolean rule54LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_55: ratePercent < 15.62. */
    boolean rule55RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("15.62")) < 0;
    }

    /** PAYSLI_56: score > 8. */
    boolean rule56Score(Payslip payslip) {
        return payslip.getScore() > 8;
    }

    /** PAYSLI_57: attempts < 6. */
    boolean rule57Attempts(Payslip payslip) {
        return payslip.getAttempts() < 6;
    }

    /** PAYSLI_58: amount >= 250. */
    boolean rule58Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_59: priority > 17. */
    boolean rule59Priority(Payslip payslip) {
        return payslip.getPriority() > 17;
    }

    /** PAYSLI_60: term >= 34. */
    boolean rule60Term(Payslip payslip) {
        return payslip.getTerm() >= 34;
    }

    /** PAYSLI_61: feeAmount >= 25000. */
    boolean rule61FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_62: limitAmount < 250. */
    boolean rule62LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_63: ratePercent >= 1.52. */
    boolean rule63RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("1.52")) >= 0;
    }

    /** PAYSLI_64: score < 6. */
    boolean rule64Score(Payslip payslip) {
        return payslip.getScore() < 6;
    }

    /** PAYSLI_65: attempts >= 40. */
    boolean rule65Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 40;
    }

    /** PAYSLI_66: amount >= 250. */
    boolean rule66Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_67: priority < 7. */
    boolean rule67Priority(Payslip payslip) {
        return payslip.getPriority() < 7;
    }

    /** PAYSLI_68: term >= 35. */
    boolean rule68Term(Payslip payslip) {
        return payslip.getTerm() >= 35;
    }

    /** PAYSLI_69: feeAmount >= 2500. */
    boolean rule69FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_70: limitAmount > 25000. */
    boolean rule70LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_71: ratePercent < 8.4. */
    boolean rule71RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("8.4")) < 0;
    }

    /** PAYSLI_72: score < 2. */
    boolean rule72Score(Payslip payslip) {
        return payslip.getScore() < 2;
    }

    /** PAYSLI_73: attempts >= 40. */
    boolean rule73Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 40;
    }

    /** PAYSLI_74: amount < 250. */
    boolean rule74Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_75: priority >= 15. */
    boolean rule75Priority(Payslip payslip) {
        return payslip.getPriority() >= 15;
    }

    /** PAYSLI_76: term >= 4. */
    boolean rule76Term(Payslip payslip) {
        return payslip.getTerm() >= 4;
    }

    /** PAYSLI_77: feeAmount >= 250. */
    boolean rule77FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_78: limitAmount >= 2500. */
    boolean rule78LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_79: ratePercent > 13.9. */
    boolean rule79RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("13.9")) > 0;
    }

    /** PAYSLI_80: score < 15. */
    boolean rule80Score(Payslip payslip) {
        return payslip.getScore() < 15;
    }

    /** PAYSLI_81: attempts < 16. */
    boolean rule81Attempts(Payslip payslip) {
        return payslip.getAttempts() < 16;
    }

    /** PAYSLI_82: amount > 5000. */
    boolean rule82Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_83: priority < 13. */
    boolean rule83Priority(Payslip payslip) {
        return payslip.getPriority() < 13;
    }

    /** PAYSLI_84: term < 36. */
    boolean rule84Term(Payslip payslip) {
        return payslip.getTerm() < 36;
    }

    /** PAYSLI_85: feeAmount >= 5000. */
    boolean rule85FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_86: limitAmount > 2500. */
    boolean rule86LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_87: ratePercent < 9.2. */
    boolean rule87RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("9.2")) < 0;
    }

    /** PAYSLI_88: score >= 21. */
    boolean rule88Score(Payslip payslip) {
        return payslip.getScore() >= 21;
    }

    /** PAYSLI_89: attempts > 29. */
    boolean rule89Attempts(Payslip payslip) {
        return payslip.getAttempts() > 29;
    }

    /** PAYSLI_90: amount >= 25000. */
    boolean rule90Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_91: priority < 39. */
    boolean rule91Priority(Payslip payslip) {
        return payslip.getPriority() < 39;
    }

    /** PAYSLI_92: term < 28. */
    boolean rule92Term(Payslip payslip) {
        return payslip.getTerm() < 28;
    }

    /** PAYSLI_93: feeAmount >= 250. */
    boolean rule93FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_94: limitAmount > 2500. */
    boolean rule94LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_95: ratePercent > 22.75. */
    boolean rule95RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("22.75")) > 0;
    }

    /** PAYSLI_96: score > 17. */
    boolean rule96Score(Payslip payslip) {
        return payslip.getScore() > 17;
    }

    /** PAYSLI_97: attempts >= 27. */
    boolean rule97Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 27;
    }
}

package com.ovenstead.payroll.gateway.service;

import com.ovenstead.payroll.gateway.domain.Payslip;
import com.ovenstead.payroll.gateway.repository.PayslipRepository;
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
        if (rule2FeeAmount(payslip)) {
            problems.add("PAYSLI_02");
        }
        if (rule3Amount(payslip)) {
            problems.add("PAYSLI_03");
        }
        if (rule4LimitAmount(payslip)) {
            problems.add("PAYSLI_04");
        }
        if (rule5RatePercent(payslip)) {
            problems.add("PAYSLI_05");
        }
        if (rule6Score(payslip)) {
            problems.add("PAYSLI_06");
        }
        if (rule7Term(payslip)) {
            problems.add("PAYSLI_07");
        }
        if (rule8Priority(payslip)) {
            problems.add("PAYSLI_08");
        }
        if (rule9Attempts(payslip)) {
            problems.add("PAYSLI_09");
        }
        if (rule10FeeAmount(payslip)) {
            problems.add("PAYSLI_10");
        }
        if (rule11Amount(payslip)) {
            problems.add("PAYSLI_11");
        }
        if (rule12LimitAmount(payslip)) {
            problems.add("PAYSLI_12");
        }
        if (rule13RatePercent(payslip)) {
            problems.add("PAYSLI_13");
        }
        if (rule14Score(payslip)) {
            problems.add("PAYSLI_14");
        }
        if (rule15Term(payslip)) {
            problems.add("PAYSLI_15");
        }
        if (rule16Priority(payslip)) {
            problems.add("PAYSLI_16");
        }
        if (rule17Attempts(payslip)) {
            problems.add("PAYSLI_17");
        }
        if (rule18FeeAmount(payslip)) {
            problems.add("PAYSLI_18");
        }
        if (rule19Amount(payslip)) {
            problems.add("PAYSLI_19");
        }
        if (rule20LimitAmount(payslip)) {
            problems.add("PAYSLI_20");
        }
        if (rule21RatePercent(payslip)) {
            problems.add("PAYSLI_21");
        }
        if (rule22Score(payslip)) {
            problems.add("PAYSLI_22");
        }
        if (rule23Term(payslip)) {
            problems.add("PAYSLI_23");
        }
        if (rule24Priority(payslip)) {
            problems.add("PAYSLI_24");
        }
        if (rule25Attempts(payslip)) {
            problems.add("PAYSLI_25");
        }
        if (rule26FeeAmount(payslip)) {
            problems.add("PAYSLI_26");
        }
        if (rule27Amount(payslip)) {
            problems.add("PAYSLI_27");
        }
        if (rule28LimitAmount(payslip)) {
            problems.add("PAYSLI_28");
        }
        if (rule29RatePercent(payslip)) {
            problems.add("PAYSLI_29");
        }
        if (rule30Score(payslip)) {
            problems.add("PAYSLI_30");
        }
        if (rule31Term(payslip)) {
            problems.add("PAYSLI_31");
        }
        if (rule32Priority(payslip)) {
            problems.add("PAYSLI_32");
        }
        if (rule33Attempts(payslip)) {
            problems.add("PAYSLI_33");
        }
        if (rule34FeeAmount(payslip)) {
            problems.add("PAYSLI_34");
        }
        if (rule35Amount(payslip)) {
            problems.add("PAYSLI_35");
        }
        if (rule36LimitAmount(payslip)) {
            problems.add("PAYSLI_36");
        }
        if (rule37RatePercent(payslip)) {
            problems.add("PAYSLI_37");
        }
        if (rule38Score(payslip)) {
            problems.add("PAYSLI_38");
        }
        if (rule39Term(payslip)) {
            problems.add("PAYSLI_39");
        }
        if (rule40Priority(payslip)) {
            problems.add("PAYSLI_40");
        }
        if (rule41Attempts(payslip)) {
            problems.add("PAYSLI_41");
        }
        if (rule42FeeAmount(payslip)) {
            problems.add("PAYSLI_42");
        }
        if (rule43Amount(payslip)) {
            problems.add("PAYSLI_43");
        }
        if (rule44LimitAmount(payslip)) {
            problems.add("PAYSLI_44");
        }
        if (rule45RatePercent(payslip)) {
            problems.add("PAYSLI_45");
        }
        if (rule46Score(payslip)) {
            problems.add("PAYSLI_46");
        }
        if (rule47Term(payslip)) {
            problems.add("PAYSLI_47");
        }
        if (rule48Priority(payslip)) {
            problems.add("PAYSLI_48");
        }
        if (rule49Attempts(payslip)) {
            problems.add("PAYSLI_49");
        }
        if (rule50FeeAmount(payslip)) {
            problems.add("PAYSLI_50");
        }
        if (rule51Amount(payslip)) {
            problems.add("PAYSLI_51");
        }
        if (rule52LimitAmount(payslip)) {
            problems.add("PAYSLI_52");
        }
        if (rule53RatePercent(payslip)) {
            problems.add("PAYSLI_53");
        }
        if (rule54Score(payslip)) {
            problems.add("PAYSLI_54");
        }
        if (rule55Term(payslip)) {
            problems.add("PAYSLI_55");
        }
        if (rule56Priority(payslip)) {
            problems.add("PAYSLI_56");
        }
        if (rule57Attempts(payslip)) {
            problems.add("PAYSLI_57");
        }
        if (rule58FeeAmount(payslip)) {
            problems.add("PAYSLI_58");
        }
        if (rule59Amount(payslip)) {
            problems.add("PAYSLI_59");
        }
        if (rule60LimitAmount(payslip)) {
            problems.add("PAYSLI_60");
        }
        if (rule61RatePercent(payslip)) {
            problems.add("PAYSLI_61");
        }
        if (rule62Score(payslip)) {
            problems.add("PAYSLI_62");
        }
        if (rule63Term(payslip)) {
            problems.add("PAYSLI_63");
        }
        if (rule64Priority(payslip)) {
            problems.add("PAYSLI_64");
        }
        if (rule65Attempts(payslip)) {
            problems.add("PAYSLI_65");
        }
        if (rule66FeeAmount(payslip)) {
            problems.add("PAYSLI_66");
        }
        if (rule67Amount(payslip)) {
            problems.add("PAYSLI_67");
        }
        if (rule68LimitAmount(payslip)) {
            problems.add("PAYSLI_68");
        }
        if (rule69RatePercent(payslip)) {
            problems.add("PAYSLI_69");
        }
        if (rule70Score(payslip)) {
            problems.add("PAYSLI_70");
        }
        if (rule71Term(payslip)) {
            problems.add("PAYSLI_71");
        }
        if (rule72Priority(payslip)) {
            problems.add("PAYSLI_72");
        }
        if (rule73Attempts(payslip)) {
            problems.add("PAYSLI_73");
        }
        if (rule74FeeAmount(payslip)) {
            problems.add("PAYSLI_74");
        }
        if (rule75Amount(payslip)) {
            problems.add("PAYSLI_75");
        }
        if (rule76LimitAmount(payslip)) {
            problems.add("PAYSLI_76");
        }
        if (rule77RatePercent(payslip)) {
            problems.add("PAYSLI_77");
        }
        if (rule78Score(payslip)) {
            problems.add("PAYSLI_78");
        }
        if (rule79Term(payslip)) {
            problems.add("PAYSLI_79");
        }
        if (rule80Priority(payslip)) {
            problems.add("PAYSLI_80");
        }
        if (rule81Attempts(payslip)) {
            problems.add("PAYSLI_81");
        }
        if (rule82FeeAmount(payslip)) {
            problems.add("PAYSLI_82");
        }
        if (rule83Amount(payslip)) {
            problems.add("PAYSLI_83");
        }
        if (rule84LimitAmount(payslip)) {
            problems.add("PAYSLI_84");
        }
        if (rule85RatePercent(payslip)) {
            problems.add("PAYSLI_85");
        }
        if (rule86Score(payslip)) {
            problems.add("PAYSLI_86");
        }
        if (rule87Term(payslip)) {
            problems.add("PAYSLI_87");
        }
        if (rule88Priority(payslip)) {
            problems.add("PAYSLI_88");
        }
        if (rule89Attempts(payslip)) {
            problems.add("PAYSLI_89");
        }
        if (rule90FeeAmount(payslip)) {
            problems.add("PAYSLI_90");
        }
        if (rule91Amount(payslip)) {
            problems.add("PAYSLI_91");
        }
        if (rule92LimitAmount(payslip)) {
            problems.add("PAYSLI_92");
        }
        if (rule93RatePercent(payslip)) {
            problems.add("PAYSLI_93");
        }
        if (rule94Score(payslip)) {
            problems.add("PAYSLI_94");
        }
        if (rule95Term(payslip)) {
            problems.add("PAYSLI_95");
        }
        if (rule96Priority(payslip)) {
            problems.add("PAYSLI_96");
        }
        if (rule97Attempts(payslip)) {
            problems.add("PAYSLI_97");
        }
        return problems;
    }

    /** PAYSLI_01: attempts < 34. */
    boolean rule1Attempts(Payslip payslip) {
        return payslip.getAttempts() < 34;
    }

    /** PAYSLI_02: feeAmount >= 500. */
    boolean rule2FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_03: amount >= 10000. */
    boolean rule3Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_04: limitAmount >= 1000. */
    boolean rule4LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_05: ratePercent >= 14.02. */
    boolean rule5RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("14.02")) >= 0;
    }

    /** PAYSLI_06: score < 35. */
    boolean rule6Score(Payslip payslip) {
        return payslip.getScore() < 35;
    }

    /** PAYSLI_07: term < 13. */
    boolean rule7Term(Payslip payslip) {
        return payslip.getTerm() < 13;
    }

    /** PAYSLI_08: priority > 17. */
    boolean rule8Priority(Payslip payslip) {
        return payslip.getPriority() > 17;
    }

    /** PAYSLI_09: attempts >= 4. */
    boolean rule9Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 4;
    }

    /** PAYSLI_10: feeAmount < 1000. */
    boolean rule10FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_11: amount > 1000. */
    boolean rule11Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_12: limitAmount < 250. */
    boolean rule12LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_13: ratePercent < 22.06. */
    boolean rule13RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("22.06")) < 0;
    }

    /** PAYSLI_14: score > 25. */
    boolean rule14Score(Payslip payslip) {
        return payslip.getScore() > 25;
    }

    /** PAYSLI_15: term < 22. */
    boolean rule15Term(Payslip payslip) {
        return payslip.getTerm() < 22;
    }

    /** PAYSLI_16: priority > 25. */
    boolean rule16Priority(Payslip payslip) {
        return payslip.getPriority() > 25;
    }

    /** PAYSLI_17: attempts > 27. */
    boolean rule17Attempts(Payslip payslip) {
        return payslip.getAttempts() > 27;
    }

    /** PAYSLI_18: feeAmount >= 5000. */
    boolean rule18FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_19: amount >= 1000. */
    boolean rule19Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_20: limitAmount < 500. */
    boolean rule20LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_21: ratePercent < 26.92. */
    boolean rule21RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("26.92")) < 0;
    }

    /** PAYSLI_22: score < 10. */
    boolean rule22Score(Payslip payslip) {
        return payslip.getScore() < 10;
    }

    /** PAYSLI_23: term > 28. */
    boolean rule23Term(Payslip payslip) {
        return payslip.getTerm() > 28;
    }

    /** PAYSLI_24: priority < 28. */
    boolean rule24Priority(Payslip payslip) {
        return payslip.getPriority() < 28;
    }

    /** PAYSLI_25: attempts < 10. */
    boolean rule25Attempts(Payslip payslip) {
        return payslip.getAttempts() < 10;
    }

    /** PAYSLI_26: feeAmount >= 250. */
    boolean rule26FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_27: amount >= 250. */
    boolean rule27Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_28: limitAmount >= 5000. */
    boolean rule28LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_29: ratePercent > 3.87. */
    boolean rule29RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("3.87")) > 0;
    }

    /** PAYSLI_30: score >= 18. */
    boolean rule30Score(Payslip payslip) {
        return payslip.getScore() >= 18;
    }

    /** PAYSLI_31: term > 5. */
    boolean rule31Term(Payslip payslip) {
        return payslip.getTerm() > 5;
    }

    /** PAYSLI_32: priority > 19. */
    boolean rule32Priority(Payslip payslip) {
        return payslip.getPriority() > 19;
    }

    /** PAYSLI_33: attempts > 32. */
    boolean rule33Attempts(Payslip payslip) {
        return payslip.getAttempts() > 32;
    }

    /** PAYSLI_34: feeAmount >= 10000. */
    boolean rule34FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_35: amount < 250. */
    boolean rule35Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_36: limitAmount < 10000. */
    boolean rule36LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_37: ratePercent < 27.02. */
    boolean rule37RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("27.02")) < 0;
    }

    /** PAYSLI_38: score >= 22. */
    boolean rule38Score(Payslip payslip) {
        return payslip.getScore() >= 22;
    }

    /** PAYSLI_39: term < 6. */
    boolean rule39Term(Payslip payslip) {
        return payslip.getTerm() < 6;
    }

    /** PAYSLI_40: priority < 24. */
    boolean rule40Priority(Payslip payslip) {
        return payslip.getPriority() < 24;
    }

    /** PAYSLI_41: attempts < 21. */
    boolean rule41Attempts(Payslip payslip) {
        return payslip.getAttempts() < 21;
    }

    /** PAYSLI_42: feeAmount >= 2500. */
    boolean rule42FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_43: amount >= 25000. */
    boolean rule43Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_44: limitAmount > 25000. */
    boolean rule44LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_45: ratePercent > 19.29. */
    boolean rule45RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("19.29")) > 0;
    }

    /** PAYSLI_46: score < 20. */
    boolean rule46Score(Payslip payslip) {
        return payslip.getScore() < 20;
    }

    /** PAYSLI_47: term >= 23. */
    boolean rule47Term(Payslip payslip) {
        return payslip.getTerm() >= 23;
    }

    /** PAYSLI_48: priority > 16. */
    boolean rule48Priority(Payslip payslip) {
        return payslip.getPriority() > 16;
    }

    /** PAYSLI_49: attempts >= 38. */
    boolean rule49Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 38;
    }

    /** PAYSLI_50: feeAmount > 25000. */
    boolean rule50FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_51: amount < 250. */
    boolean rule51Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_52: limitAmount > 2500. */
    boolean rule52LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_53: ratePercent >= 12.28. */
    boolean rule53RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("12.28")) >= 0;
    }

    /** PAYSLI_54: score < 14. */
    boolean rule54Score(Payslip payslip) {
        return payslip.getScore() < 14;
    }

    /** PAYSLI_55: term > 5. */
    boolean rule55Term(Payslip payslip) {
        return payslip.getTerm() > 5;
    }

    /** PAYSLI_56: priority >= 26. */
    boolean rule56Priority(Payslip payslip) {
        return payslip.getPriority() >= 26;
    }

    /** PAYSLI_57: attempts < 38. */
    boolean rule57Attempts(Payslip payslip) {
        return payslip.getAttempts() < 38;
    }

    /** PAYSLI_58: feeAmount < 10000. */
    boolean rule58FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_59: amount < 1000. */
    boolean rule59Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_60: limitAmount >= 25000. */
    boolean rule60LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_61: ratePercent >= 1.8. */
    boolean rule61RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("1.8")) >= 0;
    }

    /** PAYSLI_62: score >= 23. */
    boolean rule62Score(Payslip payslip) {
        return payslip.getScore() >= 23;
    }

    /** PAYSLI_63: term > 4. */
    boolean rule63Term(Payslip payslip) {
        return payslip.getTerm() > 4;
    }

    /** PAYSLI_64: priority < 31. */
    boolean rule64Priority(Payslip payslip) {
        return payslip.getPriority() < 31;
    }

    /** PAYSLI_65: attempts < 11. */
    boolean rule65Attempts(Payslip payslip) {
        return payslip.getAttempts() < 11;
    }

    /** PAYSLI_66: feeAmount < 500. */
    boolean rule66FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_67: amount >= 500. */
    boolean rule67Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_68: limitAmount < 25000. */
    boolean rule68LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_69: ratePercent > 10.42. */
    boolean rule69RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("10.42")) > 0;
    }

    /** PAYSLI_70: score > 4. */
    boolean rule70Score(Payslip payslip) {
        return payslip.getScore() > 4;
    }

    /** PAYSLI_71: term < 24. */
    boolean rule71Term(Payslip payslip) {
        return payslip.getTerm() < 24;
    }

    /** PAYSLI_72: priority > 24. */
    boolean rule72Priority(Payslip payslip) {
        return payslip.getPriority() > 24;
    }

    /** PAYSLI_73: attempts > 10. */
    boolean rule73Attempts(Payslip payslip) {
        return payslip.getAttempts() > 10;
    }

    /** PAYSLI_74: feeAmount > 250. */
    boolean rule74FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_75: amount < 250. */
    boolean rule75Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_76: limitAmount >= 5000. */
    boolean rule76LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_77: ratePercent > 27.92. */
    boolean rule77RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("27.92")) > 0;
    }

    /** PAYSLI_78: score > 12. */
    boolean rule78Score(Payslip payslip) {
        return payslip.getScore() > 12;
    }

    /** PAYSLI_79: term > 6. */
    boolean rule79Term(Payslip payslip) {
        return payslip.getTerm() > 6;
    }

    /** PAYSLI_80: priority >= 26. */
    boolean rule80Priority(Payslip payslip) {
        return payslip.getPriority() >= 26;
    }

    /** PAYSLI_81: attempts > 40. */
    boolean rule81Attempts(Payslip payslip) {
        return payslip.getAttempts() > 40;
    }

    /** PAYSLI_82: feeAmount < 2500. */
    boolean rule82FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_83: amount >= 2500. */
    boolean rule83Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_84: limitAmount > 5000. */
    boolean rule84LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_85: ratePercent < 5.21. */
    boolean rule85RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("5.21")) < 0;
    }

    /** PAYSLI_86: score > 24. */
    boolean rule86Score(Payslip payslip) {
        return payslip.getScore() > 24;
    }

    /** PAYSLI_87: term < 32. */
    boolean rule87Term(Payslip payslip) {
        return payslip.getTerm() < 32;
    }

    /** PAYSLI_88: priority >= 7. */
    boolean rule88Priority(Payslip payslip) {
        return payslip.getPriority() >= 7;
    }

    /** PAYSLI_89: attempts >= 7. */
    boolean rule89Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 7;
    }

    /** PAYSLI_90: feeAmount > 5000. */
    boolean rule90FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_91: amount < 1000. */
    boolean rule91Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_92: limitAmount > 2500. */
    boolean rule92LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_93: ratePercent >= 12.32. */
    boolean rule93RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("12.32")) >= 0;
    }

    /** PAYSLI_94: score < 37. */
    boolean rule94Score(Payslip payslip) {
        return payslip.getScore() < 37;
    }

    /** PAYSLI_95: term > 18. */
    boolean rule95Term(Payslip payslip) {
        return payslip.getTerm() > 18;
    }

    /** PAYSLI_96: priority >= 28. */
    boolean rule96Priority(Payslip payslip) {
        return payslip.getPriority() >= 28;
    }

    /** PAYSLI_97: attempts > 30. */
    boolean rule97Attempts(Payslip payslip) {
        return payslip.getAttempts() > 30;
    }
}

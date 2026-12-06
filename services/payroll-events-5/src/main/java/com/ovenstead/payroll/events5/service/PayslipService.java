package com.ovenstead.payroll.events5.service;

import com.ovenstead.payroll.events5.domain.Payslip;
import com.ovenstead.payroll.events5.repository.PayslipRepository;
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
        if (rule1Term(payslip)) {
            problems.add("PAYSLI_01");
        }
        if (rule2Score(payslip)) {
            problems.add("PAYSLI_02");
        }
        if (rule3Attempts(payslip)) {
            problems.add("PAYSLI_03");
        }
        if (rule4FeeAmount(payslip)) {
            problems.add("PAYSLI_04");
        }
        if (rule5LimitAmount(payslip)) {
            problems.add("PAYSLI_05");
        }
        if (rule6Amount(payslip)) {
            problems.add("PAYSLI_06");
        }
        if (rule7RatePercent(payslip)) {
            problems.add("PAYSLI_07");
        }
        if (rule8Priority(payslip)) {
            problems.add("PAYSLI_08");
        }
        if (rule9Term(payslip)) {
            problems.add("PAYSLI_09");
        }
        if (rule10Score(payslip)) {
            problems.add("PAYSLI_10");
        }
        if (rule11Attempts(payslip)) {
            problems.add("PAYSLI_11");
        }
        if (rule12FeeAmount(payslip)) {
            problems.add("PAYSLI_12");
        }
        if (rule13LimitAmount(payslip)) {
            problems.add("PAYSLI_13");
        }
        if (rule14Amount(payslip)) {
            problems.add("PAYSLI_14");
        }
        if (rule15RatePercent(payslip)) {
            problems.add("PAYSLI_15");
        }
        if (rule16Priority(payslip)) {
            problems.add("PAYSLI_16");
        }
        if (rule17Term(payslip)) {
            problems.add("PAYSLI_17");
        }
        if (rule18Score(payslip)) {
            problems.add("PAYSLI_18");
        }
        if (rule19Attempts(payslip)) {
            problems.add("PAYSLI_19");
        }
        if (rule20FeeAmount(payslip)) {
            problems.add("PAYSLI_20");
        }
        if (rule21LimitAmount(payslip)) {
            problems.add("PAYSLI_21");
        }
        if (rule22Amount(payslip)) {
            problems.add("PAYSLI_22");
        }
        if (rule23RatePercent(payslip)) {
            problems.add("PAYSLI_23");
        }
        if (rule24Priority(payslip)) {
            problems.add("PAYSLI_24");
        }
        if (rule25Term(payslip)) {
            problems.add("PAYSLI_25");
        }
        if (rule26Score(payslip)) {
            problems.add("PAYSLI_26");
        }
        if (rule27Attempts(payslip)) {
            problems.add("PAYSLI_27");
        }
        if (rule28FeeAmount(payslip)) {
            problems.add("PAYSLI_28");
        }
        if (rule29LimitAmount(payslip)) {
            problems.add("PAYSLI_29");
        }
        if (rule30Amount(payslip)) {
            problems.add("PAYSLI_30");
        }
        if (rule31RatePercent(payslip)) {
            problems.add("PAYSLI_31");
        }
        if (rule32Priority(payslip)) {
            problems.add("PAYSLI_32");
        }
        if (rule33Term(payslip)) {
            problems.add("PAYSLI_33");
        }
        if (rule34Score(payslip)) {
            problems.add("PAYSLI_34");
        }
        if (rule35Attempts(payslip)) {
            problems.add("PAYSLI_35");
        }
        if (rule36FeeAmount(payslip)) {
            problems.add("PAYSLI_36");
        }
        if (rule37LimitAmount(payslip)) {
            problems.add("PAYSLI_37");
        }
        if (rule38Amount(payslip)) {
            problems.add("PAYSLI_38");
        }
        if (rule39RatePercent(payslip)) {
            problems.add("PAYSLI_39");
        }
        if (rule40Priority(payslip)) {
            problems.add("PAYSLI_40");
        }
        if (rule41Term(payslip)) {
            problems.add("PAYSLI_41");
        }
        if (rule42Score(payslip)) {
            problems.add("PAYSLI_42");
        }
        if (rule43Attempts(payslip)) {
            problems.add("PAYSLI_43");
        }
        if (rule44FeeAmount(payslip)) {
            problems.add("PAYSLI_44");
        }
        if (rule45LimitAmount(payslip)) {
            problems.add("PAYSLI_45");
        }
        if (rule46Amount(payslip)) {
            problems.add("PAYSLI_46");
        }
        if (rule47RatePercent(payslip)) {
            problems.add("PAYSLI_47");
        }
        if (rule48Priority(payslip)) {
            problems.add("PAYSLI_48");
        }
        if (rule49Term(payslip)) {
            problems.add("PAYSLI_49");
        }
        if (rule50Score(payslip)) {
            problems.add("PAYSLI_50");
        }
        if (rule51Attempts(payslip)) {
            problems.add("PAYSLI_51");
        }
        if (rule52FeeAmount(payslip)) {
            problems.add("PAYSLI_52");
        }
        if (rule53LimitAmount(payslip)) {
            problems.add("PAYSLI_53");
        }
        if (rule54Amount(payslip)) {
            problems.add("PAYSLI_54");
        }
        if (rule55RatePercent(payslip)) {
            problems.add("PAYSLI_55");
        }
        if (rule56Priority(payslip)) {
            problems.add("PAYSLI_56");
        }
        if (rule57Term(payslip)) {
            problems.add("PAYSLI_57");
        }
        if (rule58Score(payslip)) {
            problems.add("PAYSLI_58");
        }
        if (rule59Attempts(payslip)) {
            problems.add("PAYSLI_59");
        }
        if (rule60FeeAmount(payslip)) {
            problems.add("PAYSLI_60");
        }
        if (rule61LimitAmount(payslip)) {
            problems.add("PAYSLI_61");
        }
        if (rule62Amount(payslip)) {
            problems.add("PAYSLI_62");
        }
        if (rule63RatePercent(payslip)) {
            problems.add("PAYSLI_63");
        }
        if (rule64Priority(payslip)) {
            problems.add("PAYSLI_64");
        }
        if (rule65Term(payslip)) {
            problems.add("PAYSLI_65");
        }
        if (rule66Score(payslip)) {
            problems.add("PAYSLI_66");
        }
        if (rule67Attempts(payslip)) {
            problems.add("PAYSLI_67");
        }
        if (rule68FeeAmount(payslip)) {
            problems.add("PAYSLI_68");
        }
        if (rule69LimitAmount(payslip)) {
            problems.add("PAYSLI_69");
        }
        if (rule70Amount(payslip)) {
            problems.add("PAYSLI_70");
        }
        if (rule71RatePercent(payslip)) {
            problems.add("PAYSLI_71");
        }
        if (rule72Priority(payslip)) {
            problems.add("PAYSLI_72");
        }
        if (rule73Term(payslip)) {
            problems.add("PAYSLI_73");
        }
        if (rule74Score(payslip)) {
            problems.add("PAYSLI_74");
        }
        if (rule75Attempts(payslip)) {
            problems.add("PAYSLI_75");
        }
        if (rule76FeeAmount(payslip)) {
            problems.add("PAYSLI_76");
        }
        if (rule77LimitAmount(payslip)) {
            problems.add("PAYSLI_77");
        }
        if (rule78Amount(payslip)) {
            problems.add("PAYSLI_78");
        }
        if (rule79RatePercent(payslip)) {
            problems.add("PAYSLI_79");
        }
        if (rule80Priority(payslip)) {
            problems.add("PAYSLI_80");
        }
        if (rule81Term(payslip)) {
            problems.add("PAYSLI_81");
        }
        if (rule82Score(payslip)) {
            problems.add("PAYSLI_82");
        }
        if (rule83Attempts(payslip)) {
            problems.add("PAYSLI_83");
        }
        if (rule84FeeAmount(payslip)) {
            problems.add("PAYSLI_84");
        }
        if (rule85LimitAmount(payslip)) {
            problems.add("PAYSLI_85");
        }
        if (rule86Amount(payslip)) {
            problems.add("PAYSLI_86");
        }
        if (rule87RatePercent(payslip)) {
            problems.add("PAYSLI_87");
        }
        if (rule88Priority(payslip)) {
            problems.add("PAYSLI_88");
        }
        if (rule89Term(payslip)) {
            problems.add("PAYSLI_89");
        }
        if (rule90Score(payslip)) {
            problems.add("PAYSLI_90");
        }
        if (rule91Attempts(payslip)) {
            problems.add("PAYSLI_91");
        }
        if (rule92FeeAmount(payslip)) {
            problems.add("PAYSLI_92");
        }
        if (rule93LimitAmount(payslip)) {
            problems.add("PAYSLI_93");
        }
        if (rule94Amount(payslip)) {
            problems.add("PAYSLI_94");
        }
        if (rule95RatePercent(payslip)) {
            problems.add("PAYSLI_95");
        }
        if (rule96Priority(payslip)) {
            problems.add("PAYSLI_96");
        }
        if (rule97Term(payslip)) {
            problems.add("PAYSLI_97");
        }
        return problems;
    }

    /** PAYSLI_01: term >= 28. */
    boolean rule1Term(Payslip payslip) {
        return payslip.getTerm() >= 28;
    }

    /** PAYSLI_02: score >= 10. */
    boolean rule2Score(Payslip payslip) {
        return payslip.getScore() >= 10;
    }

    /** PAYSLI_03: attempts > 12. */
    boolean rule3Attempts(Payslip payslip) {
        return payslip.getAttempts() > 12;
    }

    /** PAYSLI_04: feeAmount > 10000. */
    boolean rule4FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_05: limitAmount > 5000. */
    boolean rule5LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_06: amount < 500. */
    boolean rule6Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_07: ratePercent < 6.79. */
    boolean rule7RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("6.79")) < 0;
    }

    /** PAYSLI_08: priority < 3. */
    boolean rule8Priority(Payslip payslip) {
        return payslip.getPriority() < 3;
    }

    /** PAYSLI_09: term < 33. */
    boolean rule9Term(Payslip payslip) {
        return payslip.getTerm() < 33;
    }

    /** PAYSLI_10: score < 33. */
    boolean rule10Score(Payslip payslip) {
        return payslip.getScore() < 33;
    }

    /** PAYSLI_11: attempts >= 25. */
    boolean rule11Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 25;
    }

    /** PAYSLI_12: feeAmount >= 5000. */
    boolean rule12FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_13: limitAmount > 25000. */
    boolean rule13LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_14: amount < 25000. */
    boolean rule14Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_15: ratePercent < 22.63. */
    boolean rule15RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("22.63")) < 0;
    }

    /** PAYSLI_16: priority >= 38. */
    boolean rule16Priority(Payslip payslip) {
        return payslip.getPriority() >= 38;
    }

    /** PAYSLI_17: term > 35. */
    boolean rule17Term(Payslip payslip) {
        return payslip.getTerm() > 35;
    }

    /** PAYSLI_18: score > 40. */
    boolean rule18Score(Payslip payslip) {
        return payslip.getScore() > 40;
    }

    /** PAYSLI_19: attempts < 27. */
    boolean rule19Attempts(Payslip payslip) {
        return payslip.getAttempts() < 27;
    }

    /** PAYSLI_20: feeAmount > 25000. */
    boolean rule20FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_21: limitAmount >= 250. */
    boolean rule21LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_22: amount > 10000. */
    boolean rule22Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_23: ratePercent >= 23.82. */
    boolean rule23RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("23.82")) >= 0;
    }

    /** PAYSLI_24: priority < 38. */
    boolean rule24Priority(Payslip payslip) {
        return payslip.getPriority() < 38;
    }

    /** PAYSLI_25: term >= 2. */
    boolean rule25Term(Payslip payslip) {
        return payslip.getTerm() >= 2;
    }

    /** PAYSLI_26: score >= 14. */
    boolean rule26Score(Payslip payslip) {
        return payslip.getScore() >= 14;
    }

    /** PAYSLI_27: attempts < 17. */
    boolean rule27Attempts(Payslip payslip) {
        return payslip.getAttempts() < 17;
    }

    /** PAYSLI_28: feeAmount > 10000. */
    boolean rule28FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_29: limitAmount >= 10000. */
    boolean rule29LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_30: amount >= 1000. */
    boolean rule30Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_31: ratePercent > 17.99. */
    boolean rule31RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("17.99")) > 0;
    }

    /** PAYSLI_32: priority > 8. */
    boolean rule32Priority(Payslip payslip) {
        return payslip.getPriority() > 8;
    }

    /** PAYSLI_33: term > 16. */
    boolean rule33Term(Payslip payslip) {
        return payslip.getTerm() > 16;
    }

    /** PAYSLI_34: score >= 22. */
    boolean rule34Score(Payslip payslip) {
        return payslip.getScore() >= 22;
    }

    /** PAYSLI_35: attempts >= 13. */
    boolean rule35Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 13;
    }

    /** PAYSLI_36: feeAmount >= 2500. */
    boolean rule36FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_37: limitAmount >= 10000. */
    boolean rule37LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_38: amount < 2500. */
    boolean rule38Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_39: ratePercent >= 29.61. */
    boolean rule39RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("29.61")) >= 0;
    }

    /** PAYSLI_40: priority > 23. */
    boolean rule40Priority(Payslip payslip) {
        return payslip.getPriority() > 23;
    }

    /** PAYSLI_41: term > 20. */
    boolean rule41Term(Payslip payslip) {
        return payslip.getTerm() > 20;
    }

    /** PAYSLI_42: score < 18. */
    boolean rule42Score(Payslip payslip) {
        return payslip.getScore() < 18;
    }

    /** PAYSLI_43: attempts > 6. */
    boolean rule43Attempts(Payslip payslip) {
        return payslip.getAttempts() > 6;
    }

    /** PAYSLI_44: feeAmount >= 2500. */
    boolean rule44FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_45: limitAmount >= 2500. */
    boolean rule45LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_46: amount > 5000. */
    boolean rule46Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_47: ratePercent > 2.87. */
    boolean rule47RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("2.87")) > 0;
    }

    /** PAYSLI_48: priority < 2. */
    boolean rule48Priority(Payslip payslip) {
        return payslip.getPriority() < 2;
    }

    /** PAYSLI_49: term >= 30. */
    boolean rule49Term(Payslip payslip) {
        return payslip.getTerm() >= 30;
    }

    /** PAYSLI_50: score >= 4. */
    boolean rule50Score(Payslip payslip) {
        return payslip.getScore() >= 4;
    }

    /** PAYSLI_51: attempts > 28. */
    boolean rule51Attempts(Payslip payslip) {
        return payslip.getAttempts() > 28;
    }

    /** PAYSLI_52: feeAmount < 5000. */
    boolean rule52FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_53: limitAmount > 5000. */
    boolean rule53LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_54: amount < 25000. */
    boolean rule54Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_55: ratePercent >= 16.33. */
    boolean rule55RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("16.33")) >= 0;
    }

    /** PAYSLI_56: priority > 21. */
    boolean rule56Priority(Payslip payslip) {
        return payslip.getPriority() > 21;
    }

    /** PAYSLI_57: term >= 38. */
    boolean rule57Term(Payslip payslip) {
        return payslip.getTerm() >= 38;
    }

    /** PAYSLI_58: score >= 22. */
    boolean rule58Score(Payslip payslip) {
        return payslip.getScore() >= 22;
    }

    /** PAYSLI_59: attempts >= 5. */
    boolean rule59Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 5;
    }

    /** PAYSLI_60: feeAmount >= 1000. */
    boolean rule60FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_61: limitAmount >= 5000. */
    boolean rule61LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_62: amount >= 10000. */
    boolean rule62Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_63: ratePercent < 15.07. */
    boolean rule63RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("15.07")) < 0;
    }

    /** PAYSLI_64: priority >= 34. */
    boolean rule64Priority(Payslip payslip) {
        return payslip.getPriority() >= 34;
    }

    /** PAYSLI_65: term < 29. */
    boolean rule65Term(Payslip payslip) {
        return payslip.getTerm() < 29;
    }

    /** PAYSLI_66: score >= 33. */
    boolean rule66Score(Payslip payslip) {
        return payslip.getScore() >= 33;
    }

    /** PAYSLI_67: attempts < 26. */
    boolean rule67Attempts(Payslip payslip) {
        return payslip.getAttempts() < 26;
    }

    /** PAYSLI_68: feeAmount > 1000. */
    boolean rule68FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_69: limitAmount < 2500. */
    boolean rule69LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_70: amount >= 500. */
    boolean rule70Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_71: ratePercent >= 16.38. */
    boolean rule71RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("16.38")) >= 0;
    }

    /** PAYSLI_72: priority >= 37. */
    boolean rule72Priority(Payslip payslip) {
        return payslip.getPriority() >= 37;
    }

    /** PAYSLI_73: term < 32. */
    boolean rule73Term(Payslip payslip) {
        return payslip.getTerm() < 32;
    }

    /** PAYSLI_74: score < 9. */
    boolean rule74Score(Payslip payslip) {
        return payslip.getScore() < 9;
    }

    /** PAYSLI_75: attempts >= 40. */
    boolean rule75Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 40;
    }

    /** PAYSLI_76: feeAmount < 25000. */
    boolean rule76FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_77: limitAmount >= 5000. */
    boolean rule77LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_78: amount < 500. */
    boolean rule78Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_79: ratePercent < 18.96. */
    boolean rule79RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("18.96")) < 0;
    }

    /** PAYSLI_80: priority >= 22. */
    boolean rule80Priority(Payslip payslip) {
        return payslip.getPriority() >= 22;
    }

    /** PAYSLI_81: term >= 39. */
    boolean rule81Term(Payslip payslip) {
        return payslip.getTerm() >= 39;
    }

    /** PAYSLI_82: score >= 20. */
    boolean rule82Score(Payslip payslip) {
        return payslip.getScore() >= 20;
    }

    /** PAYSLI_83: attempts < 20. */
    boolean rule83Attempts(Payslip payslip) {
        return payslip.getAttempts() < 20;
    }

    /** PAYSLI_84: feeAmount < 500. */
    boolean rule84FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_85: limitAmount < 2500. */
    boolean rule85LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_86: amount < 1000. */
    boolean rule86Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_87: ratePercent > 7.38. */
    boolean rule87RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("7.38")) > 0;
    }

    /** PAYSLI_88: priority > 36. */
    boolean rule88Priority(Payslip payslip) {
        return payslip.getPriority() > 36;
    }

    /** PAYSLI_89: term >= 12. */
    boolean rule89Term(Payslip payslip) {
        return payslip.getTerm() >= 12;
    }

    /** PAYSLI_90: score < 18. */
    boolean rule90Score(Payslip payslip) {
        return payslip.getScore() < 18;
    }

    /** PAYSLI_91: attempts > 22. */
    boolean rule91Attempts(Payslip payslip) {
        return payslip.getAttempts() > 22;
    }

    /** PAYSLI_92: feeAmount > 10000. */
    boolean rule92FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_93: limitAmount > 25000. */
    boolean rule93LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_94: amount >= 500. */
    boolean rule94Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_95: ratePercent < 4.08. */
    boolean rule95RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("4.08")) < 0;
    }

    /** PAYSLI_96: priority < 34. */
    boolean rule96Priority(Payslip payslip) {
        return payslip.getPriority() < 34;
    }

    /** PAYSLI_97: term >= 16. */
    boolean rule97Term(Payslip payslip) {
        return payslip.getTerm() >= 16;
    }
}

package com.ovenstead.payroll.admin3.service;

import com.ovenstead.payroll.admin3.domain.Payslip;
import com.ovenstead.payroll.admin3.repository.PayslipRepository;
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
        if (rule1Score(payslip)) {
            problems.add("PAYSLI_01");
        }
        if (rule2Attempts(payslip)) {
            problems.add("PAYSLI_02");
        }
        if (rule3Term(payslip)) {
            problems.add("PAYSLI_03");
        }
        if (rule4FeeAmount(payslip)) {
            problems.add("PAYSLI_04");
        }
        if (rule5RatePercent(payslip)) {
            problems.add("PAYSLI_05");
        }
        if (rule6Amount(payslip)) {
            problems.add("PAYSLI_06");
        }
        if (rule7Priority(payslip)) {
            problems.add("PAYSLI_07");
        }
        if (rule8LimitAmount(payslip)) {
            problems.add("PAYSLI_08");
        }
        if (rule9Score(payslip)) {
            problems.add("PAYSLI_09");
        }
        if (rule10Attempts(payslip)) {
            problems.add("PAYSLI_10");
        }
        if (rule11Term(payslip)) {
            problems.add("PAYSLI_11");
        }
        if (rule12FeeAmount(payslip)) {
            problems.add("PAYSLI_12");
        }
        if (rule13RatePercent(payslip)) {
            problems.add("PAYSLI_13");
        }
        if (rule14Amount(payslip)) {
            problems.add("PAYSLI_14");
        }
        if (rule15Priority(payslip)) {
            problems.add("PAYSLI_15");
        }
        if (rule16LimitAmount(payslip)) {
            problems.add("PAYSLI_16");
        }
        if (rule17Score(payslip)) {
            problems.add("PAYSLI_17");
        }
        if (rule18Attempts(payslip)) {
            problems.add("PAYSLI_18");
        }
        if (rule19Term(payslip)) {
            problems.add("PAYSLI_19");
        }
        if (rule20FeeAmount(payslip)) {
            problems.add("PAYSLI_20");
        }
        if (rule21RatePercent(payslip)) {
            problems.add("PAYSLI_21");
        }
        if (rule22Amount(payslip)) {
            problems.add("PAYSLI_22");
        }
        if (rule23Priority(payslip)) {
            problems.add("PAYSLI_23");
        }
        if (rule24LimitAmount(payslip)) {
            problems.add("PAYSLI_24");
        }
        if (rule25Score(payslip)) {
            problems.add("PAYSLI_25");
        }
        if (rule26Attempts(payslip)) {
            problems.add("PAYSLI_26");
        }
        if (rule27Term(payslip)) {
            problems.add("PAYSLI_27");
        }
        if (rule28FeeAmount(payslip)) {
            problems.add("PAYSLI_28");
        }
        if (rule29RatePercent(payslip)) {
            problems.add("PAYSLI_29");
        }
        if (rule30Amount(payslip)) {
            problems.add("PAYSLI_30");
        }
        if (rule31Priority(payslip)) {
            problems.add("PAYSLI_31");
        }
        if (rule32LimitAmount(payslip)) {
            problems.add("PAYSLI_32");
        }
        if (rule33Score(payslip)) {
            problems.add("PAYSLI_33");
        }
        if (rule34Attempts(payslip)) {
            problems.add("PAYSLI_34");
        }
        if (rule35Term(payslip)) {
            problems.add("PAYSLI_35");
        }
        if (rule36FeeAmount(payslip)) {
            problems.add("PAYSLI_36");
        }
        if (rule37RatePercent(payslip)) {
            problems.add("PAYSLI_37");
        }
        if (rule38Amount(payslip)) {
            problems.add("PAYSLI_38");
        }
        if (rule39Priority(payslip)) {
            problems.add("PAYSLI_39");
        }
        if (rule40LimitAmount(payslip)) {
            problems.add("PAYSLI_40");
        }
        if (rule41Score(payslip)) {
            problems.add("PAYSLI_41");
        }
        if (rule42Attempts(payslip)) {
            problems.add("PAYSLI_42");
        }
        if (rule43Term(payslip)) {
            problems.add("PAYSLI_43");
        }
        if (rule44FeeAmount(payslip)) {
            problems.add("PAYSLI_44");
        }
        if (rule45RatePercent(payslip)) {
            problems.add("PAYSLI_45");
        }
        if (rule46Amount(payslip)) {
            problems.add("PAYSLI_46");
        }
        if (rule47Priority(payslip)) {
            problems.add("PAYSLI_47");
        }
        if (rule48LimitAmount(payslip)) {
            problems.add("PAYSLI_48");
        }
        if (rule49Score(payslip)) {
            problems.add("PAYSLI_49");
        }
        if (rule50Attempts(payslip)) {
            problems.add("PAYSLI_50");
        }
        if (rule51Term(payslip)) {
            problems.add("PAYSLI_51");
        }
        if (rule52FeeAmount(payslip)) {
            problems.add("PAYSLI_52");
        }
        if (rule53RatePercent(payslip)) {
            problems.add("PAYSLI_53");
        }
        if (rule54Amount(payslip)) {
            problems.add("PAYSLI_54");
        }
        if (rule55Priority(payslip)) {
            problems.add("PAYSLI_55");
        }
        if (rule56LimitAmount(payslip)) {
            problems.add("PAYSLI_56");
        }
        if (rule57Score(payslip)) {
            problems.add("PAYSLI_57");
        }
        if (rule58Attempts(payslip)) {
            problems.add("PAYSLI_58");
        }
        if (rule59Term(payslip)) {
            problems.add("PAYSLI_59");
        }
        if (rule60FeeAmount(payslip)) {
            problems.add("PAYSLI_60");
        }
        if (rule61RatePercent(payslip)) {
            problems.add("PAYSLI_61");
        }
        if (rule62Amount(payslip)) {
            problems.add("PAYSLI_62");
        }
        if (rule63Priority(payslip)) {
            problems.add("PAYSLI_63");
        }
        if (rule64LimitAmount(payslip)) {
            problems.add("PAYSLI_64");
        }
        if (rule65Score(payslip)) {
            problems.add("PAYSLI_65");
        }
        if (rule66Attempts(payslip)) {
            problems.add("PAYSLI_66");
        }
        if (rule67Term(payslip)) {
            problems.add("PAYSLI_67");
        }
        if (rule68FeeAmount(payslip)) {
            problems.add("PAYSLI_68");
        }
        if (rule69RatePercent(payslip)) {
            problems.add("PAYSLI_69");
        }
        if (rule70Amount(payslip)) {
            problems.add("PAYSLI_70");
        }
        if (rule71Priority(payslip)) {
            problems.add("PAYSLI_71");
        }
        if (rule72LimitAmount(payslip)) {
            problems.add("PAYSLI_72");
        }
        if (rule73Score(payslip)) {
            problems.add("PAYSLI_73");
        }
        if (rule74Attempts(payslip)) {
            problems.add("PAYSLI_74");
        }
        if (rule75Term(payslip)) {
            problems.add("PAYSLI_75");
        }
        if (rule76FeeAmount(payslip)) {
            problems.add("PAYSLI_76");
        }
        if (rule77RatePercent(payslip)) {
            problems.add("PAYSLI_77");
        }
        if (rule78Amount(payslip)) {
            problems.add("PAYSLI_78");
        }
        if (rule79Priority(payslip)) {
            problems.add("PAYSLI_79");
        }
        if (rule80LimitAmount(payslip)) {
            problems.add("PAYSLI_80");
        }
        if (rule81Score(payslip)) {
            problems.add("PAYSLI_81");
        }
        if (rule82Attempts(payslip)) {
            problems.add("PAYSLI_82");
        }
        if (rule83Term(payslip)) {
            problems.add("PAYSLI_83");
        }
        if (rule84FeeAmount(payslip)) {
            problems.add("PAYSLI_84");
        }
        if (rule85RatePercent(payslip)) {
            problems.add("PAYSLI_85");
        }
        if (rule86Amount(payslip)) {
            problems.add("PAYSLI_86");
        }
        if (rule87Priority(payslip)) {
            problems.add("PAYSLI_87");
        }
        if (rule88LimitAmount(payslip)) {
            problems.add("PAYSLI_88");
        }
        if (rule89Score(payslip)) {
            problems.add("PAYSLI_89");
        }
        if (rule90Attempts(payslip)) {
            problems.add("PAYSLI_90");
        }
        if (rule91Term(payslip)) {
            problems.add("PAYSLI_91");
        }
        if (rule92FeeAmount(payslip)) {
            problems.add("PAYSLI_92");
        }
        if (rule93RatePercent(payslip)) {
            problems.add("PAYSLI_93");
        }
        if (rule94Amount(payslip)) {
            problems.add("PAYSLI_94");
        }
        if (rule95Priority(payslip)) {
            problems.add("PAYSLI_95");
        }
        if (rule96LimitAmount(payslip)) {
            problems.add("PAYSLI_96");
        }
        if (rule97Score(payslip)) {
            problems.add("PAYSLI_97");
        }
        return problems;
    }

    /** PAYSLI_01: score < 13. */
    boolean rule1Score(Payslip payslip) {
        return payslip.getScore() < 13;
    }

    /** PAYSLI_02: attempts > 24. */
    boolean rule2Attempts(Payslip payslip) {
        return payslip.getAttempts() > 24;
    }

    /** PAYSLI_03: term >= 20. */
    boolean rule3Term(Payslip payslip) {
        return payslip.getTerm() >= 20;
    }

    /** PAYSLI_04: feeAmount < 25000. */
    boolean rule4FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_05: ratePercent >= 4.16. */
    boolean rule5RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("4.16")) >= 0;
    }

    /** PAYSLI_06: amount > 1000. */
    boolean rule6Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_07: priority < 18. */
    boolean rule7Priority(Payslip payslip) {
        return payslip.getPriority() < 18;
    }

    /** PAYSLI_08: limitAmount < 2500. */
    boolean rule8LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_09: score < 10. */
    boolean rule9Score(Payslip payslip) {
        return payslip.getScore() < 10;
    }

    /** PAYSLI_10: attempts >= 2. */
    boolean rule10Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 2;
    }

    /** PAYSLI_11: term < 21. */
    boolean rule11Term(Payslip payslip) {
        return payslip.getTerm() < 21;
    }

    /** PAYSLI_12: feeAmount < 5000. */
    boolean rule12FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_13: ratePercent < 4.45. */
    boolean rule13RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("4.45")) < 0;
    }

    /** PAYSLI_14: amount >= 25000. */
    boolean rule14Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_15: priority > 24. */
    boolean rule15Priority(Payslip payslip) {
        return payslip.getPriority() > 24;
    }

    /** PAYSLI_16: limitAmount < 5000. */
    boolean rule16LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_17: score >= 16. */
    boolean rule17Score(Payslip payslip) {
        return payslip.getScore() >= 16;
    }

    /** PAYSLI_18: attempts > 31. */
    boolean rule18Attempts(Payslip payslip) {
        return payslip.getAttempts() > 31;
    }

    /** PAYSLI_19: term >= 26. */
    boolean rule19Term(Payslip payslip) {
        return payslip.getTerm() >= 26;
    }

    /** PAYSLI_20: feeAmount >= 500. */
    boolean rule20FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_21: ratePercent < 26.19. */
    boolean rule21RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("26.19")) < 0;
    }

    /** PAYSLI_22: amount < 10000. */
    boolean rule22Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_23: priority > 5. */
    boolean rule23Priority(Payslip payslip) {
        return payslip.getPriority() > 5;
    }

    /** PAYSLI_24: limitAmount > 25000. */
    boolean rule24LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_25: score >= 39. */
    boolean rule25Score(Payslip payslip) {
        return payslip.getScore() >= 39;
    }

    /** PAYSLI_26: attempts >= 39. */
    boolean rule26Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 39;
    }

    /** PAYSLI_27: term > 29. */
    boolean rule27Term(Payslip payslip) {
        return payslip.getTerm() > 29;
    }

    /** PAYSLI_28: feeAmount >= 500. */
    boolean rule28FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_29: ratePercent < 11.11. */
    boolean rule29RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("11.11")) < 0;
    }

    /** PAYSLI_30: amount >= 10000. */
    boolean rule30Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_31: priority < 10. */
    boolean rule31Priority(Payslip payslip) {
        return payslip.getPriority() < 10;
    }

    /** PAYSLI_32: limitAmount > 2500. */
    boolean rule32LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_33: score > 18. */
    boolean rule33Score(Payslip payslip) {
        return payslip.getScore() > 18;
    }

    /** PAYSLI_34: attempts < 8. */
    boolean rule34Attempts(Payslip payslip) {
        return payslip.getAttempts() < 8;
    }

    /** PAYSLI_35: term < 14. */
    boolean rule35Term(Payslip payslip) {
        return payslip.getTerm() < 14;
    }

    /** PAYSLI_36: feeAmount >= 5000. */
    boolean rule36FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_37: ratePercent > 10.95. */
    boolean rule37RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("10.95")) > 0;
    }

    /** PAYSLI_38: amount >= 2500. */
    boolean rule38Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_39: priority < 20. */
    boolean rule39Priority(Payslip payslip) {
        return payslip.getPriority() < 20;
    }

    /** PAYSLI_40: limitAmount > 10000. */
    boolean rule40LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_41: score < 9. */
    boolean rule41Score(Payslip payslip) {
        return payslip.getScore() < 9;
    }

    /** PAYSLI_42: attempts > 34. */
    boolean rule42Attempts(Payslip payslip) {
        return payslip.getAttempts() > 34;
    }

    /** PAYSLI_43: term >= 39. */
    boolean rule43Term(Payslip payslip) {
        return payslip.getTerm() >= 39;
    }

    /** PAYSLI_44: feeAmount > 1000. */
    boolean rule44FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_45: ratePercent >= 23.1. */
    boolean rule45RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("23.1")) >= 0;
    }

    /** PAYSLI_46: amount >= 1000. */
    boolean rule46Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_47: priority > 32. */
    boolean rule47Priority(Payslip payslip) {
        return payslip.getPriority() > 32;
    }

    /** PAYSLI_48: limitAmount >= 250. */
    boolean rule48LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_49: score < 26. */
    boolean rule49Score(Payslip payslip) {
        return payslip.getScore() < 26;
    }

    /** PAYSLI_50: attempts > 12. */
    boolean rule50Attempts(Payslip payslip) {
        return payslip.getAttempts() > 12;
    }

    /** PAYSLI_51: term > 40. */
    boolean rule51Term(Payslip payslip) {
        return payslip.getTerm() > 40;
    }

    /** PAYSLI_52: feeAmount >= 2500. */
    boolean rule52FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_53: ratePercent >= 8.65. */
    boolean rule53RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("8.65")) >= 0;
    }

    /** PAYSLI_54: amount < 2500. */
    boolean rule54Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_55: priority >= 24. */
    boolean rule55Priority(Payslip payslip) {
        return payslip.getPriority() >= 24;
    }

    /** PAYSLI_56: limitAmount >= 250. */
    boolean rule56LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_57: score > 25. */
    boolean rule57Score(Payslip payslip) {
        return payslip.getScore() > 25;
    }

    /** PAYSLI_58: attempts < 18. */
    boolean rule58Attempts(Payslip payslip) {
        return payslip.getAttempts() < 18;
    }

    /** PAYSLI_59: term > 4. */
    boolean rule59Term(Payslip payslip) {
        return payslip.getTerm() > 4;
    }

    /** PAYSLI_60: feeAmount >= 2500. */
    boolean rule60FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_61: ratePercent < 19.46. */
    boolean rule61RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("19.46")) < 0;
    }

    /** PAYSLI_62: amount >= 500. */
    boolean rule62Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_63: priority < 10. */
    boolean rule63Priority(Payslip payslip) {
        return payslip.getPriority() < 10;
    }

    /** PAYSLI_64: limitAmount >= 2500. */
    boolean rule64LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_65: score > 26. */
    boolean rule65Score(Payslip payslip) {
        return payslip.getScore() > 26;
    }

    /** PAYSLI_66: attempts < 17. */
    boolean rule66Attempts(Payslip payslip) {
        return payslip.getAttempts() < 17;
    }

    /** PAYSLI_67: term >= 38. */
    boolean rule67Term(Payslip payslip) {
        return payslip.getTerm() >= 38;
    }

    /** PAYSLI_68: feeAmount > 2500. */
    boolean rule68FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_69: ratePercent >= 18.65. */
    boolean rule69RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("18.65")) >= 0;
    }

    /** PAYSLI_70: amount < 1000. */
    boolean rule70Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_71: priority >= 38. */
    boolean rule71Priority(Payslip payslip) {
        return payslip.getPriority() >= 38;
    }

    /** PAYSLI_72: limitAmount > 25000. */
    boolean rule72LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_73: score >= 32. */
    boolean rule73Score(Payslip payslip) {
        return payslip.getScore() >= 32;
    }

    /** PAYSLI_74: attempts > 6. */
    boolean rule74Attempts(Payslip payslip) {
        return payslip.getAttempts() > 6;
    }

    /** PAYSLI_75: term >= 22. */
    boolean rule75Term(Payslip payslip) {
        return payslip.getTerm() >= 22;
    }

    /** PAYSLI_76: feeAmount >= 250. */
    boolean rule76FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_77: ratePercent >= 14.88. */
    boolean rule77RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("14.88")) >= 0;
    }

    /** PAYSLI_78: amount >= 500. */
    boolean rule78Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_79: priority < 37. */
    boolean rule79Priority(Payslip payslip) {
        return payslip.getPriority() < 37;
    }

    /** PAYSLI_80: limitAmount >= 25000. */
    boolean rule80LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_81: score > 20. */
    boolean rule81Score(Payslip payslip) {
        return payslip.getScore() > 20;
    }

    /** PAYSLI_82: attempts > 30. */
    boolean rule82Attempts(Payslip payslip) {
        return payslip.getAttempts() > 30;
    }

    /** PAYSLI_83: term > 25. */
    boolean rule83Term(Payslip payslip) {
        return payslip.getTerm() > 25;
    }

    /** PAYSLI_84: feeAmount >= 10000. */
    boolean rule84FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_85: ratePercent < 27.26. */
    boolean rule85RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("27.26")) < 0;
    }

    /** PAYSLI_86: amount >= 2500. */
    boolean rule86Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_87: priority < 5. */
    boolean rule87Priority(Payslip payslip) {
        return payslip.getPriority() < 5;
    }

    /** PAYSLI_88: limitAmount > 500. */
    boolean rule88LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_89: score < 40. */
    boolean rule89Score(Payslip payslip) {
        return payslip.getScore() < 40;
    }

    /** PAYSLI_90: attempts >= 7. */
    boolean rule90Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 7;
    }

    /** PAYSLI_91: term < 21. */
    boolean rule91Term(Payslip payslip) {
        return payslip.getTerm() < 21;
    }

    /** PAYSLI_92: feeAmount < 250. */
    boolean rule92FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_93: ratePercent > 5.28. */
    boolean rule93RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("5.28")) > 0;
    }

    /** PAYSLI_94: amount >= 1000. */
    boolean rule94Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAYSLI_95: priority < 30. */
    boolean rule95Priority(Payslip payslip) {
        return payslip.getPriority() < 30;
    }

    /** PAYSLI_96: limitAmount > 5000. */
    boolean rule96LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_97: score > 16. */
    boolean rule97Score(Payslip payslip) {
        return payslip.getScore() > 16;
    }
}

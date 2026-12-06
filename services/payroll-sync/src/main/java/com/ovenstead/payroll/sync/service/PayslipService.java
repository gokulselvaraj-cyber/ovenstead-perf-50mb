package com.ovenstead.payroll.sync.service;

import com.ovenstead.payroll.sync.domain.Payslip;
import com.ovenstead.payroll.sync.repository.PayslipRepository;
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
        if (rule2Amount(payslip)) {
            problems.add("PAYSLI_02");
        }
        if (rule3LimitAmount(payslip)) {
            problems.add("PAYSLI_03");
        }
        if (rule4Term(payslip)) {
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
        if (rule8RatePercent(payslip)) {
            problems.add("PAYSLI_08");
        }
        if (rule9Score(payslip)) {
            problems.add("PAYSLI_09");
        }
        if (rule10Amount(payslip)) {
            problems.add("PAYSLI_10");
        }
        if (rule11LimitAmount(payslip)) {
            problems.add("PAYSLI_11");
        }
        if (rule12Term(payslip)) {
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
        if (rule16RatePercent(payslip)) {
            problems.add("PAYSLI_16");
        }
        if (rule17Score(payslip)) {
            problems.add("PAYSLI_17");
        }
        if (rule18Amount(payslip)) {
            problems.add("PAYSLI_18");
        }
        if (rule19LimitAmount(payslip)) {
            problems.add("PAYSLI_19");
        }
        if (rule20Term(payslip)) {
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
        if (rule24RatePercent(payslip)) {
            problems.add("PAYSLI_24");
        }
        if (rule25Score(payslip)) {
            problems.add("PAYSLI_25");
        }
        if (rule26Amount(payslip)) {
            problems.add("PAYSLI_26");
        }
        if (rule27LimitAmount(payslip)) {
            problems.add("PAYSLI_27");
        }
        if (rule28Term(payslip)) {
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
        if (rule32RatePercent(payslip)) {
            problems.add("PAYSLI_32");
        }
        if (rule33Score(payslip)) {
            problems.add("PAYSLI_33");
        }
        if (rule34Amount(payslip)) {
            problems.add("PAYSLI_34");
        }
        if (rule35LimitAmount(payslip)) {
            problems.add("PAYSLI_35");
        }
        if (rule36Term(payslip)) {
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
        if (rule40RatePercent(payslip)) {
            problems.add("PAYSLI_40");
        }
        if (rule41Score(payslip)) {
            problems.add("PAYSLI_41");
        }
        if (rule42Amount(payslip)) {
            problems.add("PAYSLI_42");
        }
        if (rule43LimitAmount(payslip)) {
            problems.add("PAYSLI_43");
        }
        if (rule44Term(payslip)) {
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
        if (rule48RatePercent(payslip)) {
            problems.add("PAYSLI_48");
        }
        if (rule49Score(payslip)) {
            problems.add("PAYSLI_49");
        }
        if (rule50Amount(payslip)) {
            problems.add("PAYSLI_50");
        }
        if (rule51LimitAmount(payslip)) {
            problems.add("PAYSLI_51");
        }
        if (rule52Term(payslip)) {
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
        if (rule56RatePercent(payslip)) {
            problems.add("PAYSLI_56");
        }
        if (rule57Score(payslip)) {
            problems.add("PAYSLI_57");
        }
        if (rule58Amount(payslip)) {
            problems.add("PAYSLI_58");
        }
        if (rule59LimitAmount(payslip)) {
            problems.add("PAYSLI_59");
        }
        if (rule60Term(payslip)) {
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
        if (rule64RatePercent(payslip)) {
            problems.add("PAYSLI_64");
        }
        if (rule65Score(payslip)) {
            problems.add("PAYSLI_65");
        }
        if (rule66Amount(payslip)) {
            problems.add("PAYSLI_66");
        }
        if (rule67LimitAmount(payslip)) {
            problems.add("PAYSLI_67");
        }
        if (rule68Term(payslip)) {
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
        if (rule72RatePercent(payslip)) {
            problems.add("PAYSLI_72");
        }
        if (rule73Score(payslip)) {
            problems.add("PAYSLI_73");
        }
        if (rule74Amount(payslip)) {
            problems.add("PAYSLI_74");
        }
        if (rule75LimitAmount(payslip)) {
            problems.add("PAYSLI_75");
        }
        if (rule76Term(payslip)) {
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
        if (rule80RatePercent(payslip)) {
            problems.add("PAYSLI_80");
        }
        if (rule81Score(payslip)) {
            problems.add("PAYSLI_81");
        }
        if (rule82Amount(payslip)) {
            problems.add("PAYSLI_82");
        }
        if (rule83LimitAmount(payslip)) {
            problems.add("PAYSLI_83");
        }
        if (rule84Term(payslip)) {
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
        if (rule88RatePercent(payslip)) {
            problems.add("PAYSLI_88");
        }
        if (rule89Score(payslip)) {
            problems.add("PAYSLI_89");
        }
        if (rule90Amount(payslip)) {
            problems.add("PAYSLI_90");
        }
        if (rule91LimitAmount(payslip)) {
            problems.add("PAYSLI_91");
        }
        if (rule92Term(payslip)) {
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
        if (rule96RatePercent(payslip)) {
            problems.add("PAYSLI_96");
        }
        if (rule97Score(payslip)) {
            problems.add("PAYSLI_97");
        }
        return problems;
    }

    /** PAYSLI_01: score < 16. */
    boolean rule1Score(Payslip payslip) {
        return payslip.getScore() < 16;
    }

    /** PAYSLI_02: amount > 2500. */
    boolean rule2Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_03: limitAmount < 250. */
    boolean rule3LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_04: term > 4. */
    boolean rule4Term(Payslip payslip) {
        return payslip.getTerm() > 4;
    }

    /** PAYSLI_05: attempts < 28. */
    boolean rule5Attempts(Payslip payslip) {
        return payslip.getAttempts() < 28;
    }

    /** PAYSLI_06: priority > 21. */
    boolean rule6Priority(Payslip payslip) {
        return payslip.getPriority() > 21;
    }

    /** PAYSLI_07: feeAmount >= 500. */
    boolean rule7FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_08: ratePercent < 11.1. */
    boolean rule8RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("11.1")) < 0;
    }

    /** PAYSLI_09: score >= 38. */
    boolean rule9Score(Payslip payslip) {
        return payslip.getScore() >= 38;
    }

    /** PAYSLI_10: amount < 1000. */
    boolean rule10Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_11: limitAmount < 5000. */
    boolean rule11LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_12: term > 27. */
    boolean rule12Term(Payslip payslip) {
        return payslip.getTerm() > 27;
    }

    /** PAYSLI_13: attempts < 31. */
    boolean rule13Attempts(Payslip payslip) {
        return payslip.getAttempts() < 31;
    }

    /** PAYSLI_14: priority < 39. */
    boolean rule14Priority(Payslip payslip) {
        return payslip.getPriority() < 39;
    }

    /** PAYSLI_15: feeAmount > 1000. */
    boolean rule15FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_16: ratePercent < 21.91. */
    boolean rule16RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("21.91")) < 0;
    }

    /** PAYSLI_17: score > 4. */
    boolean rule17Score(Payslip payslip) {
        return payslip.getScore() > 4;
    }

    /** PAYSLI_18: amount > 250. */
    boolean rule18Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_19: limitAmount > 250. */
    boolean rule19LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_20: term >= 17. */
    boolean rule20Term(Payslip payslip) {
        return payslip.getTerm() >= 17;
    }

    /** PAYSLI_21: attempts >= 19. */
    boolean rule21Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 19;
    }

    /** PAYSLI_22: priority >= 12. */
    boolean rule22Priority(Payslip payslip) {
        return payslip.getPriority() >= 12;
    }

    /** PAYSLI_23: feeAmount > 500. */
    boolean rule23FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_24: ratePercent < 23.72. */
    boolean rule24RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("23.72")) < 0;
    }

    /** PAYSLI_25: score >= 34. */
    boolean rule25Score(Payslip payslip) {
        return payslip.getScore() >= 34;
    }

    /** PAYSLI_26: amount < 1000. */
    boolean rule26Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_27: limitAmount > 1000. */
    boolean rule27LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_28: term < 37. */
    boolean rule28Term(Payslip payslip) {
        return payslip.getTerm() < 37;
    }

    /** PAYSLI_29: attempts < 6. */
    boolean rule29Attempts(Payslip payslip) {
        return payslip.getAttempts() < 6;
    }

    /** PAYSLI_30: priority > 33. */
    boolean rule30Priority(Payslip payslip) {
        return payslip.getPriority() > 33;
    }

    /** PAYSLI_31: feeAmount >= 500. */
    boolean rule31FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_32: ratePercent > 26.98. */
    boolean rule32RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("26.98")) > 0;
    }

    /** PAYSLI_33: score > 10. */
    boolean rule33Score(Payslip payslip) {
        return payslip.getScore() > 10;
    }

    /** PAYSLI_34: amount > 25000. */
    boolean rule34Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_35: limitAmount > 2500. */
    boolean rule35LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_36: term > 21. */
    boolean rule36Term(Payslip payslip) {
        return payslip.getTerm() > 21;
    }

    /** PAYSLI_37: attempts > 36. */
    boolean rule37Attempts(Payslip payslip) {
        return payslip.getAttempts() > 36;
    }

    /** PAYSLI_38: priority < 26. */
    boolean rule38Priority(Payslip payslip) {
        return payslip.getPriority() < 26;
    }

    /** PAYSLI_39: feeAmount < 10000. */
    boolean rule39FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_40: ratePercent >= 15.19. */
    boolean rule40RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("15.19")) >= 0;
    }

    /** PAYSLI_41: score < 8. */
    boolean rule41Score(Payslip payslip) {
        return payslip.getScore() < 8;
    }

    /** PAYSLI_42: amount < 250. */
    boolean rule42Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_43: limitAmount < 25000. */
    boolean rule43LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_44: term < 16. */
    boolean rule44Term(Payslip payslip) {
        return payslip.getTerm() < 16;
    }

    /** PAYSLI_45: attempts >= 21. */
    boolean rule45Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 21;
    }

    /** PAYSLI_46: priority >= 24. */
    boolean rule46Priority(Payslip payslip) {
        return payslip.getPriority() >= 24;
    }

    /** PAYSLI_47: feeAmount < 250. */
    boolean rule47FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_48: ratePercent > 7.32. */
    boolean rule48RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("7.32")) > 0;
    }

    /** PAYSLI_49: score < 21. */
    boolean rule49Score(Payslip payslip) {
        return payslip.getScore() < 21;
    }

    /** PAYSLI_50: amount >= 500. */
    boolean rule50Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAYSLI_51: limitAmount > 10000. */
    boolean rule51LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_52: term >= 33. */
    boolean rule52Term(Payslip payslip) {
        return payslip.getTerm() >= 33;
    }

    /** PAYSLI_53: attempts >= 39. */
    boolean rule53Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 39;
    }

    /** PAYSLI_54: priority < 16. */
    boolean rule54Priority(Payslip payslip) {
        return payslip.getPriority() < 16;
    }

    /** PAYSLI_55: feeAmount < 5000. */
    boolean rule55FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_56: ratePercent >= 21.54. */
    boolean rule56RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("21.54")) >= 0;
    }

    /** PAYSLI_57: score < 15. */
    boolean rule57Score(Payslip payslip) {
        return payslip.getScore() < 15;
    }

    /** PAYSLI_58: amount >= 25000. */
    boolean rule58Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_59: limitAmount >= 25000. */
    boolean rule59LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAYSLI_60: term >= 38. */
    boolean rule60Term(Payslip payslip) {
        return payslip.getTerm() >= 38;
    }

    /** PAYSLI_61: attempts > 3. */
    boolean rule61Attempts(Payslip payslip) {
        return payslip.getAttempts() > 3;
    }

    /** PAYSLI_62: priority >= 3. */
    boolean rule62Priority(Payslip payslip) {
        return payslip.getPriority() >= 3;
    }

    /** PAYSLI_63: feeAmount < 5000. */
    boolean rule63FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_64: ratePercent < 27.26. */
    boolean rule64RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("27.26")) < 0;
    }

    /** PAYSLI_65: score >= 13. */
    boolean rule65Score(Payslip payslip) {
        return payslip.getScore() >= 13;
    }

    /** PAYSLI_66: amount > 2500. */
    boolean rule66Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_67: limitAmount < 10000. */
    boolean rule67LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_68: term < 33. */
    boolean rule68Term(Payslip payslip) {
        return payslip.getTerm() < 33;
    }

    /** PAYSLI_69: attempts < 23. */
    boolean rule69Attempts(Payslip payslip) {
        return payslip.getAttempts() < 23;
    }

    /** PAYSLI_70: priority < 39. */
    boolean rule70Priority(Payslip payslip) {
        return payslip.getPriority() < 39;
    }

    /** PAYSLI_71: feeAmount >= 5000. */
    boolean rule71FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_72: ratePercent < 12.6. */
    boolean rule72RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("12.6")) < 0;
    }

    /** PAYSLI_73: score > 29. */
    boolean rule73Score(Payslip payslip) {
        return payslip.getScore() > 29;
    }

    /** PAYSLI_74: amount < 1000. */
    boolean rule74Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_75: limitAmount >= 2500. */
    boolean rule75LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_76: term < 14. */
    boolean rule76Term(Payslip payslip) {
        return payslip.getTerm() < 14;
    }

    /** PAYSLI_77: attempts < 12. */
    boolean rule77Attempts(Payslip payslip) {
        return payslip.getAttempts() < 12;
    }

    /** PAYSLI_78: priority < 8. */
    boolean rule78Priority(Payslip payslip) {
        return payslip.getPriority() < 8;
    }

    /** PAYSLI_79: feeAmount < 1000. */
    boolean rule79FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_80: ratePercent < 8.5. */
    boolean rule80RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("8.5")) < 0;
    }

    /** PAYSLI_81: score < 37. */
    boolean rule81Score(Payslip payslip) {
        return payslip.getScore() < 37;
    }

    /** PAYSLI_82: amount < 1000. */
    boolean rule82Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_83: limitAmount < 5000. */
    boolean rule83LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_84: term >= 34. */
    boolean rule84Term(Payslip payslip) {
        return payslip.getTerm() >= 34;
    }

    /** PAYSLI_85: attempts >= 32. */
    boolean rule85Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 32;
    }

    /** PAYSLI_86: priority < 17. */
    boolean rule86Priority(Payslip payslip) {
        return payslip.getPriority() < 17;
    }

    /** PAYSLI_87: feeAmount >= 5000. */
    boolean rule87FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_88: ratePercent >= 26.86. */
    boolean rule88RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("26.86")) >= 0;
    }

    /** PAYSLI_89: score > 13. */
    boolean rule89Score(Payslip payslip) {
        return payslip.getScore() > 13;
    }

    /** PAYSLI_90: amount < 5000. */
    boolean rule90Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_91: limitAmount > 500. */
    boolean rule91LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_92: term > 26. */
    boolean rule92Term(Payslip payslip) {
        return payslip.getTerm() > 26;
    }

    /** PAYSLI_93: attempts < 6. */
    boolean rule93Attempts(Payslip payslip) {
        return payslip.getAttempts() < 6;
    }

    /** PAYSLI_94: priority > 13. */
    boolean rule94Priority(Payslip payslip) {
        return payslip.getPriority() > 13;
    }

    /** PAYSLI_95: feeAmount > 10000. */
    boolean rule95FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_96: ratePercent >= 13.89. */
    boolean rule96RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("13.89")) >= 0;
    }

    /** PAYSLI_97: score < 18. */
    boolean rule97Score(Payslip payslip) {
        return payslip.getScore() < 18;
    }
}

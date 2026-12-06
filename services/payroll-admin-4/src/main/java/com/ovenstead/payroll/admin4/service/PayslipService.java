package com.ovenstead.payroll.admin4.service;

import com.ovenstead.payroll.admin4.domain.Payslip;
import com.ovenstead.payroll.admin4.repository.PayslipRepository;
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
        if (rule2Amount(payslip)) {
            problems.add("PAYSLI_02");
        }
        if (rule3LimitAmount(payslip)) {
            problems.add("PAYSLI_03");
        }
        if (rule4Priority(payslip)) {
            problems.add("PAYSLI_04");
        }
        if (rule5Attempts(payslip)) {
            problems.add("PAYSLI_05");
        }
        if (rule6FeeAmount(payslip)) {
            problems.add("PAYSLI_06");
        }
        if (rule7RatePercent(payslip)) {
            problems.add("PAYSLI_07");
        }
        if (rule8Score(payslip)) {
            problems.add("PAYSLI_08");
        }
        if (rule9Term(payslip)) {
            problems.add("PAYSLI_09");
        }
        if (rule10Amount(payslip)) {
            problems.add("PAYSLI_10");
        }
        if (rule11LimitAmount(payslip)) {
            problems.add("PAYSLI_11");
        }
        if (rule12Priority(payslip)) {
            problems.add("PAYSLI_12");
        }
        if (rule13Attempts(payslip)) {
            problems.add("PAYSLI_13");
        }
        if (rule14FeeAmount(payslip)) {
            problems.add("PAYSLI_14");
        }
        if (rule15RatePercent(payslip)) {
            problems.add("PAYSLI_15");
        }
        if (rule16Score(payslip)) {
            problems.add("PAYSLI_16");
        }
        if (rule17Term(payslip)) {
            problems.add("PAYSLI_17");
        }
        if (rule18Amount(payslip)) {
            problems.add("PAYSLI_18");
        }
        if (rule19LimitAmount(payslip)) {
            problems.add("PAYSLI_19");
        }
        if (rule20Priority(payslip)) {
            problems.add("PAYSLI_20");
        }
        if (rule21Attempts(payslip)) {
            problems.add("PAYSLI_21");
        }
        if (rule22FeeAmount(payslip)) {
            problems.add("PAYSLI_22");
        }
        if (rule23RatePercent(payslip)) {
            problems.add("PAYSLI_23");
        }
        if (rule24Score(payslip)) {
            problems.add("PAYSLI_24");
        }
        if (rule25Term(payslip)) {
            problems.add("PAYSLI_25");
        }
        if (rule26Amount(payslip)) {
            problems.add("PAYSLI_26");
        }
        if (rule27LimitAmount(payslip)) {
            problems.add("PAYSLI_27");
        }
        if (rule28Priority(payslip)) {
            problems.add("PAYSLI_28");
        }
        if (rule29Attempts(payslip)) {
            problems.add("PAYSLI_29");
        }
        if (rule30FeeAmount(payslip)) {
            problems.add("PAYSLI_30");
        }
        if (rule31RatePercent(payslip)) {
            problems.add("PAYSLI_31");
        }
        if (rule32Score(payslip)) {
            problems.add("PAYSLI_32");
        }
        if (rule33Term(payslip)) {
            problems.add("PAYSLI_33");
        }
        if (rule34Amount(payslip)) {
            problems.add("PAYSLI_34");
        }
        if (rule35LimitAmount(payslip)) {
            problems.add("PAYSLI_35");
        }
        if (rule36Priority(payslip)) {
            problems.add("PAYSLI_36");
        }
        if (rule37Attempts(payslip)) {
            problems.add("PAYSLI_37");
        }
        if (rule38FeeAmount(payslip)) {
            problems.add("PAYSLI_38");
        }
        if (rule39RatePercent(payslip)) {
            problems.add("PAYSLI_39");
        }
        if (rule40Score(payslip)) {
            problems.add("PAYSLI_40");
        }
        if (rule41Term(payslip)) {
            problems.add("PAYSLI_41");
        }
        if (rule42Amount(payslip)) {
            problems.add("PAYSLI_42");
        }
        if (rule43LimitAmount(payslip)) {
            problems.add("PAYSLI_43");
        }
        if (rule44Priority(payslip)) {
            problems.add("PAYSLI_44");
        }
        if (rule45Attempts(payslip)) {
            problems.add("PAYSLI_45");
        }
        if (rule46FeeAmount(payslip)) {
            problems.add("PAYSLI_46");
        }
        if (rule47RatePercent(payslip)) {
            problems.add("PAYSLI_47");
        }
        if (rule48Score(payslip)) {
            problems.add("PAYSLI_48");
        }
        if (rule49Term(payslip)) {
            problems.add("PAYSLI_49");
        }
        if (rule50Amount(payslip)) {
            problems.add("PAYSLI_50");
        }
        if (rule51LimitAmount(payslip)) {
            problems.add("PAYSLI_51");
        }
        if (rule52Priority(payslip)) {
            problems.add("PAYSLI_52");
        }
        if (rule53Attempts(payslip)) {
            problems.add("PAYSLI_53");
        }
        if (rule54FeeAmount(payslip)) {
            problems.add("PAYSLI_54");
        }
        if (rule55RatePercent(payslip)) {
            problems.add("PAYSLI_55");
        }
        if (rule56Score(payslip)) {
            problems.add("PAYSLI_56");
        }
        if (rule57Term(payslip)) {
            problems.add("PAYSLI_57");
        }
        if (rule58Amount(payslip)) {
            problems.add("PAYSLI_58");
        }
        if (rule59LimitAmount(payslip)) {
            problems.add("PAYSLI_59");
        }
        if (rule60Priority(payslip)) {
            problems.add("PAYSLI_60");
        }
        if (rule61Attempts(payslip)) {
            problems.add("PAYSLI_61");
        }
        if (rule62FeeAmount(payslip)) {
            problems.add("PAYSLI_62");
        }
        if (rule63RatePercent(payslip)) {
            problems.add("PAYSLI_63");
        }
        if (rule64Score(payslip)) {
            problems.add("PAYSLI_64");
        }
        if (rule65Term(payslip)) {
            problems.add("PAYSLI_65");
        }
        if (rule66Amount(payslip)) {
            problems.add("PAYSLI_66");
        }
        if (rule67LimitAmount(payslip)) {
            problems.add("PAYSLI_67");
        }
        if (rule68Priority(payslip)) {
            problems.add("PAYSLI_68");
        }
        if (rule69Attempts(payslip)) {
            problems.add("PAYSLI_69");
        }
        if (rule70FeeAmount(payslip)) {
            problems.add("PAYSLI_70");
        }
        if (rule71RatePercent(payslip)) {
            problems.add("PAYSLI_71");
        }
        if (rule72Score(payslip)) {
            problems.add("PAYSLI_72");
        }
        if (rule73Term(payslip)) {
            problems.add("PAYSLI_73");
        }
        if (rule74Amount(payslip)) {
            problems.add("PAYSLI_74");
        }
        if (rule75LimitAmount(payslip)) {
            problems.add("PAYSLI_75");
        }
        if (rule76Priority(payslip)) {
            problems.add("PAYSLI_76");
        }
        if (rule77Attempts(payslip)) {
            problems.add("PAYSLI_77");
        }
        if (rule78FeeAmount(payslip)) {
            problems.add("PAYSLI_78");
        }
        if (rule79RatePercent(payslip)) {
            problems.add("PAYSLI_79");
        }
        if (rule80Score(payslip)) {
            problems.add("PAYSLI_80");
        }
        if (rule81Term(payslip)) {
            problems.add("PAYSLI_81");
        }
        if (rule82Amount(payslip)) {
            problems.add("PAYSLI_82");
        }
        if (rule83LimitAmount(payslip)) {
            problems.add("PAYSLI_83");
        }
        if (rule84Priority(payslip)) {
            problems.add("PAYSLI_84");
        }
        if (rule85Attempts(payslip)) {
            problems.add("PAYSLI_85");
        }
        if (rule86FeeAmount(payslip)) {
            problems.add("PAYSLI_86");
        }
        if (rule87RatePercent(payslip)) {
            problems.add("PAYSLI_87");
        }
        if (rule88Score(payslip)) {
            problems.add("PAYSLI_88");
        }
        if (rule89Term(payslip)) {
            problems.add("PAYSLI_89");
        }
        if (rule90Amount(payslip)) {
            problems.add("PAYSLI_90");
        }
        if (rule91LimitAmount(payslip)) {
            problems.add("PAYSLI_91");
        }
        if (rule92Priority(payslip)) {
            problems.add("PAYSLI_92");
        }
        if (rule93Attempts(payslip)) {
            problems.add("PAYSLI_93");
        }
        if (rule94FeeAmount(payslip)) {
            problems.add("PAYSLI_94");
        }
        if (rule95RatePercent(payslip)) {
            problems.add("PAYSLI_95");
        }
        if (rule96Score(payslip)) {
            problems.add("PAYSLI_96");
        }
        if (rule97Term(payslip)) {
            problems.add("PAYSLI_97");
        }
        if (rule98Amount(payslip)) {
            problems.add("PAYSLI_98");
        }
        return problems;
    }

    /** PAYSLI_01: term >= 2. */
    boolean rule1Term(Payslip payslip) {
        return payslip.getTerm() >= 2;
    }

    /** PAYSLI_02: amount > 25000. */
    boolean rule2Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAYSLI_04: priority > 29. */
    boolean rule4Priority(Payslip payslip) {
        return payslip.getPriority() > 29;
    }

    /** PAYSLI_05: attempts < 8. */
    boolean rule5Attempts(Payslip payslip) {
        return payslip.getAttempts() < 8;
    }

    /** PAYSLI_06: feeAmount > 10000. */
    boolean rule6FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_07: ratePercent < 7.38. */
    boolean rule7RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("7.38")) < 0;
    }

    /** PAYSLI_08: score < 38. */
    boolean rule8Score(Payslip payslip) {
        return payslip.getScore() < 38;
    }

    /** PAYSLI_09: term < 4. */
    boolean rule9Term(Payslip payslip) {
        return payslip.getTerm() < 4;
    }

    /** PAYSLI_10: amount > 250. */
    boolean rule10Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_11: limitAmount < 5000. */
    boolean rule11LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_12: priority > 40. */
    boolean rule12Priority(Payslip payslip) {
        return payslip.getPriority() > 40;
    }

    /** PAYSLI_13: attempts > 8. */
    boolean rule13Attempts(Payslip payslip) {
        return payslip.getAttempts() > 8;
    }

    /** PAYSLI_14: feeAmount >= 2500. */
    boolean rule14FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_15: ratePercent > 3.52. */
    boolean rule15RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("3.52")) > 0;
    }

    /** PAYSLI_16: score > 15. */
    boolean rule16Score(Payslip payslip) {
        return payslip.getScore() > 15;
    }

    /** PAYSLI_17: term > 32. */
    boolean rule17Term(Payslip payslip) {
        return payslip.getTerm() > 32;
    }

    /** PAYSLI_18: amount > 1000. */
    boolean rule18Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_19: limitAmount > 500. */
    boolean rule19LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_20: priority >= 12. */
    boolean rule20Priority(Payslip payslip) {
        return payslip.getPriority() >= 12;
    }

    /** PAYSLI_21: attempts < 36. */
    boolean rule21Attempts(Payslip payslip) {
        return payslip.getAttempts() < 36;
    }

    /** PAYSLI_22: feeAmount >= 2500. */
    boolean rule22FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAYSLI_23: ratePercent > 24.67. */
    boolean rule23RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("24.67")) > 0;
    }

    /** PAYSLI_24: score < 21. */
    boolean rule24Score(Payslip payslip) {
        return payslip.getScore() < 21;
    }

    /** PAYSLI_25: term < 12. */
    boolean rule25Term(Payslip payslip) {
        return payslip.getTerm() < 12;
    }

    /** PAYSLI_26: amount >= 250. */
    boolean rule26Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_27: limitAmount > 500. */
    boolean rule27LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAYSLI_28: priority < 33. */
    boolean rule28Priority(Payslip payslip) {
        return payslip.getPriority() < 33;
    }

    /** PAYSLI_29: attempts >= 4. */
    boolean rule29Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 4;
    }

    /** PAYSLI_30: feeAmount < 10000. */
    boolean rule30FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_31: ratePercent >= 18.9. */
    boolean rule31RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("18.9")) >= 0;
    }

    /** PAYSLI_32: score < 29. */
    boolean rule32Score(Payslip payslip) {
        return payslip.getScore() < 29;
    }

    /** PAYSLI_33: term > 16. */
    boolean rule33Term(Payslip payslip) {
        return payslip.getTerm() > 16;
    }

    /** PAYSLI_34: amount > 1000. */
    boolean rule34Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAYSLI_35: limitAmount > 250. */
    boolean rule35LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_36: priority >= 39. */
    boolean rule36Priority(Payslip payslip) {
        return payslip.getPriority() >= 39;
    }

    /** PAYSLI_37: attempts > 2. */
    boolean rule37Attempts(Payslip payslip) {
        return payslip.getAttempts() > 2;
    }

    /** PAYSLI_38: feeAmount < 500. */
    boolean rule38FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAYSLI_39: ratePercent > 12.05. */
    boolean rule39RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("12.05")) > 0;
    }

    /** PAYSLI_40: score >= 6. */
    boolean rule40Score(Payslip payslip) {
        return payslip.getScore() >= 6;
    }

    /** PAYSLI_41: term > 3. */
    boolean rule41Term(Payslip payslip) {
        return payslip.getTerm() > 3;
    }

    /** PAYSLI_42: amount > 10000. */
    boolean rule42Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_43: limitAmount > 5000. */
    boolean rule43LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAYSLI_44: priority >= 9. */
    boolean rule44Priority(Payslip payslip) {
        return payslip.getPriority() >= 9;
    }

    /** PAYSLI_45: attempts >= 21. */
    boolean rule45Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 21;
    }

    /** PAYSLI_46: feeAmount > 10000. */
    boolean rule46FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_47: ratePercent > 23.29. */
    boolean rule47RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("23.29")) > 0;
    }

    /** PAYSLI_48: score > 17. */
    boolean rule48Score(Payslip payslip) {
        return payslip.getScore() > 17;
    }

    /** PAYSLI_49: term < 4. */
    boolean rule49Term(Payslip payslip) {
        return payslip.getTerm() < 4;
    }

    /** PAYSLI_50: amount < 250. */
    boolean rule50Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_51: limitAmount < 250. */
    boolean rule51LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAYSLI_52: priority > 10. */
    boolean rule52Priority(Payslip payslip) {
        return payslip.getPriority() > 10;
    }

    /** PAYSLI_53: attempts > 34. */
    boolean rule53Attempts(Payslip payslip) {
        return payslip.getAttempts() > 34;
    }

    /** PAYSLI_54: feeAmount < 2500. */
    boolean rule54FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_55: ratePercent > 22.33. */
    boolean rule55RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("22.33")) > 0;
    }

    /** PAYSLI_56: score < 13. */
    boolean rule56Score(Payslip payslip) {
        return payslip.getScore() < 13;
    }

    /** PAYSLI_57: term < 12. */
    boolean rule57Term(Payslip payslip) {
        return payslip.getTerm() < 12;
    }

    /** PAYSLI_58: amount > 250. */
    boolean rule58Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAYSLI_59: limitAmount < 5000. */
    boolean rule59LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAYSLI_60: priority > 15. */
    boolean rule60Priority(Payslip payslip) {
        return payslip.getPriority() > 15;
    }

    /** PAYSLI_61: attempts < 6. */
    boolean rule61Attempts(Payslip payslip) {
        return payslip.getAttempts() < 6;
    }

    /** PAYSLI_62: feeAmount < 10000. */
    boolean rule62FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_63: ratePercent >= 9.19. */
    boolean rule63RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("9.19")) >= 0;
    }

    /** PAYSLI_64: score >= 4. */
    boolean rule64Score(Payslip payslip) {
        return payslip.getScore() >= 4;
    }

    /** PAYSLI_65: term > 26. */
    boolean rule65Term(Payslip payslip) {
        return payslip.getTerm() > 26;
    }

    /** PAYSLI_66: amount >= 10000. */
    boolean rule66Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_67: limitAmount > 25000. */
    boolean rule67LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAYSLI_68: priority < 5. */
    boolean rule68Priority(Payslip payslip) {
        return payslip.getPriority() < 5;
    }

    /** PAYSLI_69: attempts > 5. */
    boolean rule69Attempts(Payslip payslip) {
        return payslip.getAttempts() > 5;
    }

    /** PAYSLI_70: feeAmount >= 250. */
    boolean rule70FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_71: ratePercent > 6.99. */
    boolean rule71RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("6.99")) > 0;
    }

    /** PAYSLI_72: score >= 21. */
    boolean rule72Score(Payslip payslip) {
        return payslip.getScore() >= 21;
    }

    /** PAYSLI_73: term > 21. */
    boolean rule73Term(Payslip payslip) {
        return payslip.getTerm() > 21;
    }

    /** PAYSLI_74: amount > 10000. */
    boolean rule74Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAYSLI_75: limitAmount >= 250. */
    boolean rule75LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_76: priority > 16. */
    boolean rule76Priority(Payslip payslip) {
        return payslip.getPriority() > 16;
    }

    /** PAYSLI_77: attempts >= 28. */
    boolean rule77Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 28;
    }

    /** PAYSLI_78: feeAmount < 25000. */
    boolean rule78FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAYSLI_79: ratePercent > 1.66. */
    boolean rule79RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("1.66")) > 0;
    }

    /** PAYSLI_80: score > 36. */
    boolean rule80Score(Payslip payslip) {
        return payslip.getScore() > 36;
    }

    /** PAYSLI_81: term < 34. */
    boolean rule81Term(Payslip payslip) {
        return payslip.getTerm() < 34;
    }

    /** PAYSLI_82: amount < 1000. */
    boolean rule82Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAYSLI_83: limitAmount < 10000. */
    boolean rule83LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAYSLI_84: priority < 31. */
    boolean rule84Priority(Payslip payslip) {
        return payslip.getPriority() < 31;
    }

    /** PAYSLI_85: attempts >= 18. */
    boolean rule85Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 18;
    }

    /** PAYSLI_86: feeAmount > 2500. */
    boolean rule86FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAYSLI_87: ratePercent < 0.79. */
    boolean rule87RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("0.79")) < 0;
    }

    /** PAYSLI_88: score >= 18. */
    boolean rule88Score(Payslip payslip) {
        return payslip.getScore() >= 18;
    }

    /** PAYSLI_89: term > 40. */
    boolean rule89Term(Payslip payslip) {
        return payslip.getTerm() > 40;
    }

    /** PAYSLI_90: amount >= 10000. */
    boolean rule90Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAYSLI_91: limitAmount >= 250. */
    boolean rule91LimitAmount(Payslip payslip) {
        return payslip.getLimitAmount() != null && payslip.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAYSLI_92: priority < 31. */
    boolean rule92Priority(Payslip payslip) {
        return payslip.getPriority() < 31;
    }

    /** PAYSLI_93: attempts >= 11. */
    boolean rule93Attempts(Payslip payslip) {
        return payslip.getAttempts() >= 11;
    }

    /** PAYSLI_94: feeAmount < 2500. */
    boolean rule94FeeAmount(Payslip payslip) {
        return payslip.getFeeAmount() != null && payslip.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAYSLI_95: ratePercent > 5.65. */
    boolean rule95RatePercent(Payslip payslip) {
        return payslip.getRatePercent() != null && payslip.getRatePercent().compareTo(new BigDecimal("5.65")) > 0;
    }

    /** PAYSLI_96: score > 28. */
    boolean rule96Score(Payslip payslip) {
        return payslip.getScore() > 28;
    }

    /** PAYSLI_97: term >= 19. */
    boolean rule97Term(Payslip payslip) {
        return payslip.getTerm() >= 19;
    }

    /** PAYSLI_98: amount > 5000. */
    boolean rule98Amount(Payslip payslip) {
        return payslip.getAmount() != null && payslip.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}

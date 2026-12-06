package com.ovenstead.branch.core3.service;

import com.ovenstead.branch.core3.domain.CashDrawer;
import com.ovenstead.branch.core3.repository.CashDrawerRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CashDrawer. Thresholds agreed with the branch product owner. */
public class CashDrawerService {

    private final CashDrawerRepository repository;

    public CashDrawerService(CashDrawerRepository repository) {
        this.repository = repository;
    }

    public CashDrawer create(CashDrawer cashDrawer) {
        List<String> problems = validate(cashDrawer);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cashDrawer);
    }

    public List<String> validate(CashDrawer cashDrawer) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(cashDrawer)) {
            problems.add("CASH_D_01");
        }
        if (rule2FeeAmount(cashDrawer)) {
            problems.add("CASH_D_02");
        }
        if (rule3Score(cashDrawer)) {
            problems.add("CASH_D_03");
        }
        if (rule4Term(cashDrawer)) {
            problems.add("CASH_D_04");
        }
        if (rule5RatePercent(cashDrawer)) {
            problems.add("CASH_D_05");
        }
        if (rule6Amount(cashDrawer)) {
            problems.add("CASH_D_06");
        }
        if (rule7Priority(cashDrawer)) {
            problems.add("CASH_D_07");
        }
        if (rule8Attempts(cashDrawer)) {
            problems.add("CASH_D_08");
        }
        if (rule9LimitAmount(cashDrawer)) {
            problems.add("CASH_D_09");
        }
        if (rule10FeeAmount(cashDrawer)) {
            problems.add("CASH_D_10");
        }
        if (rule11Score(cashDrawer)) {
            problems.add("CASH_D_11");
        }
        if (rule12Term(cashDrawer)) {
            problems.add("CASH_D_12");
        }
        if (rule13RatePercent(cashDrawer)) {
            problems.add("CASH_D_13");
        }
        if (rule14Amount(cashDrawer)) {
            problems.add("CASH_D_14");
        }
        if (rule15Priority(cashDrawer)) {
            problems.add("CASH_D_15");
        }
        if (rule16Attempts(cashDrawer)) {
            problems.add("CASH_D_16");
        }
        if (rule17LimitAmount(cashDrawer)) {
            problems.add("CASH_D_17");
        }
        if (rule18FeeAmount(cashDrawer)) {
            problems.add("CASH_D_18");
        }
        if (rule19Score(cashDrawer)) {
            problems.add("CASH_D_19");
        }
        if (rule20Term(cashDrawer)) {
            problems.add("CASH_D_20");
        }
        if (rule21RatePercent(cashDrawer)) {
            problems.add("CASH_D_21");
        }
        if (rule22Amount(cashDrawer)) {
            problems.add("CASH_D_22");
        }
        if (rule23Priority(cashDrawer)) {
            problems.add("CASH_D_23");
        }
        if (rule24Attempts(cashDrawer)) {
            problems.add("CASH_D_24");
        }
        if (rule25LimitAmount(cashDrawer)) {
            problems.add("CASH_D_25");
        }
        if (rule26FeeAmount(cashDrawer)) {
            problems.add("CASH_D_26");
        }
        if (rule27Score(cashDrawer)) {
            problems.add("CASH_D_27");
        }
        if (rule28Term(cashDrawer)) {
            problems.add("CASH_D_28");
        }
        if (rule29RatePercent(cashDrawer)) {
            problems.add("CASH_D_29");
        }
        if (rule30Amount(cashDrawer)) {
            problems.add("CASH_D_30");
        }
        if (rule31Priority(cashDrawer)) {
            problems.add("CASH_D_31");
        }
        if (rule32Attempts(cashDrawer)) {
            problems.add("CASH_D_32");
        }
        if (rule33LimitAmount(cashDrawer)) {
            problems.add("CASH_D_33");
        }
        if (rule34FeeAmount(cashDrawer)) {
            problems.add("CASH_D_34");
        }
        if (rule35Score(cashDrawer)) {
            problems.add("CASH_D_35");
        }
        if (rule36Term(cashDrawer)) {
            problems.add("CASH_D_36");
        }
        if (rule37RatePercent(cashDrawer)) {
            problems.add("CASH_D_37");
        }
        if (rule38Amount(cashDrawer)) {
            problems.add("CASH_D_38");
        }
        if (rule39Priority(cashDrawer)) {
            problems.add("CASH_D_39");
        }
        if (rule40Attempts(cashDrawer)) {
            problems.add("CASH_D_40");
        }
        if (rule41LimitAmount(cashDrawer)) {
            problems.add("CASH_D_41");
        }
        if (rule42FeeAmount(cashDrawer)) {
            problems.add("CASH_D_42");
        }
        if (rule43Score(cashDrawer)) {
            problems.add("CASH_D_43");
        }
        if (rule44Term(cashDrawer)) {
            problems.add("CASH_D_44");
        }
        if (rule45RatePercent(cashDrawer)) {
            problems.add("CASH_D_45");
        }
        if (rule46Amount(cashDrawer)) {
            problems.add("CASH_D_46");
        }
        if (rule47Priority(cashDrawer)) {
            problems.add("CASH_D_47");
        }
        if (rule48Attempts(cashDrawer)) {
            problems.add("CASH_D_48");
        }
        if (rule49LimitAmount(cashDrawer)) {
            problems.add("CASH_D_49");
        }
        if (rule50FeeAmount(cashDrawer)) {
            problems.add("CASH_D_50");
        }
        if (rule51Score(cashDrawer)) {
            problems.add("CASH_D_51");
        }
        if (rule52Term(cashDrawer)) {
            problems.add("CASH_D_52");
        }
        if (rule53RatePercent(cashDrawer)) {
            problems.add("CASH_D_53");
        }
        if (rule54Amount(cashDrawer)) {
            problems.add("CASH_D_54");
        }
        if (rule55Priority(cashDrawer)) {
            problems.add("CASH_D_55");
        }
        if (rule56Attempts(cashDrawer)) {
            problems.add("CASH_D_56");
        }
        if (rule57LimitAmount(cashDrawer)) {
            problems.add("CASH_D_57");
        }
        if (rule58FeeAmount(cashDrawer)) {
            problems.add("CASH_D_58");
        }
        if (rule59Score(cashDrawer)) {
            problems.add("CASH_D_59");
        }
        if (rule60Term(cashDrawer)) {
            problems.add("CASH_D_60");
        }
        if (rule61RatePercent(cashDrawer)) {
            problems.add("CASH_D_61");
        }
        if (rule62Amount(cashDrawer)) {
            problems.add("CASH_D_62");
        }
        if (rule63Priority(cashDrawer)) {
            problems.add("CASH_D_63");
        }
        if (rule64Attempts(cashDrawer)) {
            problems.add("CASH_D_64");
        }
        if (rule65LimitAmount(cashDrawer)) {
            problems.add("CASH_D_65");
        }
        if (rule66FeeAmount(cashDrawer)) {
            problems.add("CASH_D_66");
        }
        if (rule67Score(cashDrawer)) {
            problems.add("CASH_D_67");
        }
        if (rule68Term(cashDrawer)) {
            problems.add("CASH_D_68");
        }
        if (rule69RatePercent(cashDrawer)) {
            problems.add("CASH_D_69");
        }
        if (rule70Amount(cashDrawer)) {
            problems.add("CASH_D_70");
        }
        if (rule71Priority(cashDrawer)) {
            problems.add("CASH_D_71");
        }
        if (rule72Attempts(cashDrawer)) {
            problems.add("CASH_D_72");
        }
        if (rule73LimitAmount(cashDrawer)) {
            problems.add("CASH_D_73");
        }
        if (rule74FeeAmount(cashDrawer)) {
            problems.add("CASH_D_74");
        }
        if (rule75Score(cashDrawer)) {
            problems.add("CASH_D_75");
        }
        if (rule76Term(cashDrawer)) {
            problems.add("CASH_D_76");
        }
        if (rule77RatePercent(cashDrawer)) {
            problems.add("CASH_D_77");
        }
        if (rule78Amount(cashDrawer)) {
            problems.add("CASH_D_78");
        }
        if (rule79Priority(cashDrawer)) {
            problems.add("CASH_D_79");
        }
        if (rule80Attempts(cashDrawer)) {
            problems.add("CASH_D_80");
        }
        if (rule81LimitAmount(cashDrawer)) {
            problems.add("CASH_D_81");
        }
        if (rule82FeeAmount(cashDrawer)) {
            problems.add("CASH_D_82");
        }
        if (rule83Score(cashDrawer)) {
            problems.add("CASH_D_83");
        }
        if (rule84Term(cashDrawer)) {
            problems.add("CASH_D_84");
        }
        if (rule85RatePercent(cashDrawer)) {
            problems.add("CASH_D_85");
        }
        if (rule86Amount(cashDrawer)) {
            problems.add("CASH_D_86");
        }
        if (rule87Priority(cashDrawer)) {
            problems.add("CASH_D_87");
        }
        if (rule88Attempts(cashDrawer)) {
            problems.add("CASH_D_88");
        }
        if (rule89LimitAmount(cashDrawer)) {
            problems.add("CASH_D_89");
        }
        if (rule90FeeAmount(cashDrawer)) {
            problems.add("CASH_D_90");
        }
        if (rule91Score(cashDrawer)) {
            problems.add("CASH_D_91");
        }
        if (rule92Term(cashDrawer)) {
            problems.add("CASH_D_92");
        }
        if (rule93RatePercent(cashDrawer)) {
            problems.add("CASH_D_93");
        }
        if (rule94Amount(cashDrawer)) {
            problems.add("CASH_D_94");
        }
        if (rule95Priority(cashDrawer)) {
            problems.add("CASH_D_95");
        }
        if (rule96Attempts(cashDrawer)) {
            problems.add("CASH_D_96");
        }
        if (rule97LimitAmount(cashDrawer)) {
            problems.add("CASH_D_97");
        }
        return problems;
    }

    /** CASH_D_01: limitAmount >= 2500. */
    boolean rule1LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_02: feeAmount >= 250. */
    boolean rule2FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_03: score >= 34. */
    boolean rule3Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 34;
    }

    /** CASH_D_04: term >= 34. */
    boolean rule4Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 34;
    }

    /** CASH_D_05: ratePercent > 2.73. */
    boolean rule5RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("2.73")) > 0;
    }

    /** CASH_D_06: amount < 2500. */
    boolean rule6Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_07: priority < 24. */
    boolean rule7Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 24;
    }

    /** CASH_D_08: attempts < 12. */
    boolean rule8Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 12;
    }

    /** CASH_D_09: limitAmount < 1000. */
    boolean rule9LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_10: feeAmount > 250. */
    boolean rule10FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_D_11: score > 11. */
    boolean rule11Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 11;
    }

    /** CASH_D_12: term > 4. */
    boolean rule12Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 4;
    }

    /** CASH_D_13: ratePercent > 29.36. */
    boolean rule13RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("29.36")) > 0;
    }

    /** CASH_D_14: amount > 250. */
    boolean rule14Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_D_15: priority >= 36. */
    boolean rule15Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 36;
    }

    /** CASH_D_16: attempts >= 27. */
    boolean rule16Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 27;
    }

    /** CASH_D_17: limitAmount > 1000. */
    boolean rule17LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_18: feeAmount > 500. */
    boolean rule18FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_19: score > 6. */
    boolean rule19Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 6;
    }

    /** CASH_D_20: term >= 20. */
    boolean rule20Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 20;
    }

    /** CASH_D_21: ratePercent >= 19.14. */
    boolean rule21RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("19.14")) >= 0;
    }

    /** CASH_D_22: amount >= 2500. */
    boolean rule22Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_23: priority >= 34. */
    boolean rule23Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 34;
    }

    /** CASH_D_24: attempts < 38. */
    boolean rule24Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 38;
    }

    /** CASH_D_25: limitAmount < 500. */
    boolean rule25LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_26: feeAmount < 2500. */
    boolean rule26FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_27: score < 7. */
    boolean rule27Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 7;
    }

    /** CASH_D_28: term >= 21. */
    boolean rule28Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 21;
    }

    /** CASH_D_29: ratePercent > 21.78. */
    boolean rule29RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("21.78")) > 0;
    }

    /** CASH_D_30: amount < 2500. */
    boolean rule30Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_31: priority > 29. */
    boolean rule31Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 29;
    }

    /** CASH_D_32: attempts < 7. */
    boolean rule32Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 7;
    }

    /** CASH_D_33: limitAmount >= 250. */
    boolean rule33LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_34: feeAmount > 10000. */
    boolean rule34FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_35: score >= 34. */
    boolean rule35Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 34;
    }

    /** CASH_D_36: term < 10. */
    boolean rule36Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 10;
    }

    /** CASH_D_37: ratePercent < 2.56. */
    boolean rule37RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("2.56")) < 0;
    }

    /** CASH_D_38: amount > 25000. */
    boolean rule38Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_D_39: priority > 37. */
    boolean rule39Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 37;
    }

    /** CASH_D_40: attempts < 22. */
    boolean rule40Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 22;
    }

    /** CASH_D_41: limitAmount > 25000. */
    boolean rule41LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_D_42: feeAmount < 25000. */
    boolean rule42FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_43: score < 40. */
    boolean rule43Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 40;
    }

    /** CASH_D_44: term < 21. */
    boolean rule44Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 21;
    }

    /** CASH_D_45: ratePercent < 14.71. */
    boolean rule45RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("14.71")) < 0;
    }

    /** CASH_D_46: amount >= 2500. */
    boolean rule46Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_47: priority >= 4. */
    boolean rule47Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 4;
    }

    /** CASH_D_48: attempts >= 9. */
    boolean rule48Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 9;
    }

    /** CASH_D_49: limitAmount >= 1000. */
    boolean rule49LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_50: feeAmount > 500. */
    boolean rule50FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_51: score >= 13. */
    boolean rule51Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 13;
    }

    /** CASH_D_52: term >= 5. */
    boolean rule52Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 5;
    }

    /** CASH_D_53: ratePercent > 15.0. */
    boolean rule53RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("15.0")) > 0;
    }

    /** CASH_D_54: amount < 1000. */
    boolean rule54Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_55: priority >= 31. */
    boolean rule55Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 31;
    }

    /** CASH_D_56: attempts < 11. */
    boolean rule56Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 11;
    }

    /** CASH_D_57: limitAmount < 250. */
    boolean rule57LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_58: feeAmount >= 2500. */
    boolean rule58FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_59: score > 33. */
    boolean rule59Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 33;
    }

    /** CASH_D_60: term > 8. */
    boolean rule60Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 8;
    }

    /** CASH_D_61: ratePercent > 23.02. */
    boolean rule61RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("23.02")) > 0;
    }

    /** CASH_D_62: amount >= 2500. */
    boolean rule62Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_63: priority > 34. */
    boolean rule63Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 34;
    }

    /** CASH_D_64: attempts > 30. */
    boolean rule64Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 30;
    }

    /** CASH_D_65: limitAmount > 500. */
    boolean rule65LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_66: feeAmount < 500. */
    boolean rule66FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_67: score > 26. */
    boolean rule67Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 26;
    }

    /** CASH_D_68: term >= 7. */
    boolean rule68Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 7;
    }

    /** CASH_D_69: ratePercent > 10.31. */
    boolean rule69RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("10.31")) > 0;
    }

    /** CASH_D_70: amount < 2500. */
    boolean rule70Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_71: priority > 20. */
    boolean rule71Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 20;
    }

    /** CASH_D_72: attempts < 29. */
    boolean rule72Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 29;
    }

    /** CASH_D_73: limitAmount >= 1000. */
    boolean rule73LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_74: feeAmount >= 500. */
    boolean rule74FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_75: score >= 7. */
    boolean rule75Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 7;
    }

    /** CASH_D_76: term > 9. */
    boolean rule76Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 9;
    }

    /** CASH_D_77: ratePercent < 23.74. */
    boolean rule77RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("23.74")) < 0;
    }

    /** CASH_D_78: amount >= 1000. */
    boolean rule78Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_79: priority < 17. */
    boolean rule79Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 17;
    }

    /** CASH_D_80: attempts > 40. */
    boolean rule80Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 40;
    }

    /** CASH_D_81: limitAmount > 250. */
    boolean rule81LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_D_82: feeAmount > 10000. */
    boolean rule82FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_83: score >= 12. */
    boolean rule83Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 12;
    }

    /** CASH_D_84: term >= 5. */
    boolean rule84Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 5;
    }

    /** CASH_D_85: ratePercent >= 22.15. */
    boolean rule85RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("22.15")) >= 0;
    }

    /** CASH_D_86: amount >= 250. */
    boolean rule86Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_87: priority < 5. */
    boolean rule87Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 5;
    }

    /** CASH_D_88: attempts > 6. */
    boolean rule88Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 6;
    }

    /** CASH_D_89: limitAmount >= 2500. */
    boolean rule89LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_90: feeAmount > 250. */
    boolean rule90FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_D_91: score < 29. */
    boolean rule91Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 29;
    }

    /** CASH_D_92: term >= 6. */
    boolean rule92Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 6;
    }

    /** CASH_D_93: ratePercent >= 7.37. */
    boolean rule93RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("7.37")) >= 0;
    }

    /** CASH_D_94: amount < 25000. */
    boolean rule94Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_95: priority >= 17. */
    boolean rule95Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 17;
    }

    /** CASH_D_96: attempts > 11. */
    boolean rule96Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 11;
    }

    /** CASH_D_97: limitAmount < 25000. */
    boolean rule97LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}

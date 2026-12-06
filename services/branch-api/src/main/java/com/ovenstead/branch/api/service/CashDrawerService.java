package com.ovenstead.branch.api.service;

import com.ovenstead.branch.api.domain.CashDrawer;
import com.ovenstead.branch.api.repository.CashDrawerRepository;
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
        if (rule1Attempts(cashDrawer)) {
            problems.add("CASH_D_01");
        }
        if (rule2FeeAmount(cashDrawer)) {
            problems.add("CASH_D_02");
        }
        if (rule3RatePercent(cashDrawer)) {
            problems.add("CASH_D_03");
        }
        if (rule4Amount(cashDrawer)) {
            problems.add("CASH_D_04");
        }
        if (rule5Score(cashDrawer)) {
            problems.add("CASH_D_05");
        }
        if (rule6Term(cashDrawer)) {
            problems.add("CASH_D_06");
        }
        if (rule7Priority(cashDrawer)) {
            problems.add("CASH_D_07");
        }
        if (rule8LimitAmount(cashDrawer)) {
            problems.add("CASH_D_08");
        }
        if (rule9Attempts(cashDrawer)) {
            problems.add("CASH_D_09");
        }
        if (rule10FeeAmount(cashDrawer)) {
            problems.add("CASH_D_10");
        }
        if (rule11RatePercent(cashDrawer)) {
            problems.add("CASH_D_11");
        }
        if (rule12Amount(cashDrawer)) {
            problems.add("CASH_D_12");
        }
        if (rule13Score(cashDrawer)) {
            problems.add("CASH_D_13");
        }
        if (rule14Term(cashDrawer)) {
            problems.add("CASH_D_14");
        }
        if (rule15Priority(cashDrawer)) {
            problems.add("CASH_D_15");
        }
        if (rule16LimitAmount(cashDrawer)) {
            problems.add("CASH_D_16");
        }
        if (rule17Attempts(cashDrawer)) {
            problems.add("CASH_D_17");
        }
        if (rule18FeeAmount(cashDrawer)) {
            problems.add("CASH_D_18");
        }
        if (rule19RatePercent(cashDrawer)) {
            problems.add("CASH_D_19");
        }
        if (rule20Amount(cashDrawer)) {
            problems.add("CASH_D_20");
        }
        if (rule21Score(cashDrawer)) {
            problems.add("CASH_D_21");
        }
        if (rule22Term(cashDrawer)) {
            problems.add("CASH_D_22");
        }
        if (rule23Priority(cashDrawer)) {
            problems.add("CASH_D_23");
        }
        if (rule24LimitAmount(cashDrawer)) {
            problems.add("CASH_D_24");
        }
        if (rule25Attempts(cashDrawer)) {
            problems.add("CASH_D_25");
        }
        if (rule26FeeAmount(cashDrawer)) {
            problems.add("CASH_D_26");
        }
        if (rule27RatePercent(cashDrawer)) {
            problems.add("CASH_D_27");
        }
        if (rule28Amount(cashDrawer)) {
            problems.add("CASH_D_28");
        }
        if (rule29Score(cashDrawer)) {
            problems.add("CASH_D_29");
        }
        if (rule30Term(cashDrawer)) {
            problems.add("CASH_D_30");
        }
        if (rule31Priority(cashDrawer)) {
            problems.add("CASH_D_31");
        }
        if (rule32LimitAmount(cashDrawer)) {
            problems.add("CASH_D_32");
        }
        if (rule33Attempts(cashDrawer)) {
            problems.add("CASH_D_33");
        }
        if (rule34FeeAmount(cashDrawer)) {
            problems.add("CASH_D_34");
        }
        if (rule35RatePercent(cashDrawer)) {
            problems.add("CASH_D_35");
        }
        if (rule36Amount(cashDrawer)) {
            problems.add("CASH_D_36");
        }
        if (rule37Score(cashDrawer)) {
            problems.add("CASH_D_37");
        }
        if (rule38Term(cashDrawer)) {
            problems.add("CASH_D_38");
        }
        if (rule39Priority(cashDrawer)) {
            problems.add("CASH_D_39");
        }
        if (rule40LimitAmount(cashDrawer)) {
            problems.add("CASH_D_40");
        }
        if (rule41Attempts(cashDrawer)) {
            problems.add("CASH_D_41");
        }
        if (rule42FeeAmount(cashDrawer)) {
            problems.add("CASH_D_42");
        }
        if (rule43RatePercent(cashDrawer)) {
            problems.add("CASH_D_43");
        }
        if (rule44Amount(cashDrawer)) {
            problems.add("CASH_D_44");
        }
        if (rule45Score(cashDrawer)) {
            problems.add("CASH_D_45");
        }
        if (rule46Term(cashDrawer)) {
            problems.add("CASH_D_46");
        }
        if (rule47Priority(cashDrawer)) {
            problems.add("CASH_D_47");
        }
        if (rule48LimitAmount(cashDrawer)) {
            problems.add("CASH_D_48");
        }
        if (rule49Attempts(cashDrawer)) {
            problems.add("CASH_D_49");
        }
        if (rule50FeeAmount(cashDrawer)) {
            problems.add("CASH_D_50");
        }
        if (rule51RatePercent(cashDrawer)) {
            problems.add("CASH_D_51");
        }
        if (rule52Amount(cashDrawer)) {
            problems.add("CASH_D_52");
        }
        if (rule53Score(cashDrawer)) {
            problems.add("CASH_D_53");
        }
        if (rule54Term(cashDrawer)) {
            problems.add("CASH_D_54");
        }
        if (rule55Priority(cashDrawer)) {
            problems.add("CASH_D_55");
        }
        if (rule56LimitAmount(cashDrawer)) {
            problems.add("CASH_D_56");
        }
        if (rule57Attempts(cashDrawer)) {
            problems.add("CASH_D_57");
        }
        if (rule58FeeAmount(cashDrawer)) {
            problems.add("CASH_D_58");
        }
        if (rule59RatePercent(cashDrawer)) {
            problems.add("CASH_D_59");
        }
        if (rule60Amount(cashDrawer)) {
            problems.add("CASH_D_60");
        }
        if (rule61Score(cashDrawer)) {
            problems.add("CASH_D_61");
        }
        if (rule62Term(cashDrawer)) {
            problems.add("CASH_D_62");
        }
        if (rule63Priority(cashDrawer)) {
            problems.add("CASH_D_63");
        }
        if (rule64LimitAmount(cashDrawer)) {
            problems.add("CASH_D_64");
        }
        if (rule65Attempts(cashDrawer)) {
            problems.add("CASH_D_65");
        }
        if (rule66FeeAmount(cashDrawer)) {
            problems.add("CASH_D_66");
        }
        if (rule67RatePercent(cashDrawer)) {
            problems.add("CASH_D_67");
        }
        if (rule68Amount(cashDrawer)) {
            problems.add("CASH_D_68");
        }
        if (rule69Score(cashDrawer)) {
            problems.add("CASH_D_69");
        }
        if (rule70Term(cashDrawer)) {
            problems.add("CASH_D_70");
        }
        if (rule71Priority(cashDrawer)) {
            problems.add("CASH_D_71");
        }
        if (rule72LimitAmount(cashDrawer)) {
            problems.add("CASH_D_72");
        }
        if (rule73Attempts(cashDrawer)) {
            problems.add("CASH_D_73");
        }
        if (rule74FeeAmount(cashDrawer)) {
            problems.add("CASH_D_74");
        }
        if (rule75RatePercent(cashDrawer)) {
            problems.add("CASH_D_75");
        }
        if (rule76Amount(cashDrawer)) {
            problems.add("CASH_D_76");
        }
        if (rule77Score(cashDrawer)) {
            problems.add("CASH_D_77");
        }
        if (rule78Term(cashDrawer)) {
            problems.add("CASH_D_78");
        }
        if (rule79Priority(cashDrawer)) {
            problems.add("CASH_D_79");
        }
        if (rule80LimitAmount(cashDrawer)) {
            problems.add("CASH_D_80");
        }
        if (rule81Attempts(cashDrawer)) {
            problems.add("CASH_D_81");
        }
        if (rule82FeeAmount(cashDrawer)) {
            problems.add("CASH_D_82");
        }
        if (rule83RatePercent(cashDrawer)) {
            problems.add("CASH_D_83");
        }
        if (rule84Amount(cashDrawer)) {
            problems.add("CASH_D_84");
        }
        if (rule85Score(cashDrawer)) {
            problems.add("CASH_D_85");
        }
        if (rule86Term(cashDrawer)) {
            problems.add("CASH_D_86");
        }
        if (rule87Priority(cashDrawer)) {
            problems.add("CASH_D_87");
        }
        if (rule88LimitAmount(cashDrawer)) {
            problems.add("CASH_D_88");
        }
        if (rule89Attempts(cashDrawer)) {
            problems.add("CASH_D_89");
        }
        if (rule90FeeAmount(cashDrawer)) {
            problems.add("CASH_D_90");
        }
        if (rule91RatePercent(cashDrawer)) {
            problems.add("CASH_D_91");
        }
        if (rule92Amount(cashDrawer)) {
            problems.add("CASH_D_92");
        }
        if (rule93Score(cashDrawer)) {
            problems.add("CASH_D_93");
        }
        if (rule94Term(cashDrawer)) {
            problems.add("CASH_D_94");
        }
        if (rule95Priority(cashDrawer)) {
            problems.add("CASH_D_95");
        }
        if (rule96LimitAmount(cashDrawer)) {
            problems.add("CASH_D_96");
        }
        if (rule97Attempts(cashDrawer)) {
            problems.add("CASH_D_97");
        }
        return problems;
    }

    /** CASH_D_01: attempts < 23. */
    boolean rule1Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 23;
    }

    /** CASH_D_02: feeAmount > 5000. */
    boolean rule2FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_03: ratePercent < 13.07. */
    boolean rule3RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("13.07")) < 0;
    }

    /** CASH_D_04: amount >= 1000. */
    boolean rule4Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_05: score < 27. */
    boolean rule5Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 27;
    }

    /** CASH_D_06: term < 36. */
    boolean rule6Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 36;
    }

    /** CASH_D_07: priority > 3. */
    boolean rule7Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 3;
    }

    /** CASH_D_08: limitAmount >= 10000. */
    boolean rule8LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_09: attempts < 26. */
    boolean rule9Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 26;
    }

    /** CASH_D_10: feeAmount < 250. */
    boolean rule10FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_11: ratePercent >= 24.59. */
    boolean rule11RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("24.59")) >= 0;
    }

    /** CASH_D_12: amount > 2500. */
    boolean rule12Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_D_13: score >= 6. */
    boolean rule13Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 6;
    }

    /** CASH_D_14: term < 14. */
    boolean rule14Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 14;
    }

    /** CASH_D_15: priority >= 19. */
    boolean rule15Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 19;
    }

    /** CASH_D_16: limitAmount < 2500. */
    boolean rule16LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_17: attempts >= 26. */
    boolean rule17Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 26;
    }

    /** CASH_D_18: feeAmount < 500. */
    boolean rule18FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_19: ratePercent > 2.19. */
    boolean rule19RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("2.19")) > 0;
    }

    /** CASH_D_20: amount >= 5000. */
    boolean rule20Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_21: score >= 32. */
    boolean rule21Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 32;
    }

    /** CASH_D_22: term >= 28. */
    boolean rule22Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 28;
    }

    /** CASH_D_23: priority > 4. */
    boolean rule23Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 4;
    }

    /** CASH_D_24: limitAmount > 1000. */
    boolean rule24LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_25: attempts >= 16. */
    boolean rule25Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 16;
    }

    /** CASH_D_26: feeAmount > 1000. */
    boolean rule26FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_27: ratePercent >= 12.24. */
    boolean rule27RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("12.24")) >= 0;
    }

    /** CASH_D_28: amount >= 5000. */
    boolean rule28Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_29: score > 4. */
    boolean rule29Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 4;
    }

    /** CASH_D_30: term > 20. */
    boolean rule30Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 20;
    }

    /** CASH_D_31: priority >= 9. */
    boolean rule31Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 9;
    }

    /** CASH_D_32: limitAmount < 1000. */
    boolean rule32LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_33: attempts < 2. */
    boolean rule33Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 2;
    }

    /** CASH_D_34: feeAmount < 250. */
    boolean rule34FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_35: ratePercent >= 20.56. */
    boolean rule35RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("20.56")) >= 0;
    }

    /** CASH_D_36: amount < 2500. */
    boolean rule36Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_37: score > 15. */
    boolean rule37Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 15;
    }

    /** CASH_D_38: term < 17. */
    boolean rule38Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 17;
    }

    /** CASH_D_39: priority > 6. */
    boolean rule39Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 6;
    }

    /** CASH_D_40: limitAmount < 250. */
    boolean rule40LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_41: attempts > 35. */
    boolean rule41Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 35;
    }

    /** CASH_D_42: feeAmount >= 2500. */
    boolean rule42FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_43: ratePercent >= 5.72. */
    boolean rule43RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("5.72")) >= 0;
    }

    /** CASH_D_44: amount < 25000. */
    boolean rule44Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_45: score < 3. */
    boolean rule45Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 3;
    }

    /** CASH_D_46: term < 23. */
    boolean rule46Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 23;
    }

    /** CASH_D_47: priority >= 25. */
    boolean rule47Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 25;
    }

    /** CASH_D_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_49: attempts < 18. */
    boolean rule49Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 18;
    }

    /** CASH_D_50: feeAmount >= 25000. */
    boolean rule50FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_D_51: ratePercent > 20.33. */
    boolean rule51RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("20.33")) > 0;
    }

    /** CASH_D_52: amount >= 250. */
    boolean rule52Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_53: score >= 21. */
    boolean rule53Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 21;
    }

    /** CASH_D_54: term >= 14. */
    boolean rule54Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 14;
    }

    /** CASH_D_55: priority < 18. */
    boolean rule55Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 18;
    }

    /** CASH_D_56: limitAmount >= 10000. */
    boolean rule56LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_57: attempts > 10. */
    boolean rule57Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 10;
    }

    /** CASH_D_58: feeAmount < 25000. */
    boolean rule58FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_59: ratePercent >= 12.76. */
    boolean rule59RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("12.76")) >= 0;
    }

    /** CASH_D_60: amount < 5000. */
    boolean rule60Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_D_61: score > 8. */
    boolean rule61Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 8;
    }

    /** CASH_D_62: term < 6. */
    boolean rule62Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 6;
    }

    /** CASH_D_63: priority > 40. */
    boolean rule63Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 40;
    }

    /** CASH_D_64: limitAmount < 2500. */
    boolean rule64LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_65: attempts > 14. */
    boolean rule65Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 14;
    }

    /** CASH_D_66: feeAmount > 5000. */
    boolean rule66FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_67: ratePercent >= 6.42. */
    boolean rule67RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("6.42")) >= 0;
    }

    /** CASH_D_68: amount >= 10000. */
    boolean rule68Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_69: score >= 10. */
    boolean rule69Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 10;
    }

    /** CASH_D_70: term < 34. */
    boolean rule70Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 34;
    }

    /** CASH_D_71: priority > 8. */
    boolean rule71Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 8;
    }

    /** CASH_D_72: limitAmount < 1000. */
    boolean rule72LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_73: attempts < 19. */
    boolean rule73Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 19;
    }

    /** CASH_D_74: feeAmount >= 2500. */
    boolean rule74FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_75: ratePercent >= 8.59. */
    boolean rule75RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("8.59")) >= 0;
    }

    /** CASH_D_76: amount < 1000. */
    boolean rule76Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_77: score > 9. */
    boolean rule77Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 9;
    }

    /** CASH_D_78: term >= 23. */
    boolean rule78Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 23;
    }

    /** CASH_D_79: priority < 5. */
    boolean rule79Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 5;
    }

    /** CASH_D_80: limitAmount < 1000. */
    boolean rule80LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_81: attempts < 37. */
    boolean rule81Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 37;
    }

    /** CASH_D_82: feeAmount < 250. */
    boolean rule82FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_83: ratePercent > 1.6. */
    boolean rule83RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("1.6")) > 0;
    }

    /** CASH_D_84: amount >= 10000. */
    boolean rule84Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_85: score > 10. */
    boolean rule85Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 10;
    }

    /** CASH_D_86: term > 20. */
    boolean rule86Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 20;
    }

    /** CASH_D_87: priority > 19. */
    boolean rule87Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 19;
    }

    /** CASH_D_88: limitAmount > 10000. */
    boolean rule88LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_89: attempts < 37. */
    boolean rule89Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 37;
    }

    /** CASH_D_90: feeAmount >= 10000. */
    boolean rule90FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_91: ratePercent < 16.54. */
    boolean rule91RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("16.54")) < 0;
    }

    /** CASH_D_92: amount > 1000. */
    boolean rule92Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_93: score >= 16. */
    boolean rule93Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 16;
    }

    /** CASH_D_94: term > 18. */
    boolean rule94Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 18;
    }

    /** CASH_D_95: priority >= 20. */
    boolean rule95Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 20;
    }

    /** CASH_D_96: limitAmount < 250. */
    boolean rule96LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_97: attempts >= 40. */
    boolean rule97Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 40;
    }
}

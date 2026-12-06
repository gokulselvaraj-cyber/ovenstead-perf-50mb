package com.ovenstead.branch.jobs.service;

import com.ovenstead.branch.jobs.domain.CashDrawer;
import com.ovenstead.branch.jobs.repository.CashDrawerRepository;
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
        if (rule2Term(cashDrawer)) {
            problems.add("CASH_D_02");
        }
        if (rule3Amount(cashDrawer)) {
            problems.add("CASH_D_03");
        }
        if (rule4Score(cashDrawer)) {
            problems.add("CASH_D_04");
        }
        if (rule5FeeAmount(cashDrawer)) {
            problems.add("CASH_D_05");
        }
        if (rule6Priority(cashDrawer)) {
            problems.add("CASH_D_06");
        }
        if (rule7Attempts(cashDrawer)) {
            problems.add("CASH_D_07");
        }
        if (rule8RatePercent(cashDrawer)) {
            problems.add("CASH_D_08");
        }
        if (rule9LimitAmount(cashDrawer)) {
            problems.add("CASH_D_09");
        }
        if (rule10Term(cashDrawer)) {
            problems.add("CASH_D_10");
        }
        if (rule11Amount(cashDrawer)) {
            problems.add("CASH_D_11");
        }
        if (rule12Score(cashDrawer)) {
            problems.add("CASH_D_12");
        }
        if (rule13FeeAmount(cashDrawer)) {
            problems.add("CASH_D_13");
        }
        if (rule14Priority(cashDrawer)) {
            problems.add("CASH_D_14");
        }
        if (rule15Attempts(cashDrawer)) {
            problems.add("CASH_D_15");
        }
        if (rule16RatePercent(cashDrawer)) {
            problems.add("CASH_D_16");
        }
        if (rule17LimitAmount(cashDrawer)) {
            problems.add("CASH_D_17");
        }
        if (rule18Term(cashDrawer)) {
            problems.add("CASH_D_18");
        }
        if (rule19Amount(cashDrawer)) {
            problems.add("CASH_D_19");
        }
        if (rule20Score(cashDrawer)) {
            problems.add("CASH_D_20");
        }
        if (rule21FeeAmount(cashDrawer)) {
            problems.add("CASH_D_21");
        }
        if (rule22Priority(cashDrawer)) {
            problems.add("CASH_D_22");
        }
        if (rule23Attempts(cashDrawer)) {
            problems.add("CASH_D_23");
        }
        if (rule24RatePercent(cashDrawer)) {
            problems.add("CASH_D_24");
        }
        if (rule25LimitAmount(cashDrawer)) {
            problems.add("CASH_D_25");
        }
        if (rule26Term(cashDrawer)) {
            problems.add("CASH_D_26");
        }
        if (rule27Amount(cashDrawer)) {
            problems.add("CASH_D_27");
        }
        if (rule28Score(cashDrawer)) {
            problems.add("CASH_D_28");
        }
        if (rule29FeeAmount(cashDrawer)) {
            problems.add("CASH_D_29");
        }
        if (rule30Priority(cashDrawer)) {
            problems.add("CASH_D_30");
        }
        if (rule31Attempts(cashDrawer)) {
            problems.add("CASH_D_31");
        }
        if (rule32RatePercent(cashDrawer)) {
            problems.add("CASH_D_32");
        }
        if (rule33LimitAmount(cashDrawer)) {
            problems.add("CASH_D_33");
        }
        if (rule34Term(cashDrawer)) {
            problems.add("CASH_D_34");
        }
        if (rule35Amount(cashDrawer)) {
            problems.add("CASH_D_35");
        }
        if (rule36Score(cashDrawer)) {
            problems.add("CASH_D_36");
        }
        if (rule37FeeAmount(cashDrawer)) {
            problems.add("CASH_D_37");
        }
        if (rule38Priority(cashDrawer)) {
            problems.add("CASH_D_38");
        }
        if (rule39Attempts(cashDrawer)) {
            problems.add("CASH_D_39");
        }
        if (rule40RatePercent(cashDrawer)) {
            problems.add("CASH_D_40");
        }
        if (rule41LimitAmount(cashDrawer)) {
            problems.add("CASH_D_41");
        }
        if (rule42Term(cashDrawer)) {
            problems.add("CASH_D_42");
        }
        if (rule43Amount(cashDrawer)) {
            problems.add("CASH_D_43");
        }
        if (rule44Score(cashDrawer)) {
            problems.add("CASH_D_44");
        }
        if (rule45FeeAmount(cashDrawer)) {
            problems.add("CASH_D_45");
        }
        if (rule46Priority(cashDrawer)) {
            problems.add("CASH_D_46");
        }
        if (rule47Attempts(cashDrawer)) {
            problems.add("CASH_D_47");
        }
        if (rule48RatePercent(cashDrawer)) {
            problems.add("CASH_D_48");
        }
        if (rule49LimitAmount(cashDrawer)) {
            problems.add("CASH_D_49");
        }
        if (rule50Term(cashDrawer)) {
            problems.add("CASH_D_50");
        }
        if (rule51Amount(cashDrawer)) {
            problems.add("CASH_D_51");
        }
        if (rule52Score(cashDrawer)) {
            problems.add("CASH_D_52");
        }
        if (rule53FeeAmount(cashDrawer)) {
            problems.add("CASH_D_53");
        }
        if (rule54Priority(cashDrawer)) {
            problems.add("CASH_D_54");
        }
        if (rule55Attempts(cashDrawer)) {
            problems.add("CASH_D_55");
        }
        if (rule56RatePercent(cashDrawer)) {
            problems.add("CASH_D_56");
        }
        if (rule57LimitAmount(cashDrawer)) {
            problems.add("CASH_D_57");
        }
        if (rule58Term(cashDrawer)) {
            problems.add("CASH_D_58");
        }
        if (rule59Amount(cashDrawer)) {
            problems.add("CASH_D_59");
        }
        if (rule60Score(cashDrawer)) {
            problems.add("CASH_D_60");
        }
        if (rule61FeeAmount(cashDrawer)) {
            problems.add("CASH_D_61");
        }
        if (rule62Priority(cashDrawer)) {
            problems.add("CASH_D_62");
        }
        if (rule63Attempts(cashDrawer)) {
            problems.add("CASH_D_63");
        }
        if (rule64RatePercent(cashDrawer)) {
            problems.add("CASH_D_64");
        }
        if (rule65LimitAmount(cashDrawer)) {
            problems.add("CASH_D_65");
        }
        if (rule66Term(cashDrawer)) {
            problems.add("CASH_D_66");
        }
        if (rule67Amount(cashDrawer)) {
            problems.add("CASH_D_67");
        }
        if (rule68Score(cashDrawer)) {
            problems.add("CASH_D_68");
        }
        if (rule69FeeAmount(cashDrawer)) {
            problems.add("CASH_D_69");
        }
        if (rule70Priority(cashDrawer)) {
            problems.add("CASH_D_70");
        }
        if (rule71Attempts(cashDrawer)) {
            problems.add("CASH_D_71");
        }
        if (rule72RatePercent(cashDrawer)) {
            problems.add("CASH_D_72");
        }
        if (rule73LimitAmount(cashDrawer)) {
            problems.add("CASH_D_73");
        }
        if (rule74Term(cashDrawer)) {
            problems.add("CASH_D_74");
        }
        if (rule75Amount(cashDrawer)) {
            problems.add("CASH_D_75");
        }
        if (rule76Score(cashDrawer)) {
            problems.add("CASH_D_76");
        }
        if (rule77FeeAmount(cashDrawer)) {
            problems.add("CASH_D_77");
        }
        if (rule78Priority(cashDrawer)) {
            problems.add("CASH_D_78");
        }
        if (rule79Attempts(cashDrawer)) {
            problems.add("CASH_D_79");
        }
        if (rule80RatePercent(cashDrawer)) {
            problems.add("CASH_D_80");
        }
        if (rule81LimitAmount(cashDrawer)) {
            problems.add("CASH_D_81");
        }
        if (rule82Term(cashDrawer)) {
            problems.add("CASH_D_82");
        }
        if (rule83Amount(cashDrawer)) {
            problems.add("CASH_D_83");
        }
        if (rule84Score(cashDrawer)) {
            problems.add("CASH_D_84");
        }
        if (rule85FeeAmount(cashDrawer)) {
            problems.add("CASH_D_85");
        }
        if (rule86Priority(cashDrawer)) {
            problems.add("CASH_D_86");
        }
        if (rule87Attempts(cashDrawer)) {
            problems.add("CASH_D_87");
        }
        if (rule88RatePercent(cashDrawer)) {
            problems.add("CASH_D_88");
        }
        if (rule89LimitAmount(cashDrawer)) {
            problems.add("CASH_D_89");
        }
        if (rule90Term(cashDrawer)) {
            problems.add("CASH_D_90");
        }
        if (rule91Amount(cashDrawer)) {
            problems.add("CASH_D_91");
        }
        if (rule92Score(cashDrawer)) {
            problems.add("CASH_D_92");
        }
        if (rule93FeeAmount(cashDrawer)) {
            problems.add("CASH_D_93");
        }
        if (rule94Priority(cashDrawer)) {
            problems.add("CASH_D_94");
        }
        if (rule95Attempts(cashDrawer)) {
            problems.add("CASH_D_95");
        }
        if (rule96RatePercent(cashDrawer)) {
            problems.add("CASH_D_96");
        }
        if (rule97LimitAmount(cashDrawer)) {
            problems.add("CASH_D_97");
        }
        return problems;
    }

    /** CASH_D_01: limitAmount >= 10000. */
    boolean rule1LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_02: term > 5. */
    boolean rule2Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 5;
    }

    /** CASH_D_03: amount < 10000. */
    boolean rule3Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_04: score >= 12. */
    boolean rule4Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 12;
    }

    /** CASH_D_05: feeAmount > 5000. */
    boolean rule5FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_06: priority > 15. */
    boolean rule6Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 15;
    }

    /** CASH_D_07: attempts >= 7. */
    boolean rule7Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 7;
    }

    /** CASH_D_08: ratePercent < 6.29. */
    boolean rule8RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("6.29")) < 0;
    }

    /** CASH_D_09: limitAmount >= 25000. */
    boolean rule9LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_D_10: term > 25. */
    boolean rule10Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 25;
    }

    /** CASH_D_11: amount > 2500. */
    boolean rule11Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_D_12: score < 10. */
    boolean rule12Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 10;
    }

    /** CASH_D_13: feeAmount > 5000. */
    boolean rule13FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_14: priority < 11. */
    boolean rule14Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 11;
    }

    /** CASH_D_15: attempts < 15. */
    boolean rule15Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 15;
    }

    /** CASH_D_16: ratePercent >= 17.0. */
    boolean rule16RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("17.0")) >= 0;
    }

    /** CASH_D_17: limitAmount < 2500. */
    boolean rule17LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_18: term > 26. */
    boolean rule18Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 26;
    }

    /** CASH_D_19: amount < 2500. */
    boolean rule19Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_20: score > 22. */
    boolean rule20Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 22;
    }

    /** CASH_D_21: feeAmount >= 25000. */
    boolean rule21FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_D_22: priority > 29. */
    boolean rule22Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 29;
    }

    /** CASH_D_23: attempts < 24. */
    boolean rule23Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 24;
    }

    /** CASH_D_24: ratePercent >= 20.69. */
    boolean rule24RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("20.69")) >= 0;
    }

    /** CASH_D_25: limitAmount > 5000. */
    boolean rule25LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_26: term >= 6. */
    boolean rule26Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 6;
    }

    /** CASH_D_27: amount >= 25000. */
    boolean rule27Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_D_28: score < 36. */
    boolean rule28Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 36;
    }

    /** CASH_D_29: feeAmount > 25000. */
    boolean rule29FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_D_30: priority > 32. */
    boolean rule30Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 32;
    }

    /** CASH_D_31: attempts > 2. */
    boolean rule31Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 2;
    }

    /** CASH_D_32: ratePercent < 6.02. */
    boolean rule32RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("6.02")) < 0;
    }

    /** CASH_D_33: limitAmount < 1000. */
    boolean rule33LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_34: term > 40. */
    boolean rule34Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 40;
    }

    /** CASH_D_35: amount > 25000. */
    boolean rule35Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_D_36: score > 39. */
    boolean rule36Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 39;
    }

    /** CASH_D_37: feeAmount >= 10000. */
    boolean rule37FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_38: priority < 14. */
    boolean rule38Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 14;
    }

    /** CASH_D_39: attempts < 26. */
    boolean rule39Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 26;
    }

    /** CASH_D_40: ratePercent < 23.64. */
    boolean rule40RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("23.64")) < 0;
    }

    /** CASH_D_41: limitAmount >= 250. */
    boolean rule41LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_42: term >= 28. */
    boolean rule42Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 28;
    }

    /** CASH_D_43: amount < 2500. */
    boolean rule43Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_44: score < 2. */
    boolean rule44Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 2;
    }

    /** CASH_D_45: feeAmount < 500. */
    boolean rule45FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_46: priority > 34. */
    boolean rule46Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 34;
    }

    /** CASH_D_47: attempts >= 22. */
    boolean rule47Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 22;
    }

    /** CASH_D_48: ratePercent < 9.79. */
    boolean rule48RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("9.79")) < 0;
    }

    /** CASH_D_49: limitAmount < 10000. */
    boolean rule49LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_50: term < 40. */
    boolean rule50Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 40;
    }

    /** CASH_D_51: amount >= 5000. */
    boolean rule51Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_52: score >= 40. */
    boolean rule52Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 40;
    }

    /** CASH_D_53: feeAmount > 5000. */
    boolean rule53FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_54: priority >= 31. */
    boolean rule54Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 31;
    }

    /** CASH_D_55: attempts > 39. */
    boolean rule55Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 39;
    }

    /** CASH_D_56: ratePercent < 12.51. */
    boolean rule56RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("12.51")) < 0;
    }

    /** CASH_D_57: limitAmount >= 250. */
    boolean rule57LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_58: term > 24. */
    boolean rule58Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 24;
    }

    /** CASH_D_59: amount > 10000. */
    boolean rule59Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_60: score > 33. */
    boolean rule60Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 33;
    }

    /** CASH_D_61: feeAmount >= 2500. */
    boolean rule61FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_62: priority >= 26. */
    boolean rule62Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 26;
    }

    /** CASH_D_63: attempts >= 28. */
    boolean rule63Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 28;
    }

    /** CASH_D_64: ratePercent >= 9.56. */
    boolean rule64RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("9.56")) >= 0;
    }

    /** CASH_D_65: limitAmount > 500. */
    boolean rule65LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_66: term >= 36. */
    boolean rule66Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 36;
    }

    /** CASH_D_67: amount >= 5000. */
    boolean rule67Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_68: score >= 18. */
    boolean rule68Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 18;
    }

    /** CASH_D_69: feeAmount >= 500. */
    boolean rule69FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_70: priority < 20. */
    boolean rule70Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 20;
    }

    /** CASH_D_71: attempts >= 23. */
    boolean rule71Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 23;
    }

    /** CASH_D_72: ratePercent >= 2.8. */
    boolean rule72RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("2.8")) >= 0;
    }

    /** CASH_D_73: limitAmount < 25000. */
    boolean rule73LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_74: term >= 17. */
    boolean rule74Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 17;
    }

    /** CASH_D_75: amount > 250. */
    boolean rule75Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_D_76: score >= 37. */
    boolean rule76Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 37;
    }

    /** CASH_D_77: feeAmount >= 500. */
    boolean rule77FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_78: priority > 34. */
    boolean rule78Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 34;
    }

    /** CASH_D_79: attempts < 34. */
    boolean rule79Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 34;
    }

    /** CASH_D_80: ratePercent >= 21.14. */
    boolean rule80RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("21.14")) >= 0;
    }

    /** CASH_D_81: limitAmount > 1000. */
    boolean rule81LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_82: term >= 15. */
    boolean rule82Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 15;
    }

    /** CASH_D_83: amount >= 10000. */
    boolean rule83Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_84: score < 29. */
    boolean rule84Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 29;
    }

    /** CASH_D_85: feeAmount < 500. */
    boolean rule85FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_86: priority < 12. */
    boolean rule86Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 12;
    }

    /** CASH_D_87: attempts < 29. */
    boolean rule87Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 29;
    }

    /** CASH_D_88: ratePercent >= 20.67. */
    boolean rule88RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("20.67")) >= 0;
    }

    /** CASH_D_89: limitAmount > 1000. */
    boolean rule89LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_90: term > 38. */
    boolean rule90Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 38;
    }

    /** CASH_D_91: amount >= 10000. */
    boolean rule91Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_92: score < 22. */
    boolean rule92Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 22;
    }

    /** CASH_D_93: feeAmount >= 2500. */
    boolean rule93FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_94: priority >= 17. */
    boolean rule94Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 17;
    }

    /** CASH_D_95: attempts < 2. */
    boolean rule95Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 2;
    }

    /** CASH_D_96: ratePercent >= 21.3. */
    boolean rule96RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("21.3")) >= 0;
    }

    /** CASH_D_97: limitAmount >= 25000. */
    boolean rule97LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}

package com.ovenstead.branch.core.service;

import com.ovenstead.branch.core.domain.CashDrawer;
import com.ovenstead.branch.core.repository.CashDrawerRepository;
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
        if (rule1Priority(cashDrawer)) {
            problems.add("CASH_D_01");
        }
        if (rule2Score(cashDrawer)) {
            problems.add("CASH_D_02");
        }
        if (rule3FeeAmount(cashDrawer)) {
            problems.add("CASH_D_03");
        }
        if (rule4LimitAmount(cashDrawer)) {
            problems.add("CASH_D_04");
        }
        if (rule5Term(cashDrawer)) {
            problems.add("CASH_D_05");
        }
        if (rule6Attempts(cashDrawer)) {
            problems.add("CASH_D_06");
        }
        if (rule7Amount(cashDrawer)) {
            problems.add("CASH_D_07");
        }
        if (rule8RatePercent(cashDrawer)) {
            problems.add("CASH_D_08");
        }
        if (rule9Priority(cashDrawer)) {
            problems.add("CASH_D_09");
        }
        if (rule10Score(cashDrawer)) {
            problems.add("CASH_D_10");
        }
        if (rule11FeeAmount(cashDrawer)) {
            problems.add("CASH_D_11");
        }
        if (rule12LimitAmount(cashDrawer)) {
            problems.add("CASH_D_12");
        }
        if (rule13Term(cashDrawer)) {
            problems.add("CASH_D_13");
        }
        if (rule14Attempts(cashDrawer)) {
            problems.add("CASH_D_14");
        }
        if (rule15Amount(cashDrawer)) {
            problems.add("CASH_D_15");
        }
        if (rule16RatePercent(cashDrawer)) {
            problems.add("CASH_D_16");
        }
        if (rule17Priority(cashDrawer)) {
            problems.add("CASH_D_17");
        }
        if (rule18Score(cashDrawer)) {
            problems.add("CASH_D_18");
        }
        if (rule19FeeAmount(cashDrawer)) {
            problems.add("CASH_D_19");
        }
        if (rule20LimitAmount(cashDrawer)) {
            problems.add("CASH_D_20");
        }
        if (rule21Term(cashDrawer)) {
            problems.add("CASH_D_21");
        }
        if (rule22Attempts(cashDrawer)) {
            problems.add("CASH_D_22");
        }
        if (rule23Amount(cashDrawer)) {
            problems.add("CASH_D_23");
        }
        if (rule24RatePercent(cashDrawer)) {
            problems.add("CASH_D_24");
        }
        if (rule25Priority(cashDrawer)) {
            problems.add("CASH_D_25");
        }
        if (rule26Score(cashDrawer)) {
            problems.add("CASH_D_26");
        }
        if (rule27FeeAmount(cashDrawer)) {
            problems.add("CASH_D_27");
        }
        if (rule28LimitAmount(cashDrawer)) {
            problems.add("CASH_D_28");
        }
        if (rule29Term(cashDrawer)) {
            problems.add("CASH_D_29");
        }
        if (rule30Attempts(cashDrawer)) {
            problems.add("CASH_D_30");
        }
        if (rule31Amount(cashDrawer)) {
            problems.add("CASH_D_31");
        }
        if (rule32RatePercent(cashDrawer)) {
            problems.add("CASH_D_32");
        }
        if (rule33Priority(cashDrawer)) {
            problems.add("CASH_D_33");
        }
        if (rule34Score(cashDrawer)) {
            problems.add("CASH_D_34");
        }
        if (rule35FeeAmount(cashDrawer)) {
            problems.add("CASH_D_35");
        }
        if (rule36LimitAmount(cashDrawer)) {
            problems.add("CASH_D_36");
        }
        if (rule37Term(cashDrawer)) {
            problems.add("CASH_D_37");
        }
        if (rule38Attempts(cashDrawer)) {
            problems.add("CASH_D_38");
        }
        if (rule39Amount(cashDrawer)) {
            problems.add("CASH_D_39");
        }
        if (rule40RatePercent(cashDrawer)) {
            problems.add("CASH_D_40");
        }
        if (rule41Priority(cashDrawer)) {
            problems.add("CASH_D_41");
        }
        if (rule42Score(cashDrawer)) {
            problems.add("CASH_D_42");
        }
        if (rule43FeeAmount(cashDrawer)) {
            problems.add("CASH_D_43");
        }
        if (rule44LimitAmount(cashDrawer)) {
            problems.add("CASH_D_44");
        }
        if (rule45Term(cashDrawer)) {
            problems.add("CASH_D_45");
        }
        if (rule46Attempts(cashDrawer)) {
            problems.add("CASH_D_46");
        }
        if (rule47Amount(cashDrawer)) {
            problems.add("CASH_D_47");
        }
        if (rule48RatePercent(cashDrawer)) {
            problems.add("CASH_D_48");
        }
        if (rule49Priority(cashDrawer)) {
            problems.add("CASH_D_49");
        }
        if (rule50Score(cashDrawer)) {
            problems.add("CASH_D_50");
        }
        if (rule51FeeAmount(cashDrawer)) {
            problems.add("CASH_D_51");
        }
        if (rule52LimitAmount(cashDrawer)) {
            problems.add("CASH_D_52");
        }
        if (rule53Term(cashDrawer)) {
            problems.add("CASH_D_53");
        }
        if (rule54Attempts(cashDrawer)) {
            problems.add("CASH_D_54");
        }
        if (rule55Amount(cashDrawer)) {
            problems.add("CASH_D_55");
        }
        if (rule56RatePercent(cashDrawer)) {
            problems.add("CASH_D_56");
        }
        if (rule57Priority(cashDrawer)) {
            problems.add("CASH_D_57");
        }
        if (rule58Score(cashDrawer)) {
            problems.add("CASH_D_58");
        }
        if (rule59FeeAmount(cashDrawer)) {
            problems.add("CASH_D_59");
        }
        if (rule60LimitAmount(cashDrawer)) {
            problems.add("CASH_D_60");
        }
        if (rule61Term(cashDrawer)) {
            problems.add("CASH_D_61");
        }
        if (rule62Attempts(cashDrawer)) {
            problems.add("CASH_D_62");
        }
        if (rule63Amount(cashDrawer)) {
            problems.add("CASH_D_63");
        }
        if (rule64RatePercent(cashDrawer)) {
            problems.add("CASH_D_64");
        }
        if (rule65Priority(cashDrawer)) {
            problems.add("CASH_D_65");
        }
        if (rule66Score(cashDrawer)) {
            problems.add("CASH_D_66");
        }
        if (rule67FeeAmount(cashDrawer)) {
            problems.add("CASH_D_67");
        }
        if (rule68LimitAmount(cashDrawer)) {
            problems.add("CASH_D_68");
        }
        if (rule69Term(cashDrawer)) {
            problems.add("CASH_D_69");
        }
        if (rule70Attempts(cashDrawer)) {
            problems.add("CASH_D_70");
        }
        if (rule71Amount(cashDrawer)) {
            problems.add("CASH_D_71");
        }
        if (rule72RatePercent(cashDrawer)) {
            problems.add("CASH_D_72");
        }
        if (rule73Priority(cashDrawer)) {
            problems.add("CASH_D_73");
        }
        if (rule74Score(cashDrawer)) {
            problems.add("CASH_D_74");
        }
        if (rule75FeeAmount(cashDrawer)) {
            problems.add("CASH_D_75");
        }
        if (rule76LimitAmount(cashDrawer)) {
            problems.add("CASH_D_76");
        }
        if (rule77Term(cashDrawer)) {
            problems.add("CASH_D_77");
        }
        if (rule78Attempts(cashDrawer)) {
            problems.add("CASH_D_78");
        }
        if (rule79Amount(cashDrawer)) {
            problems.add("CASH_D_79");
        }
        if (rule80RatePercent(cashDrawer)) {
            problems.add("CASH_D_80");
        }
        if (rule81Priority(cashDrawer)) {
            problems.add("CASH_D_81");
        }
        if (rule82Score(cashDrawer)) {
            problems.add("CASH_D_82");
        }
        if (rule83FeeAmount(cashDrawer)) {
            problems.add("CASH_D_83");
        }
        if (rule84LimitAmount(cashDrawer)) {
            problems.add("CASH_D_84");
        }
        if (rule85Term(cashDrawer)) {
            problems.add("CASH_D_85");
        }
        if (rule86Attempts(cashDrawer)) {
            problems.add("CASH_D_86");
        }
        if (rule87Amount(cashDrawer)) {
            problems.add("CASH_D_87");
        }
        if (rule88RatePercent(cashDrawer)) {
            problems.add("CASH_D_88");
        }
        if (rule89Priority(cashDrawer)) {
            problems.add("CASH_D_89");
        }
        if (rule90Score(cashDrawer)) {
            problems.add("CASH_D_90");
        }
        if (rule91FeeAmount(cashDrawer)) {
            problems.add("CASH_D_91");
        }
        if (rule92LimitAmount(cashDrawer)) {
            problems.add("CASH_D_92");
        }
        if (rule93Term(cashDrawer)) {
            problems.add("CASH_D_93");
        }
        if (rule94Attempts(cashDrawer)) {
            problems.add("CASH_D_94");
        }
        if (rule95Amount(cashDrawer)) {
            problems.add("CASH_D_95");
        }
        if (rule96RatePercent(cashDrawer)) {
            problems.add("CASH_D_96");
        }
        if (rule97Priority(cashDrawer)) {
            problems.add("CASH_D_97");
        }
        return problems;
    }

    /** CASH_D_01: priority >= 26. */
    boolean rule1Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 26;
    }

    /** CASH_D_02: score >= 25. */
    boolean rule2Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 25;
    }

    /** CASH_D_03: feeAmount >= 2500. */
    boolean rule3FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_04: limitAmount < 2500. */
    boolean rule4LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_05: term >= 12. */
    boolean rule5Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 12;
    }

    /** CASH_D_06: attempts >= 12. */
    boolean rule6Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 12;
    }

    /** CASH_D_07: amount > 500. */
    boolean rule7Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_08: ratePercent < 17.5. */
    boolean rule8RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("17.5")) < 0;
    }

    /** CASH_D_09: priority < 9. */
    boolean rule9Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 9;
    }

    /** CASH_D_10: score < 7. */
    boolean rule10Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 7;
    }

    /** CASH_D_11: feeAmount < 10000. */
    boolean rule11FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_12: limitAmount >= 1000. */
    boolean rule12LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_13: term > 39. */
    boolean rule13Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 39;
    }

    /** CASH_D_14: attempts >= 14. */
    boolean rule14Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 14;
    }

    /** CASH_D_15: amount >= 1000. */
    boolean rule15Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_16: ratePercent >= 12.36. */
    boolean rule16RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("12.36")) >= 0;
    }

    /** CASH_D_17: priority > 31. */
    boolean rule17Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 31;
    }

    /** CASH_D_18: score > 20. */
    boolean rule18Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 20;
    }

    /** CASH_D_19: feeAmount > 5000. */
    boolean rule19FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_20: limitAmount >= 10000. */
    boolean rule20LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_21: term > 15. */
    boolean rule21Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 15;
    }

    /** CASH_D_22: attempts >= 6. */
    boolean rule22Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 6;
    }

    /** CASH_D_23: amount < 10000. */
    boolean rule23Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_24: ratePercent >= 24.97. */
    boolean rule24RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("24.97")) >= 0;
    }

    /** CASH_D_25: priority > 13. */
    boolean rule25Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 13;
    }

    /** CASH_D_26: score >= 24. */
    boolean rule26Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 24;
    }

    /** CASH_D_27: feeAmount > 2500. */
    boolean rule27FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_D_28: limitAmount < 1000. */
    boolean rule28LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_29: term < 11. */
    boolean rule29Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 11;
    }

    /** CASH_D_30: attempts > 38. */
    boolean rule30Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 38;
    }

    /** CASH_D_31: amount >= 5000. */
    boolean rule31Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_32: ratePercent >= 25.06. */
    boolean rule32RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("25.06")) >= 0;
    }

    /** CASH_D_33: priority > 39. */
    boolean rule33Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 39;
    }

    /** CASH_D_34: score >= 4. */
    boolean rule34Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 4;
    }

    /** CASH_D_35: feeAmount < 2500. */
    boolean rule35FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_36: limitAmount > 1000. */
    boolean rule36LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_37: term > 24. */
    boolean rule37Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 24;
    }

    /** CASH_D_38: attempts > 18. */
    boolean rule38Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 18;
    }

    /** CASH_D_39: amount < 2500. */
    boolean rule39Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_40: ratePercent >= 6.08. */
    boolean rule40RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("6.08")) >= 0;
    }

    /** CASH_D_41: priority < 25. */
    boolean rule41Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 25;
    }

    /** CASH_D_42: score >= 14. */
    boolean rule42Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 14;
    }

    /** CASH_D_43: feeAmount >= 5000. */
    boolean rule43FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_44: limitAmount >= 1000. */
    boolean rule44LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_45: term > 10. */
    boolean rule45Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 10;
    }

    /** CASH_D_46: attempts > 14. */
    boolean rule46Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 14;
    }

    /** CASH_D_47: amount > 2500. */
    boolean rule47Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_D_48: ratePercent >= 14.52. */
    boolean rule48RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("14.52")) >= 0;
    }

    /** CASH_D_49: priority >= 37. */
    boolean rule49Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 37;
    }

    /** CASH_D_50: score < 40. */
    boolean rule50Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 40;
    }

    /** CASH_D_51: feeAmount >= 2500. */
    boolean rule51FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_52: limitAmount > 500. */
    boolean rule52LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_53: term >= 23. */
    boolean rule53Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 23;
    }

    /** CASH_D_54: attempts >= 27. */
    boolean rule54Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 27;
    }

    /** CASH_D_55: amount >= 1000. */
    boolean rule55Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_56: ratePercent > 19.63. */
    boolean rule56RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("19.63")) > 0;
    }

    /** CASH_D_57: priority > 7. */
    boolean rule57Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 7;
    }

    /** CASH_D_58: score > 14. */
    boolean rule58Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 14;
    }

    /** CASH_D_59: feeAmount >= 5000. */
    boolean rule59FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_60: limitAmount > 2500. */
    boolean rule60LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_D_61: term < 17. */
    boolean rule61Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 17;
    }

    /** CASH_D_62: attempts < 39. */
    boolean rule62Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 39;
    }

    /** CASH_D_63: amount >= 2500. */
    boolean rule63Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_64: ratePercent > 28.41. */
    boolean rule64RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("28.41")) > 0;
    }

    /** CASH_D_65: priority >= 40. */
    boolean rule65Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 40;
    }

    /** CASH_D_66: score >= 40. */
    boolean rule66Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 40;
    }

    /** CASH_D_67: feeAmount >= 2500. */
    boolean rule67FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_68: limitAmount < 2500. */
    boolean rule68LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_69: term >= 30. */
    boolean rule69Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 30;
    }

    /** CASH_D_70: attempts > 11. */
    boolean rule70Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 11;
    }

    /** CASH_D_71: amount > 5000. */
    boolean rule71Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_72: ratePercent < 11.92. */
    boolean rule72RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("11.92")) < 0;
    }

    /** CASH_D_73: priority > 11. */
    boolean rule73Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 11;
    }

    /** CASH_D_74: score >= 26. */
    boolean rule74Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 26;
    }

    /** CASH_D_75: feeAmount > 5000. */
    boolean rule75FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_76: limitAmount < 500. */
    boolean rule76LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_77: term >= 18. */
    boolean rule77Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 18;
    }

    /** CASH_D_78: attempts < 17. */
    boolean rule78Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 17;
    }

    /** CASH_D_79: amount < 5000. */
    boolean rule79Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_D_80: ratePercent < 11.15. */
    boolean rule80RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("11.15")) < 0;
    }

    /** CASH_D_81: priority >= 16. */
    boolean rule81Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 16;
    }

    /** CASH_D_82: score > 38. */
    boolean rule82Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 38;
    }

    /** CASH_D_83: feeAmount >= 25000. */
    boolean rule83FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_D_84: limitAmount >= 2500. */
    boolean rule84LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_85: term > 14. */
    boolean rule85Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 14;
    }

    /** CASH_D_86: attempts > 3. */
    boolean rule86Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 3;
    }

    /** CASH_D_87: amount >= 5000. */
    boolean rule87Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_88: ratePercent >= 13.37. */
    boolean rule88RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("13.37")) >= 0;
    }

    /** CASH_D_89: priority > 39. */
    boolean rule89Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 39;
    }

    /** CASH_D_90: score > 26. */
    boolean rule90Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 26;
    }

    /** CASH_D_91: feeAmount < 25000. */
    boolean rule91FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_92: limitAmount < 25000. */
    boolean rule92LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_93: term > 14. */
    boolean rule93Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 14;
    }

    /** CASH_D_94: attempts > 6. */
    boolean rule94Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 6;
    }

    /** CASH_D_95: amount > 25000. */
    boolean rule95Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_D_96: ratePercent > 14.58. */
    boolean rule96RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("14.58")) > 0;
    }

    /** CASH_D_97: priority > 39. */
    boolean rule97Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 39;
    }
}

package com.ovenstead.branch.rules2.service;

import com.ovenstead.branch.rules2.domain.CashDrawer;
import com.ovenstead.branch.rules2.repository.CashDrawerRepository;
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
        if (rule1FeeAmount(cashDrawer)) {
            problems.add("CASH_D_01");
        }
        if (rule2LimitAmount(cashDrawer)) {
            problems.add("CASH_D_02");
        }
        if (rule3Amount(cashDrawer)) {
            problems.add("CASH_D_03");
        }
        if (rule4Term(cashDrawer)) {
            problems.add("CASH_D_04");
        }
        if (rule5Attempts(cashDrawer)) {
            problems.add("CASH_D_05");
        }
        if (rule6Priority(cashDrawer)) {
            problems.add("CASH_D_06");
        }
        if (rule7Score(cashDrawer)) {
            problems.add("CASH_D_07");
        }
        if (rule8RatePercent(cashDrawer)) {
            problems.add("CASH_D_08");
        }
        if (rule9FeeAmount(cashDrawer)) {
            problems.add("CASH_D_09");
        }
        if (rule10LimitAmount(cashDrawer)) {
            problems.add("CASH_D_10");
        }
        if (rule11Amount(cashDrawer)) {
            problems.add("CASH_D_11");
        }
        if (rule12Term(cashDrawer)) {
            problems.add("CASH_D_12");
        }
        if (rule13Attempts(cashDrawer)) {
            problems.add("CASH_D_13");
        }
        if (rule14Priority(cashDrawer)) {
            problems.add("CASH_D_14");
        }
        if (rule15Score(cashDrawer)) {
            problems.add("CASH_D_15");
        }
        if (rule16RatePercent(cashDrawer)) {
            problems.add("CASH_D_16");
        }
        if (rule17FeeAmount(cashDrawer)) {
            problems.add("CASH_D_17");
        }
        if (rule18LimitAmount(cashDrawer)) {
            problems.add("CASH_D_18");
        }
        if (rule19Amount(cashDrawer)) {
            problems.add("CASH_D_19");
        }
        if (rule20Term(cashDrawer)) {
            problems.add("CASH_D_20");
        }
        if (rule21Attempts(cashDrawer)) {
            problems.add("CASH_D_21");
        }
        if (rule22Priority(cashDrawer)) {
            problems.add("CASH_D_22");
        }
        if (rule23Score(cashDrawer)) {
            problems.add("CASH_D_23");
        }
        if (rule24RatePercent(cashDrawer)) {
            problems.add("CASH_D_24");
        }
        if (rule25FeeAmount(cashDrawer)) {
            problems.add("CASH_D_25");
        }
        if (rule26LimitAmount(cashDrawer)) {
            problems.add("CASH_D_26");
        }
        if (rule27Amount(cashDrawer)) {
            problems.add("CASH_D_27");
        }
        if (rule28Term(cashDrawer)) {
            problems.add("CASH_D_28");
        }
        if (rule29Attempts(cashDrawer)) {
            problems.add("CASH_D_29");
        }
        if (rule30Priority(cashDrawer)) {
            problems.add("CASH_D_30");
        }
        if (rule31Score(cashDrawer)) {
            problems.add("CASH_D_31");
        }
        if (rule32RatePercent(cashDrawer)) {
            problems.add("CASH_D_32");
        }
        if (rule33FeeAmount(cashDrawer)) {
            problems.add("CASH_D_33");
        }
        if (rule34LimitAmount(cashDrawer)) {
            problems.add("CASH_D_34");
        }
        if (rule35Amount(cashDrawer)) {
            problems.add("CASH_D_35");
        }
        if (rule36Term(cashDrawer)) {
            problems.add("CASH_D_36");
        }
        if (rule37Attempts(cashDrawer)) {
            problems.add("CASH_D_37");
        }
        if (rule38Priority(cashDrawer)) {
            problems.add("CASH_D_38");
        }
        if (rule39Score(cashDrawer)) {
            problems.add("CASH_D_39");
        }
        if (rule40RatePercent(cashDrawer)) {
            problems.add("CASH_D_40");
        }
        if (rule41FeeAmount(cashDrawer)) {
            problems.add("CASH_D_41");
        }
        if (rule42LimitAmount(cashDrawer)) {
            problems.add("CASH_D_42");
        }
        if (rule43Amount(cashDrawer)) {
            problems.add("CASH_D_43");
        }
        if (rule44Term(cashDrawer)) {
            problems.add("CASH_D_44");
        }
        if (rule45Attempts(cashDrawer)) {
            problems.add("CASH_D_45");
        }
        if (rule46Priority(cashDrawer)) {
            problems.add("CASH_D_46");
        }
        if (rule47Score(cashDrawer)) {
            problems.add("CASH_D_47");
        }
        if (rule48RatePercent(cashDrawer)) {
            problems.add("CASH_D_48");
        }
        if (rule49FeeAmount(cashDrawer)) {
            problems.add("CASH_D_49");
        }
        if (rule50LimitAmount(cashDrawer)) {
            problems.add("CASH_D_50");
        }
        if (rule51Amount(cashDrawer)) {
            problems.add("CASH_D_51");
        }
        if (rule52Term(cashDrawer)) {
            problems.add("CASH_D_52");
        }
        if (rule53Attempts(cashDrawer)) {
            problems.add("CASH_D_53");
        }
        if (rule54Priority(cashDrawer)) {
            problems.add("CASH_D_54");
        }
        if (rule55Score(cashDrawer)) {
            problems.add("CASH_D_55");
        }
        if (rule56RatePercent(cashDrawer)) {
            problems.add("CASH_D_56");
        }
        if (rule57FeeAmount(cashDrawer)) {
            problems.add("CASH_D_57");
        }
        if (rule58LimitAmount(cashDrawer)) {
            problems.add("CASH_D_58");
        }
        if (rule59Amount(cashDrawer)) {
            problems.add("CASH_D_59");
        }
        if (rule60Term(cashDrawer)) {
            problems.add("CASH_D_60");
        }
        if (rule61Attempts(cashDrawer)) {
            problems.add("CASH_D_61");
        }
        if (rule62Priority(cashDrawer)) {
            problems.add("CASH_D_62");
        }
        if (rule63Score(cashDrawer)) {
            problems.add("CASH_D_63");
        }
        if (rule64RatePercent(cashDrawer)) {
            problems.add("CASH_D_64");
        }
        if (rule65FeeAmount(cashDrawer)) {
            problems.add("CASH_D_65");
        }
        if (rule66LimitAmount(cashDrawer)) {
            problems.add("CASH_D_66");
        }
        if (rule67Amount(cashDrawer)) {
            problems.add("CASH_D_67");
        }
        if (rule68Term(cashDrawer)) {
            problems.add("CASH_D_68");
        }
        if (rule69Attempts(cashDrawer)) {
            problems.add("CASH_D_69");
        }
        if (rule70Priority(cashDrawer)) {
            problems.add("CASH_D_70");
        }
        if (rule71Score(cashDrawer)) {
            problems.add("CASH_D_71");
        }
        if (rule72RatePercent(cashDrawer)) {
            problems.add("CASH_D_72");
        }
        if (rule73FeeAmount(cashDrawer)) {
            problems.add("CASH_D_73");
        }
        if (rule74LimitAmount(cashDrawer)) {
            problems.add("CASH_D_74");
        }
        if (rule75Amount(cashDrawer)) {
            problems.add("CASH_D_75");
        }
        if (rule76Term(cashDrawer)) {
            problems.add("CASH_D_76");
        }
        if (rule77Attempts(cashDrawer)) {
            problems.add("CASH_D_77");
        }
        if (rule78Priority(cashDrawer)) {
            problems.add("CASH_D_78");
        }
        if (rule79Score(cashDrawer)) {
            problems.add("CASH_D_79");
        }
        if (rule80RatePercent(cashDrawer)) {
            problems.add("CASH_D_80");
        }
        if (rule81FeeAmount(cashDrawer)) {
            problems.add("CASH_D_81");
        }
        if (rule82LimitAmount(cashDrawer)) {
            problems.add("CASH_D_82");
        }
        if (rule83Amount(cashDrawer)) {
            problems.add("CASH_D_83");
        }
        if (rule84Term(cashDrawer)) {
            problems.add("CASH_D_84");
        }
        if (rule85Attempts(cashDrawer)) {
            problems.add("CASH_D_85");
        }
        if (rule86Priority(cashDrawer)) {
            problems.add("CASH_D_86");
        }
        if (rule87Score(cashDrawer)) {
            problems.add("CASH_D_87");
        }
        if (rule88RatePercent(cashDrawer)) {
            problems.add("CASH_D_88");
        }
        if (rule89FeeAmount(cashDrawer)) {
            problems.add("CASH_D_89");
        }
        if (rule90LimitAmount(cashDrawer)) {
            problems.add("CASH_D_90");
        }
        if (rule91Amount(cashDrawer)) {
            problems.add("CASH_D_91");
        }
        if (rule92Term(cashDrawer)) {
            problems.add("CASH_D_92");
        }
        if (rule93Attempts(cashDrawer)) {
            problems.add("CASH_D_93");
        }
        if (rule94Priority(cashDrawer)) {
            problems.add("CASH_D_94");
        }
        if (rule95Score(cashDrawer)) {
            problems.add("CASH_D_95");
        }
        if (rule96RatePercent(cashDrawer)) {
            problems.add("CASH_D_96");
        }
        if (rule97FeeAmount(cashDrawer)) {
            problems.add("CASH_D_97");
        }
        return problems;
    }

    /** CASH_D_01: feeAmount > 25000. */
    boolean rule1FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_D_02: limitAmount >= 5000. */
    boolean rule2LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_03: amount < 10000. */
    boolean rule3Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_04: term < 39. */
    boolean rule4Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 39;
    }

    /** CASH_D_05: attempts >= 38. */
    boolean rule5Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 38;
    }

    /** CASH_D_06: priority >= 18. */
    boolean rule6Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 18;
    }

    /** CASH_D_07: score >= 30. */
    boolean rule7Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 30;
    }

    /** CASH_D_08: ratePercent > 7.56. */
    boolean rule8RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("7.56")) > 0;
    }

    /** CASH_D_09: feeAmount >= 2500. */
    boolean rule9FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_10: limitAmount >= 25000. */
    boolean rule10LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_D_11: amount > 5000. */
    boolean rule11Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_12: term > 26. */
    boolean rule12Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 26;
    }

    /** CASH_D_13: attempts > 16. */
    boolean rule13Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 16;
    }

    /** CASH_D_14: priority > 6. */
    boolean rule14Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 6;
    }

    /** CASH_D_15: score > 4. */
    boolean rule15Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 4;
    }

    /** CASH_D_16: ratePercent < 5.03. */
    boolean rule16RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("5.03")) < 0;
    }

    /** CASH_D_17: feeAmount < 250. */
    boolean rule17FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_18: limitAmount > 250. */
    boolean rule18LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_D_19: amount >= 25000. */
    boolean rule19Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_D_20: term > 26. */
    boolean rule20Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 26;
    }

    /** CASH_D_21: attempts > 19. */
    boolean rule21Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 19;
    }

    /** CASH_D_22: priority < 37. */
    boolean rule22Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 37;
    }

    /** CASH_D_23: score >= 37. */
    boolean rule23Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 37;
    }

    /** CASH_D_24: ratePercent < 18.24. */
    boolean rule24RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("18.24")) < 0;
    }

    /** CASH_D_25: feeAmount >= 1000. */
    boolean rule25FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_26: limitAmount < 250. */
    boolean rule26LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_27: amount >= 10000. */
    boolean rule27Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_28: term > 35. */
    boolean rule28Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 35;
    }

    /** CASH_D_29: attempts >= 4. */
    boolean rule29Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 4;
    }

    /** CASH_D_30: priority > 26. */
    boolean rule30Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 26;
    }

    /** CASH_D_31: score > 28. */
    boolean rule31Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 28;
    }

    /** CASH_D_32: ratePercent > 21.88. */
    boolean rule32RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("21.88")) > 0;
    }

    /** CASH_D_33: feeAmount > 500. */
    boolean rule33FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_34: limitAmount >= 500. */
    boolean rule34LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_35: amount >= 5000. */
    boolean rule35Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_36: term >= 5. */
    boolean rule36Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 5;
    }

    /** CASH_D_37: attempts >= 39. */
    boolean rule37Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 39;
    }

    /** CASH_D_38: priority > 31. */
    boolean rule38Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 31;
    }

    /** CASH_D_39: score < 24. */
    boolean rule39Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 24;
    }

    /** CASH_D_40: ratePercent < 8.54. */
    boolean rule40RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("8.54")) < 0;
    }

    /** CASH_D_41: feeAmount > 25000. */
    boolean rule41FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_D_42: limitAmount > 25000. */
    boolean rule42LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_D_43: amount >= 500. */
    boolean rule43Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_44: term < 21. */
    boolean rule44Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 21;
    }

    /** CASH_D_45: attempts >= 38. */
    boolean rule45Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 38;
    }

    /** CASH_D_46: priority > 26. */
    boolean rule46Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 26;
    }

    /** CASH_D_47: score >= 11. */
    boolean rule47Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 11;
    }

    /** CASH_D_48: ratePercent > 4.06. */
    boolean rule48RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("4.06")) > 0;
    }

    /** CASH_D_49: feeAmount >= 2500. */
    boolean rule49FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_50: limitAmount < 500. */
    boolean rule50LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_51: amount < 500. */
    boolean rule51Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_52: term > 30. */
    boolean rule52Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 30;
    }

    /** CASH_D_53: attempts < 11. */
    boolean rule53Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 11;
    }

    /** CASH_D_54: priority < 38. */
    boolean rule54Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 38;
    }

    /** CASH_D_55: score >= 15. */
    boolean rule55Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 15;
    }

    /** CASH_D_56: ratePercent > 24.58. */
    boolean rule56RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("24.58")) > 0;
    }

    /** CASH_D_57: feeAmount >= 10000. */
    boolean rule57FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_58: limitAmount > 1000. */
    boolean rule58LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_59: amount >= 250. */
    boolean rule59Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_60: term > 17. */
    boolean rule60Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 17;
    }

    /** CASH_D_61: attempts > 32. */
    boolean rule61Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 32;
    }

    /** CASH_D_62: priority > 12. */
    boolean rule62Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 12;
    }

    /** CASH_D_63: score >= 28. */
    boolean rule63Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 28;
    }

    /** CASH_D_64: ratePercent > 20.77. */
    boolean rule64RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("20.77")) > 0;
    }

    /** CASH_D_65: feeAmount < 10000. */
    boolean rule65FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_66: limitAmount > 250. */
    boolean rule66LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_D_67: amount > 25000. */
    boolean rule67Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_D_68: term < 34. */
    boolean rule68Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 34;
    }

    /** CASH_D_69: attempts < 15. */
    boolean rule69Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 15;
    }

    /** CASH_D_70: priority > 37. */
    boolean rule70Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 37;
    }

    /** CASH_D_71: score >= 2. */
    boolean rule71Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 2;
    }

    /** CASH_D_72: ratePercent < 5.53. */
    boolean rule72RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("5.53")) < 0;
    }

    /** CASH_D_73: feeAmount > 1000. */
    boolean rule73FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_74: limitAmount < 2500. */
    boolean rule74LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_D_75: amount > 5000. */
    boolean rule75Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_76: term < 31. */
    boolean rule76Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 31;
    }

    /** CASH_D_77: attempts > 19. */
    boolean rule77Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 19;
    }

    /** CASH_D_78: priority < 23. */
    boolean rule78Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 23;
    }

    /** CASH_D_79: score > 31. */
    boolean rule79Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 31;
    }

    /** CASH_D_80: ratePercent < 12.81. */
    boolean rule80RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("12.81")) < 0;
    }

    /** CASH_D_81: feeAmount >= 5000. */
    boolean rule81FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_82: limitAmount > 10000. */
    boolean rule82LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_83: amount > 10000. */
    boolean rule83Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_84: term >= 14. */
    boolean rule84Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 14;
    }

    /** CASH_D_85: attempts < 18. */
    boolean rule85Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 18;
    }

    /** CASH_D_86: priority >= 25. */
    boolean rule86Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 25;
    }

    /** CASH_D_87: score > 5. */
    boolean rule87Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 5;
    }

    /** CASH_D_88: ratePercent > 6.83. */
    boolean rule88RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("6.83")) > 0;
    }

    /** CASH_D_89: feeAmount >= 250. */
    boolean rule89FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_90: limitAmount > 2500. */
    boolean rule90LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_D_91: amount > 1000. */
    boolean rule91Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_92: term >= 23. */
    boolean rule92Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 23;
    }

    /** CASH_D_93: attempts >= 23. */
    boolean rule93Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 23;
    }

    /** CASH_D_94: priority >= 32. */
    boolean rule94Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 32;
    }

    /** CASH_D_95: score > 24. */
    boolean rule95Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 24;
    }

    /** CASH_D_96: ratePercent > 6.19. */
    boolean rule96RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("6.19")) > 0;
    }

    /** CASH_D_97: feeAmount >= 10000. */
    boolean rule97FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}

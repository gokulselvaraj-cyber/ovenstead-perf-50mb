package com.ovenstead.branch.batch2.service;

import com.ovenstead.branch.batch2.domain.CashDrawer;
import com.ovenstead.branch.batch2.repository.CashDrawerRepository;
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
        if (rule3LimitAmount(cashDrawer)) {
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
        if (rule7Score(cashDrawer)) {
            problems.add("CASH_D_07");
        }
        if (rule8Priority(cashDrawer)) {
            problems.add("CASH_D_08");
        }
        if (rule9Attempts(cashDrawer)) {
            problems.add("CASH_D_09");
        }
        if (rule10FeeAmount(cashDrawer)) {
            problems.add("CASH_D_10");
        }
        if (rule11LimitAmount(cashDrawer)) {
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
        if (rule15Score(cashDrawer)) {
            problems.add("CASH_D_15");
        }
        if (rule16Priority(cashDrawer)) {
            problems.add("CASH_D_16");
        }
        if (rule17Attempts(cashDrawer)) {
            problems.add("CASH_D_17");
        }
        if (rule18FeeAmount(cashDrawer)) {
            problems.add("CASH_D_18");
        }
        if (rule19LimitAmount(cashDrawer)) {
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
        if (rule23Score(cashDrawer)) {
            problems.add("CASH_D_23");
        }
        if (rule24Priority(cashDrawer)) {
            problems.add("CASH_D_24");
        }
        if (rule25Attempts(cashDrawer)) {
            problems.add("CASH_D_25");
        }
        if (rule26FeeAmount(cashDrawer)) {
            problems.add("CASH_D_26");
        }
        if (rule27LimitAmount(cashDrawer)) {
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
        if (rule31Score(cashDrawer)) {
            problems.add("CASH_D_31");
        }
        if (rule32Priority(cashDrawer)) {
            problems.add("CASH_D_32");
        }
        if (rule33Attempts(cashDrawer)) {
            problems.add("CASH_D_33");
        }
        if (rule34FeeAmount(cashDrawer)) {
            problems.add("CASH_D_34");
        }
        if (rule35LimitAmount(cashDrawer)) {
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
        if (rule39Score(cashDrawer)) {
            problems.add("CASH_D_39");
        }
        if (rule40Priority(cashDrawer)) {
            problems.add("CASH_D_40");
        }
        if (rule41Attempts(cashDrawer)) {
            problems.add("CASH_D_41");
        }
        if (rule42FeeAmount(cashDrawer)) {
            problems.add("CASH_D_42");
        }
        if (rule43LimitAmount(cashDrawer)) {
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
        if (rule47Score(cashDrawer)) {
            problems.add("CASH_D_47");
        }
        if (rule48Priority(cashDrawer)) {
            problems.add("CASH_D_48");
        }
        if (rule49Attempts(cashDrawer)) {
            problems.add("CASH_D_49");
        }
        if (rule50FeeAmount(cashDrawer)) {
            problems.add("CASH_D_50");
        }
        if (rule51LimitAmount(cashDrawer)) {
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
        if (rule55Score(cashDrawer)) {
            problems.add("CASH_D_55");
        }
        if (rule56Priority(cashDrawer)) {
            problems.add("CASH_D_56");
        }
        if (rule57Attempts(cashDrawer)) {
            problems.add("CASH_D_57");
        }
        if (rule58FeeAmount(cashDrawer)) {
            problems.add("CASH_D_58");
        }
        if (rule59LimitAmount(cashDrawer)) {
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
        if (rule63Score(cashDrawer)) {
            problems.add("CASH_D_63");
        }
        if (rule64Priority(cashDrawer)) {
            problems.add("CASH_D_64");
        }
        if (rule65Attempts(cashDrawer)) {
            problems.add("CASH_D_65");
        }
        if (rule66FeeAmount(cashDrawer)) {
            problems.add("CASH_D_66");
        }
        if (rule67LimitAmount(cashDrawer)) {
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
        if (rule71Score(cashDrawer)) {
            problems.add("CASH_D_71");
        }
        if (rule72Priority(cashDrawer)) {
            problems.add("CASH_D_72");
        }
        if (rule73Attempts(cashDrawer)) {
            problems.add("CASH_D_73");
        }
        if (rule74FeeAmount(cashDrawer)) {
            problems.add("CASH_D_74");
        }
        if (rule75LimitAmount(cashDrawer)) {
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
        if (rule79Score(cashDrawer)) {
            problems.add("CASH_D_79");
        }
        if (rule80Priority(cashDrawer)) {
            problems.add("CASH_D_80");
        }
        if (rule81Attempts(cashDrawer)) {
            problems.add("CASH_D_81");
        }
        if (rule82FeeAmount(cashDrawer)) {
            problems.add("CASH_D_82");
        }
        if (rule83LimitAmount(cashDrawer)) {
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
        if (rule87Score(cashDrawer)) {
            problems.add("CASH_D_87");
        }
        if (rule88Priority(cashDrawer)) {
            problems.add("CASH_D_88");
        }
        if (rule89Attempts(cashDrawer)) {
            problems.add("CASH_D_89");
        }
        if (rule90FeeAmount(cashDrawer)) {
            problems.add("CASH_D_90");
        }
        if (rule91LimitAmount(cashDrawer)) {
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
        if (rule95Score(cashDrawer)) {
            problems.add("CASH_D_95");
        }
        if (rule96Priority(cashDrawer)) {
            problems.add("CASH_D_96");
        }
        if (rule97Attempts(cashDrawer)) {
            problems.add("CASH_D_97");
        }
        return problems;
    }

    /** CASH_D_01: attempts > 7. */
    boolean rule1Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 7;
    }

    /** CASH_D_02: feeAmount > 10000. */
    boolean rule2FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_03: limitAmount >= 500. */
    boolean rule3LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_04: term >= 24. */
    boolean rule4Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 24;
    }

    /** CASH_D_05: ratePercent >= 9.98. */
    boolean rule5RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("9.98")) >= 0;
    }

    /** CASH_D_06: amount > 250. */
    boolean rule6Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_D_07: score >= 35. */
    boolean rule7Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 35;
    }

    /** CASH_D_08: priority > 30. */
    boolean rule8Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 30;
    }

    /** CASH_D_09: attempts < 21. */
    boolean rule9Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 21;
    }

    /** CASH_D_10: feeAmount > 10000. */
    boolean rule10FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_11: limitAmount > 500. */
    boolean rule11LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_12: term > 19. */
    boolean rule12Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 19;
    }

    /** CASH_D_13: ratePercent < 11.22. */
    boolean rule13RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("11.22")) < 0;
    }

    /** CASH_D_14: amount > 1000. */
    boolean rule14Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_15: score > 38. */
    boolean rule15Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 38;
    }

    /** CASH_D_16: priority > 12. */
    boolean rule16Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 12;
    }

    /** CASH_D_17: attempts > 21. */
    boolean rule17Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 21;
    }

    /** CASH_D_18: feeAmount > 5000. */
    boolean rule18FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_19: limitAmount >= 500. */
    boolean rule19LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_20: term >= 39. */
    boolean rule20Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 39;
    }

    /** CASH_D_21: ratePercent > 14.98. */
    boolean rule21RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("14.98")) > 0;
    }

    /** CASH_D_22: amount >= 250. */
    boolean rule22Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_23: score > 15. */
    boolean rule23Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 15;
    }

    /** CASH_D_24: priority > 20. */
    boolean rule24Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 20;
    }

    /** CASH_D_25: attempts >= 9. */
    boolean rule25Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 9;
    }

    /** CASH_D_26: feeAmount < 10000. */
    boolean rule26FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_27: limitAmount >= 2500. */
    boolean rule27LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_28: term > 15. */
    boolean rule28Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 15;
    }

    /** CASH_D_29: ratePercent < 24.87. */
    boolean rule29RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("24.87")) < 0;
    }

    /** CASH_D_30: amount >= 500. */
    boolean rule30Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_31: score >= 3. */
    boolean rule31Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 3;
    }

    /** CASH_D_32: priority >= 7. */
    boolean rule32Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 7;
    }

    /** CASH_D_33: attempts >= 26. */
    boolean rule33Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 26;
    }

    /** CASH_D_34: feeAmount < 10000. */
    boolean rule34FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_35: limitAmount >= 1000. */
    boolean rule35LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_36: term > 39. */
    boolean rule36Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 39;
    }

    /** CASH_D_37: ratePercent > 29.32. */
    boolean rule37RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("29.32")) > 0;
    }

    /** CASH_D_38: amount >= 500. */
    boolean rule38Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_39: score > 5. */
    boolean rule39Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 5;
    }

    /** CASH_D_40: priority < 19. */
    boolean rule40Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 19;
    }

    /** CASH_D_41: attempts < 28. */
    boolean rule41Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 28;
    }

    /** CASH_D_42: feeAmount >= 25000. */
    boolean rule42FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_D_43: limitAmount >= 1000. */
    boolean rule43LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_44: term < 19. */
    boolean rule44Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 19;
    }

    /** CASH_D_45: ratePercent < 29.3. */
    boolean rule45RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("29.3")) < 0;
    }

    /** CASH_D_46: amount >= 500. */
    boolean rule46Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_47: score < 20. */
    boolean rule47Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 20;
    }

    /** CASH_D_48: priority < 23. */
    boolean rule48Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 23;
    }

    /** CASH_D_49: attempts >= 22. */
    boolean rule49Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 22;
    }

    /** CASH_D_50: feeAmount >= 2500. */
    boolean rule50FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_51: limitAmount < 25000. */
    boolean rule51LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_52: term < 12. */
    boolean rule52Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 12;
    }

    /** CASH_D_53: ratePercent > 17.46. */
    boolean rule53RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("17.46")) > 0;
    }

    /** CASH_D_54: amount < 10000. */
    boolean rule54Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_55: score < 19. */
    boolean rule55Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 19;
    }

    /** CASH_D_56: priority >= 4. */
    boolean rule56Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 4;
    }

    /** CASH_D_57: attempts >= 8. */
    boolean rule57Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 8;
    }

    /** CASH_D_58: feeAmount > 500. */
    boolean rule58FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_59: limitAmount > 1000. */
    boolean rule59LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_60: term < 4. */
    boolean rule60Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 4;
    }

    /** CASH_D_61: ratePercent > 13.43. */
    boolean rule61RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("13.43")) > 0;
    }

    /** CASH_D_62: amount >= 250. */
    boolean rule62Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_63: score >= 38. */
    boolean rule63Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 38;
    }

    /** CASH_D_64: priority >= 24. */
    boolean rule64Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 24;
    }

    /** CASH_D_65: attempts < 38. */
    boolean rule65Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 38;
    }

    /** CASH_D_66: feeAmount < 500. */
    boolean rule66FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_67: limitAmount > 10000. */
    boolean rule67LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_68: term < 22. */
    boolean rule68Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 22;
    }

    /** CASH_D_69: ratePercent >= 16.25. */
    boolean rule69RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("16.25")) >= 0;
    }

    /** CASH_D_70: amount >= 250. */
    boolean rule70Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_71: score < 14. */
    boolean rule71Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 14;
    }

    /** CASH_D_72: priority > 21. */
    boolean rule72Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 21;
    }

    /** CASH_D_73: attempts >= 24. */
    boolean rule73Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 24;
    }

    /** CASH_D_74: feeAmount >= 1000. */
    boolean rule74FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_75: limitAmount > 5000. */
    boolean rule75LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_76: term > 40. */
    boolean rule76Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 40;
    }

    /** CASH_D_77: ratePercent > 16.98. */
    boolean rule77RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("16.98")) > 0;
    }

    /** CASH_D_78: amount >= 1000. */
    boolean rule78Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_79: score >= 2. */
    boolean rule79Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 2;
    }

    /** CASH_D_80: priority >= 36. */
    boolean rule80Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 36;
    }

    /** CASH_D_81: attempts >= 7. */
    boolean rule81Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 7;
    }

    /** CASH_D_82: feeAmount < 25000. */
    boolean rule82FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_83: limitAmount > 10000. */
    boolean rule83LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_84: term > 6. */
    boolean rule84Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 6;
    }

    /** CASH_D_85: ratePercent > 16.06. */
    boolean rule85RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("16.06")) > 0;
    }

    /** CASH_D_86: amount >= 250. */
    boolean rule86Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_D_87: score > 39. */
    boolean rule87Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 39;
    }

    /** CASH_D_88: priority < 4. */
    boolean rule88Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 4;
    }

    /** CASH_D_89: attempts < 4. */
    boolean rule89Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 4;
    }

    /** CASH_D_90: feeAmount < 500. */
    boolean rule90FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_91: limitAmount > 1000. */
    boolean rule91LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_92: term < 23. */
    boolean rule92Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 23;
    }

    /** CASH_D_93: ratePercent < 26.83. */
    boolean rule93RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("26.83")) < 0;
    }

    /** CASH_D_94: amount < 10000. */
    boolean rule94Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_95: score > 13. */
    boolean rule95Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 13;
    }

    /** CASH_D_96: priority < 28. */
    boolean rule96Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 28;
    }

    /** CASH_D_97: attempts > 15. */
    boolean rule97Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 15;
    }
}

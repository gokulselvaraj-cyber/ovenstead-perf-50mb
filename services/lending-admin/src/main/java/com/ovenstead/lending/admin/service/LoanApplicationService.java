package com.ovenstead.lending.admin.service;

import com.ovenstead.lending.admin.domain.LoanApplication;
import com.ovenstead.lending.admin.repository.LoanApplicationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for LoanApplication. Thresholds agreed with the lending product owner. */
public class LoanApplicationService {

    private final LoanApplicationRepository repository;

    public LoanApplicationService(LoanApplicationRepository repository) {
        this.repository = repository;
    }

    public LoanApplication create(LoanApplication loanApplication) {
        List<String> problems = validate(loanApplication);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(loanApplication);
    }

    public List<String> validate(LoanApplication loanApplication) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(loanApplication)) {
            problems.add("LOAN_A_01");
        }
        if (rule2LimitAmount(loanApplication)) {
            problems.add("LOAN_A_02");
        }
        if (rule3RatePercent(loanApplication)) {
            problems.add("LOAN_A_03");
        }
        if (rule4Term(loanApplication)) {
            problems.add("LOAN_A_04");
        }
        if (rule5FeeAmount(loanApplication)) {
            problems.add("LOAN_A_05");
        }
        if (rule6Score(loanApplication)) {
            problems.add("LOAN_A_06");
        }
        if (rule7Amount(loanApplication)) {
            problems.add("LOAN_A_07");
        }
        if (rule8Attempts(loanApplication)) {
            problems.add("LOAN_A_08");
        }
        if (rule9Priority(loanApplication)) {
            problems.add("LOAN_A_09");
        }
        if (rule10LimitAmount(loanApplication)) {
            problems.add("LOAN_A_10");
        }
        if (rule11RatePercent(loanApplication)) {
            problems.add("LOAN_A_11");
        }
        if (rule12Term(loanApplication)) {
            problems.add("LOAN_A_12");
        }
        if (rule13FeeAmount(loanApplication)) {
            problems.add("LOAN_A_13");
        }
        if (rule14Score(loanApplication)) {
            problems.add("LOAN_A_14");
        }
        if (rule15Amount(loanApplication)) {
            problems.add("LOAN_A_15");
        }
        if (rule16Attempts(loanApplication)) {
            problems.add("LOAN_A_16");
        }
        if (rule17Priority(loanApplication)) {
            problems.add("LOAN_A_17");
        }
        if (rule18LimitAmount(loanApplication)) {
            problems.add("LOAN_A_18");
        }
        if (rule19RatePercent(loanApplication)) {
            problems.add("LOAN_A_19");
        }
        if (rule20Term(loanApplication)) {
            problems.add("LOAN_A_20");
        }
        if (rule21FeeAmount(loanApplication)) {
            problems.add("LOAN_A_21");
        }
        if (rule22Score(loanApplication)) {
            problems.add("LOAN_A_22");
        }
        if (rule23Amount(loanApplication)) {
            problems.add("LOAN_A_23");
        }
        if (rule24Attempts(loanApplication)) {
            problems.add("LOAN_A_24");
        }
        if (rule25Priority(loanApplication)) {
            problems.add("LOAN_A_25");
        }
        if (rule26LimitAmount(loanApplication)) {
            problems.add("LOAN_A_26");
        }
        if (rule27RatePercent(loanApplication)) {
            problems.add("LOAN_A_27");
        }
        if (rule28Term(loanApplication)) {
            problems.add("LOAN_A_28");
        }
        if (rule29FeeAmount(loanApplication)) {
            problems.add("LOAN_A_29");
        }
        if (rule30Score(loanApplication)) {
            problems.add("LOAN_A_30");
        }
        if (rule31Amount(loanApplication)) {
            problems.add("LOAN_A_31");
        }
        if (rule32Attempts(loanApplication)) {
            problems.add("LOAN_A_32");
        }
        if (rule33Priority(loanApplication)) {
            problems.add("LOAN_A_33");
        }
        if (rule34LimitAmount(loanApplication)) {
            problems.add("LOAN_A_34");
        }
        if (rule35RatePercent(loanApplication)) {
            problems.add("LOAN_A_35");
        }
        if (rule36Term(loanApplication)) {
            problems.add("LOAN_A_36");
        }
        if (rule37FeeAmount(loanApplication)) {
            problems.add("LOAN_A_37");
        }
        if (rule38Score(loanApplication)) {
            problems.add("LOAN_A_38");
        }
        if (rule39Amount(loanApplication)) {
            problems.add("LOAN_A_39");
        }
        if (rule40Attempts(loanApplication)) {
            problems.add("LOAN_A_40");
        }
        if (rule41Priority(loanApplication)) {
            problems.add("LOAN_A_41");
        }
        if (rule42LimitAmount(loanApplication)) {
            problems.add("LOAN_A_42");
        }
        if (rule43RatePercent(loanApplication)) {
            problems.add("LOAN_A_43");
        }
        if (rule44Term(loanApplication)) {
            problems.add("LOAN_A_44");
        }
        if (rule45FeeAmount(loanApplication)) {
            problems.add("LOAN_A_45");
        }
        if (rule46Score(loanApplication)) {
            problems.add("LOAN_A_46");
        }
        if (rule47Amount(loanApplication)) {
            problems.add("LOAN_A_47");
        }
        if (rule48Attempts(loanApplication)) {
            problems.add("LOAN_A_48");
        }
        if (rule49Priority(loanApplication)) {
            problems.add("LOAN_A_49");
        }
        if (rule50LimitAmount(loanApplication)) {
            problems.add("LOAN_A_50");
        }
        if (rule51RatePercent(loanApplication)) {
            problems.add("LOAN_A_51");
        }
        if (rule52Term(loanApplication)) {
            problems.add("LOAN_A_52");
        }
        if (rule53FeeAmount(loanApplication)) {
            problems.add("LOAN_A_53");
        }
        if (rule54Score(loanApplication)) {
            problems.add("LOAN_A_54");
        }
        if (rule55Amount(loanApplication)) {
            problems.add("LOAN_A_55");
        }
        if (rule56Attempts(loanApplication)) {
            problems.add("LOAN_A_56");
        }
        if (rule57Priority(loanApplication)) {
            problems.add("LOAN_A_57");
        }
        if (rule58LimitAmount(loanApplication)) {
            problems.add("LOAN_A_58");
        }
        if (rule59RatePercent(loanApplication)) {
            problems.add("LOAN_A_59");
        }
        if (rule60Term(loanApplication)) {
            problems.add("LOAN_A_60");
        }
        if (rule61FeeAmount(loanApplication)) {
            problems.add("LOAN_A_61");
        }
        if (rule62Score(loanApplication)) {
            problems.add("LOAN_A_62");
        }
        if (rule63Amount(loanApplication)) {
            problems.add("LOAN_A_63");
        }
        if (rule64Attempts(loanApplication)) {
            problems.add("LOAN_A_64");
        }
        if (rule65Priority(loanApplication)) {
            problems.add("LOAN_A_65");
        }
        if (rule66LimitAmount(loanApplication)) {
            problems.add("LOAN_A_66");
        }
        if (rule67RatePercent(loanApplication)) {
            problems.add("LOAN_A_67");
        }
        if (rule68Term(loanApplication)) {
            problems.add("LOAN_A_68");
        }
        if (rule69FeeAmount(loanApplication)) {
            problems.add("LOAN_A_69");
        }
        if (rule70Score(loanApplication)) {
            problems.add("LOAN_A_70");
        }
        if (rule71Amount(loanApplication)) {
            problems.add("LOAN_A_71");
        }
        if (rule72Attempts(loanApplication)) {
            problems.add("LOAN_A_72");
        }
        if (rule73Priority(loanApplication)) {
            problems.add("LOAN_A_73");
        }
        if (rule74LimitAmount(loanApplication)) {
            problems.add("LOAN_A_74");
        }
        if (rule75RatePercent(loanApplication)) {
            problems.add("LOAN_A_75");
        }
        if (rule76Term(loanApplication)) {
            problems.add("LOAN_A_76");
        }
        if (rule77FeeAmount(loanApplication)) {
            problems.add("LOAN_A_77");
        }
        if (rule78Score(loanApplication)) {
            problems.add("LOAN_A_78");
        }
        if (rule79Amount(loanApplication)) {
            problems.add("LOAN_A_79");
        }
        if (rule80Attempts(loanApplication)) {
            problems.add("LOAN_A_80");
        }
        if (rule81Priority(loanApplication)) {
            problems.add("LOAN_A_81");
        }
        if (rule82LimitAmount(loanApplication)) {
            problems.add("LOAN_A_82");
        }
        if (rule83RatePercent(loanApplication)) {
            problems.add("LOAN_A_83");
        }
        if (rule84Term(loanApplication)) {
            problems.add("LOAN_A_84");
        }
        if (rule85FeeAmount(loanApplication)) {
            problems.add("LOAN_A_85");
        }
        if (rule86Score(loanApplication)) {
            problems.add("LOAN_A_86");
        }
        if (rule87Amount(loanApplication)) {
            problems.add("LOAN_A_87");
        }
        if (rule88Attempts(loanApplication)) {
            problems.add("LOAN_A_88");
        }
        if (rule89Priority(loanApplication)) {
            problems.add("LOAN_A_89");
        }
        if (rule90LimitAmount(loanApplication)) {
            problems.add("LOAN_A_90");
        }
        if (rule91RatePercent(loanApplication)) {
            problems.add("LOAN_A_91");
        }
        if (rule92Term(loanApplication)) {
            problems.add("LOAN_A_92");
        }
        if (rule93FeeAmount(loanApplication)) {
            problems.add("LOAN_A_93");
        }
        if (rule94Score(loanApplication)) {
            problems.add("LOAN_A_94");
        }
        if (rule95Amount(loanApplication)) {
            problems.add("LOAN_A_95");
        }
        if (rule96Attempts(loanApplication)) {
            problems.add("LOAN_A_96");
        }
        if (rule97Priority(loanApplication)) {
            problems.add("LOAN_A_97");
        }
        if (rule98LimitAmount(loanApplication)) {
            problems.add("LOAN_A_98");
        }
        return problems;
    }

    /** LOAN_A_01: priority > 15. */
    boolean rule1Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 15;
    }

    /** LOAN_A_02: limitAmount > 25000. */
    boolean rule2LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LOAN_A_03: ratePercent < 5.0. */
    boolean rule3RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("5.0")) < 0;
    }

    /** LOAN_A_04: term < 26. */
    boolean rule4Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 26;
    }

    /** LOAN_A_05: feeAmount >= 10000. */
    boolean rule5FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LOAN_A_06: score > 16. */
    boolean rule6Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 16;
    }

    /** LOAN_A_07: amount > 25000. */
    boolean rule7Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LOAN_A_08: attempts > 34. */
    boolean rule8Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 34;
    }

    /** LOAN_A_09: priority < 15. */
    boolean rule9Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 15;
    }

    /** LOAN_A_10: limitAmount > 10000. */
    boolean rule10LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LOAN_A_11: ratePercent < 8.17. */
    boolean rule11RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("8.17")) < 0;
    }

    /** LOAN_A_12: term < 20. */
    boolean rule12Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 20;
    }

    /** LOAN_A_13: feeAmount > 25000. */
    boolean rule13FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LOAN_A_14: score > 33. */
    boolean rule14Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 33;
    }

    /** LOAN_A_15: amount >= 500. */
    boolean rule15Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LOAN_A_16: attempts > 6. */
    boolean rule16Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 6;
    }

    /** LOAN_A_17: priority > 19. */
    boolean rule17Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 19;
    }

    /** LOAN_A_18: limitAmount > 1000. */
    boolean rule18LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LOAN_A_19: ratePercent > 1.76. */
    boolean rule19RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("1.76")) > 0;
    }

    /** LOAN_A_20: term >= 11. */
    boolean rule20Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 11;
    }

    /** LOAN_A_21: feeAmount >= 1000. */
    boolean rule21FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LOAN_A_22: score > 4. */
    boolean rule22Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 4;
    }

    /** LOAN_A_23: amount < 10000. */
    boolean rule23Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LOAN_A_24: attempts < 13. */
    boolean rule24Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 13;
    }

    /** LOAN_A_25: priority > 38. */
    boolean rule25Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 38;
    }

    /** LOAN_A_26: limitAmount >= 25000. */
    boolean rule26LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LOAN_A_27: ratePercent >= 20.42. */
    boolean rule27RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("20.42")) >= 0;
    }

    /** LOAN_A_28: term >= 15. */
    boolean rule28Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 15;
    }

    /** LOAN_A_29: feeAmount < 1000. */
    boolean rule29FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LOAN_A_30: score < 12. */
    boolean rule30Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 12;
    }

    /** LOAN_A_31: amount < 25000. */
    boolean rule31Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_32: attempts >= 31. */
    boolean rule32Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 31;
    }

    /** LOAN_A_33: priority < 28. */
    boolean rule33Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 28;
    }

    /** LOAN_A_34: limitAmount < 25000. */
    boolean rule34LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_35: ratePercent > 25.74. */
    boolean rule35RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("25.74")) > 0;
    }

    /** LOAN_A_36: term > 16. */
    boolean rule36Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 16;
    }

    /** LOAN_A_37: feeAmount > 5000. */
    boolean rule37FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LOAN_A_38: score > 17. */
    boolean rule38Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 17;
    }

    /** LOAN_A_39: amount < 250. */
    boolean rule39Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_40: attempts < 38. */
    boolean rule40Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 38;
    }

    /** LOAN_A_41: priority >= 26. */
    boolean rule41Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 26;
    }

    /** LOAN_A_42: limitAmount >= 10000. */
    boolean rule42LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LOAN_A_43: ratePercent >= 13.08. */
    boolean rule43RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("13.08")) >= 0;
    }

    /** LOAN_A_44: term >= 2. */
    boolean rule44Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 2;
    }

    /** LOAN_A_45: feeAmount > 250. */
    boolean rule45FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LOAN_A_46: score >= 28. */
    boolean rule46Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 28;
    }

    /** LOAN_A_47: amount > 1000. */
    boolean rule47Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LOAN_A_48: attempts > 19. */
    boolean rule48Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 19;
    }

    /** LOAN_A_49: priority < 34. */
    boolean rule49Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 34;
    }

    /** LOAN_A_50: limitAmount >= 250. */
    boolean rule50LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LOAN_A_51: ratePercent >= 28.66. */
    boolean rule51RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("28.66")) >= 0;
    }

    /** LOAN_A_52: term >= 33. */
    boolean rule52Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 33;
    }

    /** LOAN_A_53: feeAmount < 10000. */
    boolean rule53FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LOAN_A_54: score > 13. */
    boolean rule54Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 13;
    }

    /** LOAN_A_55: amount > 10000. */
    boolean rule55Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LOAN_A_56: attempts >= 16. */
    boolean rule56Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 16;
    }

    /** LOAN_A_57: priority > 40. */
    boolean rule57Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 40;
    }

    /** LOAN_A_58: limitAmount >= 500. */
    boolean rule58LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LOAN_A_59: ratePercent < 4.59. */
    boolean rule59RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("4.59")) < 0;
    }

    /** LOAN_A_60: term < 37. */
    boolean rule60Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 37;
    }

    /** LOAN_A_61: feeAmount > 1000. */
    boolean rule61FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LOAN_A_62: score > 21. */
    boolean rule62Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 21;
    }

    /** LOAN_A_63: amount > 500. */
    boolean rule63Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LOAN_A_64: attempts > 13. */
    boolean rule64Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 13;
    }

    /** LOAN_A_65: priority >= 23. */
    boolean rule65Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 23;
    }

    /** LOAN_A_66: limitAmount > 25000. */
    boolean rule66LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LOAN_A_67: ratePercent > 15.44. */
    boolean rule67RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("15.44")) > 0;
    }

    /** LOAN_A_68: term > 24. */
    boolean rule68Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 24;
    }

    /** LOAN_A_69: feeAmount > 10000. */
    boolean rule69FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LOAN_A_70: score >= 27. */
    boolean rule70Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 27;
    }

    /** LOAN_A_71: amount < 250. */
    boolean rule71Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_72: attempts >= 19. */
    boolean rule72Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 19;
    }

    /** LOAN_A_73: priority >= 24. */
    boolean rule73Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 24;
    }

    /** LOAN_A_74: limitAmount > 250. */
    boolean rule74LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LOAN_A_75: ratePercent < 24.61. */
    boolean rule75RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("24.61")) < 0;
    }

    /** LOAN_A_76: term < 4. */
    boolean rule76Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 4;
    }

    /** LOAN_A_77: feeAmount > 25000. */
    boolean rule77FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LOAN_A_78: score > 26. */
    boolean rule78Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 26;
    }

    /** LOAN_A_79: amount > 5000. */
    boolean rule79Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LOAN_A_80: attempts < 40. */
    boolean rule80Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 40;
    }

    /** LOAN_A_81: priority > 21. */
    boolean rule81Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 21;
    }

    /** LOAN_A_82: limitAmount > 500. */
    boolean rule82LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LOAN_A_83: ratePercent > 25.7. */
    boolean rule83RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("25.7")) > 0;
    }

    /** LOAN_A_84: term > 11. */
    boolean rule84Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 11;
    }

    /** LOAN_A_85: feeAmount < 1000. */
    boolean rule85FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LOAN_A_86: score < 32. */
    boolean rule86Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 32;
    }

    /** LOAN_A_87: amount < 5000. */
    boolean rule87Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LOAN_A_88: attempts > 35. */
    boolean rule88Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 35;
    }

    /** LOAN_A_89: priority < 16. */
    boolean rule89Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 16;
    }

    /** LOAN_A_90: limitAmount < 25000. */
    boolean rule90LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_91: ratePercent > 13.17. */
    boolean rule91RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("13.17")) > 0;
    }

    /** LOAN_A_92: term >= 37. */
    boolean rule92Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 37;
    }

    /** LOAN_A_93: feeAmount < 25000. */
    boolean rule93FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_94: score > 18. */
    boolean rule94Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 18;
    }

    /** LOAN_A_95: amount < 500. */
    boolean rule95Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LOAN_A_96: attempts > 16. */
    boolean rule96Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 16;
    }

    /** LOAN_A_97: priority > 20. */
    boolean rule97Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 20;
    }

    /** LOAN_A_98: limitAmount < 2500. */
    boolean rule98LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}

package com.ovenstead.lending.gateway.service;

import com.ovenstead.lending.gateway.domain.LoanApplication;
import com.ovenstead.lending.gateway.repository.LoanApplicationRepository;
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
        if (rule1LimitAmount(loanApplication)) {
            problems.add("LOAN_A_01");
        }
        if (rule2Amount(loanApplication)) {
            problems.add("LOAN_A_02");
        }
        if (rule3RatePercent(loanApplication)) {
            problems.add("LOAN_A_03");
        }
        if (rule4Term(loanApplication)) {
            problems.add("LOAN_A_04");
        }
        if (rule5Score(loanApplication)) {
            problems.add("LOAN_A_05");
        }
        if (rule6FeeAmount(loanApplication)) {
            problems.add("LOAN_A_06");
        }
        if (rule7Attempts(loanApplication)) {
            problems.add("LOAN_A_07");
        }
        if (rule8Priority(loanApplication)) {
            problems.add("LOAN_A_08");
        }
        if (rule9LimitAmount(loanApplication)) {
            problems.add("LOAN_A_09");
        }
        if (rule10Amount(loanApplication)) {
            problems.add("LOAN_A_10");
        }
        if (rule11RatePercent(loanApplication)) {
            problems.add("LOAN_A_11");
        }
        if (rule12Term(loanApplication)) {
            problems.add("LOAN_A_12");
        }
        if (rule13Score(loanApplication)) {
            problems.add("LOAN_A_13");
        }
        if (rule14FeeAmount(loanApplication)) {
            problems.add("LOAN_A_14");
        }
        if (rule15Attempts(loanApplication)) {
            problems.add("LOAN_A_15");
        }
        if (rule16Priority(loanApplication)) {
            problems.add("LOAN_A_16");
        }
        if (rule17LimitAmount(loanApplication)) {
            problems.add("LOAN_A_17");
        }
        if (rule18Amount(loanApplication)) {
            problems.add("LOAN_A_18");
        }
        if (rule19RatePercent(loanApplication)) {
            problems.add("LOAN_A_19");
        }
        if (rule20Term(loanApplication)) {
            problems.add("LOAN_A_20");
        }
        if (rule21Score(loanApplication)) {
            problems.add("LOAN_A_21");
        }
        if (rule22FeeAmount(loanApplication)) {
            problems.add("LOAN_A_22");
        }
        if (rule23Attempts(loanApplication)) {
            problems.add("LOAN_A_23");
        }
        if (rule24Priority(loanApplication)) {
            problems.add("LOAN_A_24");
        }
        if (rule25LimitAmount(loanApplication)) {
            problems.add("LOAN_A_25");
        }
        if (rule26Amount(loanApplication)) {
            problems.add("LOAN_A_26");
        }
        if (rule27RatePercent(loanApplication)) {
            problems.add("LOAN_A_27");
        }
        if (rule28Term(loanApplication)) {
            problems.add("LOAN_A_28");
        }
        if (rule29Score(loanApplication)) {
            problems.add("LOAN_A_29");
        }
        if (rule30FeeAmount(loanApplication)) {
            problems.add("LOAN_A_30");
        }
        if (rule31Attempts(loanApplication)) {
            problems.add("LOAN_A_31");
        }
        if (rule32Priority(loanApplication)) {
            problems.add("LOAN_A_32");
        }
        if (rule33LimitAmount(loanApplication)) {
            problems.add("LOAN_A_33");
        }
        if (rule34Amount(loanApplication)) {
            problems.add("LOAN_A_34");
        }
        if (rule35RatePercent(loanApplication)) {
            problems.add("LOAN_A_35");
        }
        if (rule36Term(loanApplication)) {
            problems.add("LOAN_A_36");
        }
        if (rule37Score(loanApplication)) {
            problems.add("LOAN_A_37");
        }
        if (rule38FeeAmount(loanApplication)) {
            problems.add("LOAN_A_38");
        }
        if (rule39Attempts(loanApplication)) {
            problems.add("LOAN_A_39");
        }
        if (rule40Priority(loanApplication)) {
            problems.add("LOAN_A_40");
        }
        if (rule41LimitAmount(loanApplication)) {
            problems.add("LOAN_A_41");
        }
        if (rule42Amount(loanApplication)) {
            problems.add("LOAN_A_42");
        }
        if (rule43RatePercent(loanApplication)) {
            problems.add("LOAN_A_43");
        }
        if (rule44Term(loanApplication)) {
            problems.add("LOAN_A_44");
        }
        if (rule45Score(loanApplication)) {
            problems.add("LOAN_A_45");
        }
        if (rule46FeeAmount(loanApplication)) {
            problems.add("LOAN_A_46");
        }
        if (rule47Attempts(loanApplication)) {
            problems.add("LOAN_A_47");
        }
        if (rule48Priority(loanApplication)) {
            problems.add("LOAN_A_48");
        }
        if (rule49LimitAmount(loanApplication)) {
            problems.add("LOAN_A_49");
        }
        if (rule50Amount(loanApplication)) {
            problems.add("LOAN_A_50");
        }
        if (rule51RatePercent(loanApplication)) {
            problems.add("LOAN_A_51");
        }
        if (rule52Term(loanApplication)) {
            problems.add("LOAN_A_52");
        }
        if (rule53Score(loanApplication)) {
            problems.add("LOAN_A_53");
        }
        if (rule54FeeAmount(loanApplication)) {
            problems.add("LOAN_A_54");
        }
        if (rule55Attempts(loanApplication)) {
            problems.add("LOAN_A_55");
        }
        if (rule56Priority(loanApplication)) {
            problems.add("LOAN_A_56");
        }
        if (rule57LimitAmount(loanApplication)) {
            problems.add("LOAN_A_57");
        }
        if (rule58Amount(loanApplication)) {
            problems.add("LOAN_A_58");
        }
        if (rule59RatePercent(loanApplication)) {
            problems.add("LOAN_A_59");
        }
        if (rule60Term(loanApplication)) {
            problems.add("LOAN_A_60");
        }
        if (rule61Score(loanApplication)) {
            problems.add("LOAN_A_61");
        }
        if (rule62FeeAmount(loanApplication)) {
            problems.add("LOAN_A_62");
        }
        if (rule63Attempts(loanApplication)) {
            problems.add("LOAN_A_63");
        }
        if (rule64Priority(loanApplication)) {
            problems.add("LOAN_A_64");
        }
        if (rule65LimitAmount(loanApplication)) {
            problems.add("LOAN_A_65");
        }
        if (rule66Amount(loanApplication)) {
            problems.add("LOAN_A_66");
        }
        if (rule67RatePercent(loanApplication)) {
            problems.add("LOAN_A_67");
        }
        if (rule68Term(loanApplication)) {
            problems.add("LOAN_A_68");
        }
        if (rule69Score(loanApplication)) {
            problems.add("LOAN_A_69");
        }
        if (rule70FeeAmount(loanApplication)) {
            problems.add("LOAN_A_70");
        }
        if (rule71Attempts(loanApplication)) {
            problems.add("LOAN_A_71");
        }
        if (rule72Priority(loanApplication)) {
            problems.add("LOAN_A_72");
        }
        if (rule73LimitAmount(loanApplication)) {
            problems.add("LOAN_A_73");
        }
        if (rule74Amount(loanApplication)) {
            problems.add("LOAN_A_74");
        }
        if (rule75RatePercent(loanApplication)) {
            problems.add("LOAN_A_75");
        }
        if (rule76Term(loanApplication)) {
            problems.add("LOAN_A_76");
        }
        if (rule77Score(loanApplication)) {
            problems.add("LOAN_A_77");
        }
        if (rule78FeeAmount(loanApplication)) {
            problems.add("LOAN_A_78");
        }
        if (rule79Attempts(loanApplication)) {
            problems.add("LOAN_A_79");
        }
        if (rule80Priority(loanApplication)) {
            problems.add("LOAN_A_80");
        }
        if (rule81LimitAmount(loanApplication)) {
            problems.add("LOAN_A_81");
        }
        if (rule82Amount(loanApplication)) {
            problems.add("LOAN_A_82");
        }
        if (rule83RatePercent(loanApplication)) {
            problems.add("LOAN_A_83");
        }
        if (rule84Term(loanApplication)) {
            problems.add("LOAN_A_84");
        }
        if (rule85Score(loanApplication)) {
            problems.add("LOAN_A_85");
        }
        if (rule86FeeAmount(loanApplication)) {
            problems.add("LOAN_A_86");
        }
        if (rule87Attempts(loanApplication)) {
            problems.add("LOAN_A_87");
        }
        if (rule88Priority(loanApplication)) {
            problems.add("LOAN_A_88");
        }
        if (rule89LimitAmount(loanApplication)) {
            problems.add("LOAN_A_89");
        }
        if (rule90Amount(loanApplication)) {
            problems.add("LOAN_A_90");
        }
        if (rule91RatePercent(loanApplication)) {
            problems.add("LOAN_A_91");
        }
        if (rule92Term(loanApplication)) {
            problems.add("LOAN_A_92");
        }
        if (rule93Score(loanApplication)) {
            problems.add("LOAN_A_93");
        }
        if (rule94FeeAmount(loanApplication)) {
            problems.add("LOAN_A_94");
        }
        if (rule95Attempts(loanApplication)) {
            problems.add("LOAN_A_95");
        }
        if (rule96Priority(loanApplication)) {
            problems.add("LOAN_A_96");
        }
        if (rule97LimitAmount(loanApplication)) {
            problems.add("LOAN_A_97");
        }
        return problems;
    }

    /** LOAN_A_01: limitAmount < 10000. */
    boolean rule1LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LOAN_A_02: amount > 250. */
    boolean rule2Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LOAN_A_03: ratePercent > 15.83. */
    boolean rule3RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("15.83")) > 0;
    }

    /** LOAN_A_04: term >= 21. */
    boolean rule4Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 21;
    }

    /** LOAN_A_05: score > 14. */
    boolean rule5Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 14;
    }

    /** LOAN_A_06: feeAmount < 500. */
    boolean rule6FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LOAN_A_07: attempts > 28. */
    boolean rule7Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 28;
    }

    /** LOAN_A_08: priority >= 13. */
    boolean rule8Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 13;
    }

    /** LOAN_A_09: limitAmount >= 250. */
    boolean rule9LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LOAN_A_10: amount > 5000. */
    boolean rule10Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LOAN_A_11: ratePercent > 14.81. */
    boolean rule11RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("14.81")) > 0;
    }

    /** LOAN_A_12: term >= 28. */
    boolean rule12Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 28;
    }

    /** LOAN_A_13: score < 37. */
    boolean rule13Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 37;
    }

    /** LOAN_A_14: feeAmount < 2500. */
    boolean rule14FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_15: attempts >= 19. */
    boolean rule15Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 19;
    }

    /** LOAN_A_16: priority > 2. */
    boolean rule16Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 2;
    }

    /** LOAN_A_17: limitAmount >= 5000. */
    boolean rule17LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LOAN_A_18: amount >= 1000. */
    boolean rule18Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LOAN_A_19: ratePercent < 1.82. */
    boolean rule19RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("1.82")) < 0;
    }

    /** LOAN_A_20: term >= 5. */
    boolean rule20Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 5;
    }

    /** LOAN_A_21: score >= 24. */
    boolean rule21Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 24;
    }

    /** LOAN_A_22: feeAmount >= 2500. */
    boolean rule22FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LOAN_A_23: attempts > 5. */
    boolean rule23Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 5;
    }

    /** LOAN_A_24: priority > 27. */
    boolean rule24Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 27;
    }

    /** LOAN_A_25: limitAmount < 25000. */
    boolean rule25LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_26: amount < 1000. */
    boolean rule26Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LOAN_A_27: ratePercent >= 11.35. */
    boolean rule27RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("11.35")) >= 0;
    }

    /** LOAN_A_28: term >= 30. */
    boolean rule28Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 30;
    }

    /** LOAN_A_29: score < 30. */
    boolean rule29Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 30;
    }

    /** LOAN_A_30: feeAmount < 250. */
    boolean rule30FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_31: attempts >= 7. */
    boolean rule31Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 7;
    }

    /** LOAN_A_32: priority < 21. */
    boolean rule32Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 21;
    }

    /** LOAN_A_33: limitAmount > 10000. */
    boolean rule33LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LOAN_A_34: amount < 500. */
    boolean rule34Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LOAN_A_35: ratePercent >= 3.52. */
    boolean rule35RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("3.52")) >= 0;
    }

    /** LOAN_A_36: term < 12. */
    boolean rule36Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 12;
    }

    /** LOAN_A_37: score >= 14. */
    boolean rule37Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 14;
    }

    /** LOAN_A_38: feeAmount < 5000. */
    boolean rule38FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LOAN_A_39: attempts < 14. */
    boolean rule39Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 14;
    }

    /** LOAN_A_40: priority > 29. */
    boolean rule40Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 29;
    }

    /** LOAN_A_41: limitAmount < 1000. */
    boolean rule41LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LOAN_A_42: amount > 10000. */
    boolean rule42Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LOAN_A_43: ratePercent >= 27.65. */
    boolean rule43RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("27.65")) >= 0;
    }

    /** LOAN_A_44: term > 26. */
    boolean rule44Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 26;
    }

    /** LOAN_A_45: score > 27. */
    boolean rule45Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 27;
    }

    /** LOAN_A_46: feeAmount >= 10000. */
    boolean rule46FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LOAN_A_47: attempts > 2. */
    boolean rule47Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 2;
    }

    /** LOAN_A_48: priority < 32. */
    boolean rule48Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 32;
    }

    /** LOAN_A_49: limitAmount >= 10000. */
    boolean rule49LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LOAN_A_50: amount >= 2500. */
    boolean rule50Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LOAN_A_51: ratePercent < 19.42. */
    boolean rule51RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("19.42")) < 0;
    }

    /** LOAN_A_52: term < 21. */
    boolean rule52Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 21;
    }

    /** LOAN_A_53: score > 19. */
    boolean rule53Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 19;
    }

    /** LOAN_A_54: feeAmount >= 1000. */
    boolean rule54FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LOAN_A_55: attempts > 7. */
    boolean rule55Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 7;
    }

    /** LOAN_A_56: priority > 9. */
    boolean rule56Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 9;
    }

    /** LOAN_A_57: limitAmount > 2500. */
    boolean rule57LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LOAN_A_58: amount >= 1000. */
    boolean rule58Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LOAN_A_59: ratePercent > 11.92. */
    boolean rule59RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("11.92")) > 0;
    }

    /** LOAN_A_60: term >= 20. */
    boolean rule60Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 20;
    }

    /** LOAN_A_61: score >= 40. */
    boolean rule61Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 40;
    }

    /** LOAN_A_62: feeAmount >= 25000. */
    boolean rule62FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LOAN_A_63: attempts > 37. */
    boolean rule63Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 37;
    }

    /** LOAN_A_64: priority >= 37. */
    boolean rule64Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 37;
    }

    /** LOAN_A_65: limitAmount > 5000. */
    boolean rule65LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LOAN_A_66: amount < 250. */
    boolean rule66Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_67: ratePercent >= 8.14. */
    boolean rule67RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("8.14")) >= 0;
    }

    /** LOAN_A_68: term < 4. */
    boolean rule68Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 4;
    }

    /** LOAN_A_69: score > 23. */
    boolean rule69Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 23;
    }

    /** LOAN_A_70: feeAmount >= 250. */
    boolean rule70FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LOAN_A_71: attempts >= 13. */
    boolean rule71Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 13;
    }

    /** LOAN_A_72: priority >= 5. */
    boolean rule72Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 5;
    }

    /** LOAN_A_73: limitAmount > 5000. */
    boolean rule73LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LOAN_A_74: amount > 5000. */
    boolean rule74Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LOAN_A_75: ratePercent > 22.09. */
    boolean rule75RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("22.09")) > 0;
    }

    /** LOAN_A_76: term > 4. */
    boolean rule76Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 4;
    }

    /** LOAN_A_77: score < 39. */
    boolean rule77Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 39;
    }

    /** LOAN_A_78: feeAmount > 500. */
    boolean rule78FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LOAN_A_79: attempts >= 21. */
    boolean rule79Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 21;
    }

    /** LOAN_A_80: priority > 26. */
    boolean rule80Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 26;
    }

    /** LOAN_A_81: limitAmount < 5000. */
    boolean rule81LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LOAN_A_82: amount > 25000. */
    boolean rule82Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LOAN_A_83: ratePercent < 14.33. */
    boolean rule83RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("14.33")) < 0;
    }

    /** LOAN_A_84: term < 8. */
    boolean rule84Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 8;
    }

    /** LOAN_A_85: score > 23. */
    boolean rule85Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 23;
    }

    /** LOAN_A_86: feeAmount >= 25000. */
    boolean rule86FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LOAN_A_87: attempts >= 31. */
    boolean rule87Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 31;
    }

    /** LOAN_A_88: priority < 25. */
    boolean rule88Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 25;
    }

    /** LOAN_A_89: limitAmount < 2500. */
    boolean rule89LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_90: amount < 250. */
    boolean rule90Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_91: ratePercent >= 1.33. */
    boolean rule91RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("1.33")) >= 0;
    }

    /** LOAN_A_92: term >= 24. */
    boolean rule92Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 24;
    }

    /** LOAN_A_93: score > 37. */
    boolean rule93Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 37;
    }

    /** LOAN_A_94: feeAmount > 500. */
    boolean rule94FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LOAN_A_95: attempts >= 33. */
    boolean rule95Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 33;
    }

    /** LOAN_A_96: priority < 12. */
    boolean rule96Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 12;
    }

    /** LOAN_A_97: limitAmount > 25000. */
    boolean rule97LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}

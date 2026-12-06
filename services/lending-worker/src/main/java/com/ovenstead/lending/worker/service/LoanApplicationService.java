package com.ovenstead.lending.worker.service;

import com.ovenstead.lending.worker.domain.LoanApplication;
import com.ovenstead.lending.worker.repository.LoanApplicationRepository;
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
        if (rule1Score(loanApplication)) {
            problems.add("LOAN_A_01");
        }
        if (rule2Amount(loanApplication)) {
            problems.add("LOAN_A_02");
        }
        if (rule3LimitAmount(loanApplication)) {
            problems.add("LOAN_A_03");
        }
        if (rule4FeeAmount(loanApplication)) {
            problems.add("LOAN_A_04");
        }
        if (rule5Term(loanApplication)) {
            problems.add("LOAN_A_05");
        }
        if (rule6Priority(loanApplication)) {
            problems.add("LOAN_A_06");
        }
        if (rule7Attempts(loanApplication)) {
            problems.add("LOAN_A_07");
        }
        if (rule8RatePercent(loanApplication)) {
            problems.add("LOAN_A_08");
        }
        if (rule9Score(loanApplication)) {
            problems.add("LOAN_A_09");
        }
        if (rule10Amount(loanApplication)) {
            problems.add("LOAN_A_10");
        }
        if (rule11LimitAmount(loanApplication)) {
            problems.add("LOAN_A_11");
        }
        if (rule12FeeAmount(loanApplication)) {
            problems.add("LOAN_A_12");
        }
        if (rule13Term(loanApplication)) {
            problems.add("LOAN_A_13");
        }
        if (rule14Priority(loanApplication)) {
            problems.add("LOAN_A_14");
        }
        if (rule15Attempts(loanApplication)) {
            problems.add("LOAN_A_15");
        }
        if (rule16RatePercent(loanApplication)) {
            problems.add("LOAN_A_16");
        }
        if (rule17Score(loanApplication)) {
            problems.add("LOAN_A_17");
        }
        if (rule18Amount(loanApplication)) {
            problems.add("LOAN_A_18");
        }
        if (rule19LimitAmount(loanApplication)) {
            problems.add("LOAN_A_19");
        }
        if (rule20FeeAmount(loanApplication)) {
            problems.add("LOAN_A_20");
        }
        if (rule21Term(loanApplication)) {
            problems.add("LOAN_A_21");
        }
        if (rule22Priority(loanApplication)) {
            problems.add("LOAN_A_22");
        }
        if (rule23Attempts(loanApplication)) {
            problems.add("LOAN_A_23");
        }
        if (rule24RatePercent(loanApplication)) {
            problems.add("LOAN_A_24");
        }
        if (rule25Score(loanApplication)) {
            problems.add("LOAN_A_25");
        }
        if (rule26Amount(loanApplication)) {
            problems.add("LOAN_A_26");
        }
        if (rule27LimitAmount(loanApplication)) {
            problems.add("LOAN_A_27");
        }
        if (rule28FeeAmount(loanApplication)) {
            problems.add("LOAN_A_28");
        }
        if (rule29Term(loanApplication)) {
            problems.add("LOAN_A_29");
        }
        if (rule30Priority(loanApplication)) {
            problems.add("LOAN_A_30");
        }
        if (rule31Attempts(loanApplication)) {
            problems.add("LOAN_A_31");
        }
        if (rule32RatePercent(loanApplication)) {
            problems.add("LOAN_A_32");
        }
        if (rule33Score(loanApplication)) {
            problems.add("LOAN_A_33");
        }
        if (rule34Amount(loanApplication)) {
            problems.add("LOAN_A_34");
        }
        if (rule35LimitAmount(loanApplication)) {
            problems.add("LOAN_A_35");
        }
        if (rule36FeeAmount(loanApplication)) {
            problems.add("LOAN_A_36");
        }
        if (rule37Term(loanApplication)) {
            problems.add("LOAN_A_37");
        }
        if (rule38Priority(loanApplication)) {
            problems.add("LOAN_A_38");
        }
        if (rule39Attempts(loanApplication)) {
            problems.add("LOAN_A_39");
        }
        if (rule40RatePercent(loanApplication)) {
            problems.add("LOAN_A_40");
        }
        if (rule41Score(loanApplication)) {
            problems.add("LOAN_A_41");
        }
        if (rule42Amount(loanApplication)) {
            problems.add("LOAN_A_42");
        }
        if (rule43LimitAmount(loanApplication)) {
            problems.add("LOAN_A_43");
        }
        if (rule44FeeAmount(loanApplication)) {
            problems.add("LOAN_A_44");
        }
        if (rule45Term(loanApplication)) {
            problems.add("LOAN_A_45");
        }
        if (rule46Priority(loanApplication)) {
            problems.add("LOAN_A_46");
        }
        if (rule47Attempts(loanApplication)) {
            problems.add("LOAN_A_47");
        }
        if (rule48RatePercent(loanApplication)) {
            problems.add("LOAN_A_48");
        }
        if (rule49Score(loanApplication)) {
            problems.add("LOAN_A_49");
        }
        if (rule50Amount(loanApplication)) {
            problems.add("LOAN_A_50");
        }
        if (rule51LimitAmount(loanApplication)) {
            problems.add("LOAN_A_51");
        }
        if (rule52FeeAmount(loanApplication)) {
            problems.add("LOAN_A_52");
        }
        if (rule53Term(loanApplication)) {
            problems.add("LOAN_A_53");
        }
        if (rule54Priority(loanApplication)) {
            problems.add("LOAN_A_54");
        }
        if (rule55Attempts(loanApplication)) {
            problems.add("LOAN_A_55");
        }
        if (rule56RatePercent(loanApplication)) {
            problems.add("LOAN_A_56");
        }
        if (rule57Score(loanApplication)) {
            problems.add("LOAN_A_57");
        }
        if (rule58Amount(loanApplication)) {
            problems.add("LOAN_A_58");
        }
        if (rule59LimitAmount(loanApplication)) {
            problems.add("LOAN_A_59");
        }
        if (rule60FeeAmount(loanApplication)) {
            problems.add("LOAN_A_60");
        }
        if (rule61Term(loanApplication)) {
            problems.add("LOAN_A_61");
        }
        if (rule62Priority(loanApplication)) {
            problems.add("LOAN_A_62");
        }
        if (rule63Attempts(loanApplication)) {
            problems.add("LOAN_A_63");
        }
        if (rule64RatePercent(loanApplication)) {
            problems.add("LOAN_A_64");
        }
        if (rule65Score(loanApplication)) {
            problems.add("LOAN_A_65");
        }
        if (rule66Amount(loanApplication)) {
            problems.add("LOAN_A_66");
        }
        if (rule67LimitAmount(loanApplication)) {
            problems.add("LOAN_A_67");
        }
        if (rule68FeeAmount(loanApplication)) {
            problems.add("LOAN_A_68");
        }
        if (rule69Term(loanApplication)) {
            problems.add("LOAN_A_69");
        }
        if (rule70Priority(loanApplication)) {
            problems.add("LOAN_A_70");
        }
        if (rule71Attempts(loanApplication)) {
            problems.add("LOAN_A_71");
        }
        if (rule72RatePercent(loanApplication)) {
            problems.add("LOAN_A_72");
        }
        if (rule73Score(loanApplication)) {
            problems.add("LOAN_A_73");
        }
        if (rule74Amount(loanApplication)) {
            problems.add("LOAN_A_74");
        }
        if (rule75LimitAmount(loanApplication)) {
            problems.add("LOAN_A_75");
        }
        if (rule76FeeAmount(loanApplication)) {
            problems.add("LOAN_A_76");
        }
        if (rule77Term(loanApplication)) {
            problems.add("LOAN_A_77");
        }
        if (rule78Priority(loanApplication)) {
            problems.add("LOAN_A_78");
        }
        if (rule79Attempts(loanApplication)) {
            problems.add("LOAN_A_79");
        }
        if (rule80RatePercent(loanApplication)) {
            problems.add("LOAN_A_80");
        }
        if (rule81Score(loanApplication)) {
            problems.add("LOAN_A_81");
        }
        if (rule82Amount(loanApplication)) {
            problems.add("LOAN_A_82");
        }
        if (rule83LimitAmount(loanApplication)) {
            problems.add("LOAN_A_83");
        }
        if (rule84FeeAmount(loanApplication)) {
            problems.add("LOAN_A_84");
        }
        if (rule85Term(loanApplication)) {
            problems.add("LOAN_A_85");
        }
        if (rule86Priority(loanApplication)) {
            problems.add("LOAN_A_86");
        }
        if (rule87Attempts(loanApplication)) {
            problems.add("LOAN_A_87");
        }
        if (rule88RatePercent(loanApplication)) {
            problems.add("LOAN_A_88");
        }
        if (rule89Score(loanApplication)) {
            problems.add("LOAN_A_89");
        }
        if (rule90Amount(loanApplication)) {
            problems.add("LOAN_A_90");
        }
        if (rule91LimitAmount(loanApplication)) {
            problems.add("LOAN_A_91");
        }
        if (rule92FeeAmount(loanApplication)) {
            problems.add("LOAN_A_92");
        }
        if (rule93Term(loanApplication)) {
            problems.add("LOAN_A_93");
        }
        if (rule94Priority(loanApplication)) {
            problems.add("LOAN_A_94");
        }
        if (rule95Attempts(loanApplication)) {
            problems.add("LOAN_A_95");
        }
        if (rule96RatePercent(loanApplication)) {
            problems.add("LOAN_A_96");
        }
        if (rule97Score(loanApplication)) {
            problems.add("LOAN_A_97");
        }
        if (rule98Amount(loanApplication)) {
            problems.add("LOAN_A_98");
        }
        return problems;
    }

    /** LOAN_A_01: score >= 16. */
    boolean rule1Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 16;
    }

    /** LOAN_A_02: amount > 2500. */
    boolean rule2Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LOAN_A_03: limitAmount > 500. */
    boolean rule3LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LOAN_A_04: feeAmount >= 1000. */
    boolean rule4FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LOAN_A_05: term > 36. */
    boolean rule5Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 36;
    }

    /** LOAN_A_06: priority >= 35. */
    boolean rule6Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 35;
    }

    /** LOAN_A_07: attempts >= 17. */
    boolean rule7Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 17;
    }

    /** LOAN_A_08: ratePercent >= 7.89. */
    boolean rule8RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("7.89")) >= 0;
    }

    /** LOAN_A_09: score < 4. */
    boolean rule9Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 4;
    }

    /** LOAN_A_10: amount < 1000. */
    boolean rule10Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LOAN_A_11: limitAmount > 2500. */
    boolean rule11LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LOAN_A_12: feeAmount < 10000. */
    boolean rule12FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LOAN_A_13: term >= 14. */
    boolean rule13Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 14;
    }

    /** LOAN_A_14: priority < 18. */
    boolean rule14Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 18;
    }

    /** LOAN_A_15: attempts < 33. */
    boolean rule15Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 33;
    }

    /** LOAN_A_16: ratePercent >= 18.29. */
    boolean rule16RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("18.29")) >= 0;
    }

    /** LOAN_A_17: score > 29. */
    boolean rule17Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 29;
    }

    /** LOAN_A_18: amount >= 2500. */
    boolean rule18Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LOAN_A_19: limitAmount < 2500. */
    boolean rule19LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_20: feeAmount >= 500. */
    boolean rule20FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LOAN_A_21: term >= 38. */
    boolean rule21Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 38;
    }

    /** LOAN_A_22: priority < 7. */
    boolean rule22Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 7;
    }

    /** LOAN_A_23: attempts > 4. */
    boolean rule23Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 4;
    }

    /** LOAN_A_24: ratePercent > 14.37. */
    boolean rule24RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("14.37")) > 0;
    }

    /** LOAN_A_25: score >= 10. */
    boolean rule25Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 10;
    }

    /** LOAN_A_26: amount > 1000. */
    boolean rule26Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LOAN_A_27: limitAmount >= 5000. */
    boolean rule27LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LOAN_A_28: feeAmount < 2500. */
    boolean rule28FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_29: term >= 19. */
    boolean rule29Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 19;
    }

    /** LOAN_A_30: priority < 32. */
    boolean rule30Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 32;
    }

    /** LOAN_A_31: attempts > 21. */
    boolean rule31Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 21;
    }

    /** LOAN_A_32: ratePercent > 16.04. */
    boolean rule32RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("16.04")) > 0;
    }

    /** LOAN_A_33: score >= 6. */
    boolean rule33Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 6;
    }

    /** LOAN_A_34: amount < 25000. */
    boolean rule34Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_35: limitAmount < 250. */
    boolean rule35LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_36: feeAmount < 500. */
    boolean rule36FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LOAN_A_37: term < 36. */
    boolean rule37Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 36;
    }

    /** LOAN_A_38: priority < 29. */
    boolean rule38Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 29;
    }

    /** LOAN_A_39: attempts > 40. */
    boolean rule39Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 40;
    }

    /** LOAN_A_40: ratePercent < 13.81. */
    boolean rule40RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("13.81")) < 0;
    }

    /** LOAN_A_41: score < 19. */
    boolean rule41Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 19;
    }

    /** LOAN_A_42: amount < 2500. */
    boolean rule42Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_43: limitAmount >= 1000. */
    boolean rule43LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LOAN_A_44: feeAmount >= 10000. */
    boolean rule44FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LOAN_A_45: term >= 3. */
    boolean rule45Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 3;
    }

    /** LOAN_A_46: priority >= 21. */
    boolean rule46Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 21;
    }

    /** LOAN_A_47: attempts < 13. */
    boolean rule47Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 13;
    }

    /** LOAN_A_48: ratePercent < 10.39. */
    boolean rule48RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("10.39")) < 0;
    }

    /** LOAN_A_49: score > 12. */
    boolean rule49Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 12;
    }

    /** LOAN_A_50: amount < 500. */
    boolean rule50Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LOAN_A_51: limitAmount >= 10000. */
    boolean rule51LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LOAN_A_52: feeAmount < 2500. */
    boolean rule52FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_53: term >= 7. */
    boolean rule53Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 7;
    }

    /** LOAN_A_54: priority < 18. */
    boolean rule54Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 18;
    }

    /** LOAN_A_55: attempts >= 33. */
    boolean rule55Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 33;
    }

    /** LOAN_A_56: ratePercent > 12.5. */
    boolean rule56RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("12.5")) > 0;
    }

    /** LOAN_A_57: score < 8. */
    boolean rule57Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 8;
    }

    /** LOAN_A_58: amount >= 2500. */
    boolean rule58Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LOAN_A_59: limitAmount > 2500. */
    boolean rule59LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LOAN_A_60: feeAmount < 500. */
    boolean rule60FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LOAN_A_61: term < 25. */
    boolean rule61Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 25;
    }

    /** LOAN_A_62: priority >= 21. */
    boolean rule62Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 21;
    }

    /** LOAN_A_63: attempts > 39. */
    boolean rule63Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 39;
    }

    /** LOAN_A_64: ratePercent < 9.32. */
    boolean rule64RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("9.32")) < 0;
    }

    /** LOAN_A_65: score >= 14. */
    boolean rule65Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 14;
    }

    /** LOAN_A_66: amount > 25000. */
    boolean rule66Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LOAN_A_67: limitAmount < 1000. */
    boolean rule67LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LOAN_A_68: feeAmount < 250. */
    boolean rule68FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_69: term < 24. */
    boolean rule69Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 24;
    }

    /** LOAN_A_70: priority > 39. */
    boolean rule70Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 39;
    }

    /** LOAN_A_71: attempts >= 6. */
    boolean rule71Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 6;
    }

    /** LOAN_A_72: ratePercent < 10.56. */
    boolean rule72RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("10.56")) < 0;
    }

    /** LOAN_A_73: score >= 17. */
    boolean rule73Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 17;
    }

    /** LOAN_A_74: amount >= 1000. */
    boolean rule74Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LOAN_A_75: limitAmount < 2500. */
    boolean rule75LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_76: feeAmount > 500. */
    boolean rule76FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LOAN_A_77: term < 14. */
    boolean rule77Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 14;
    }

    /** LOAN_A_78: priority < 22. */
    boolean rule78Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 22;
    }

    /** LOAN_A_79: attempts < 36. */
    boolean rule79Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 36;
    }

    /** LOAN_A_80: ratePercent > 2.54. */
    boolean rule80RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("2.54")) > 0;
    }

    /** LOAN_A_81: score > 32. */
    boolean rule81Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 32;
    }

    /** LOAN_A_82: amount >= 2500. */
    boolean rule82Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LOAN_A_83: limitAmount < 10000. */
    boolean rule83LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LOAN_A_84: feeAmount > 500. */
    boolean rule84FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LOAN_A_85: term < 26. */
    boolean rule85Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 26;
    }

    /** LOAN_A_86: priority >= 37. */
    boolean rule86Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 37;
    }

    /** LOAN_A_87: attempts < 33. */
    boolean rule87Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 33;
    }

    /** LOAN_A_88: ratePercent > 15.75. */
    boolean rule88RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("15.75")) > 0;
    }

    /** LOAN_A_89: score > 36. */
    boolean rule89Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 36;
    }

    /** LOAN_A_90: amount < 500. */
    boolean rule90Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LOAN_A_91: limitAmount >= 25000. */
    boolean rule91LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LOAN_A_92: feeAmount > 5000. */
    boolean rule92FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LOAN_A_93: term < 22. */
    boolean rule93Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 22;
    }

    /** LOAN_A_94: priority > 30. */
    boolean rule94Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 30;
    }

    /** LOAN_A_95: attempts > 20. */
    boolean rule95Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 20;
    }

    /** LOAN_A_96: ratePercent > 24.61. */
    boolean rule96RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("24.61")) > 0;
    }

    /** LOAN_A_97: score < 6. */
    boolean rule97Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 6;
    }

    /** LOAN_A_98: amount < 2500. */
    boolean rule98Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}

package com.ovenstead.lending.adapter3.service;

import com.ovenstead.lending.adapter3.domain.LoanApplication;
import com.ovenstead.lending.adapter3.repository.LoanApplicationRepository;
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
        if (rule1Amount(loanApplication)) {
            problems.add("LOAN_A_01");
        }
        if (rule2RatePercent(loanApplication)) {
            problems.add("LOAN_A_02");
        }
        if (rule3Attempts(loanApplication)) {
            problems.add("LOAN_A_03");
        }
        if (rule4FeeAmount(loanApplication)) {
            problems.add("LOAN_A_04");
        }
        if (rule5Term(loanApplication)) {
            problems.add("LOAN_A_05");
        }
        if (rule6Score(loanApplication)) {
            problems.add("LOAN_A_06");
        }
        if (rule7Priority(loanApplication)) {
            problems.add("LOAN_A_07");
        }
        if (rule8LimitAmount(loanApplication)) {
            problems.add("LOAN_A_08");
        }
        if (rule9Amount(loanApplication)) {
            problems.add("LOAN_A_09");
        }
        if (rule10RatePercent(loanApplication)) {
            problems.add("LOAN_A_10");
        }
        if (rule11Attempts(loanApplication)) {
            problems.add("LOAN_A_11");
        }
        if (rule12FeeAmount(loanApplication)) {
            problems.add("LOAN_A_12");
        }
        if (rule13Term(loanApplication)) {
            problems.add("LOAN_A_13");
        }
        if (rule14Score(loanApplication)) {
            problems.add("LOAN_A_14");
        }
        if (rule15Priority(loanApplication)) {
            problems.add("LOAN_A_15");
        }
        if (rule16LimitAmount(loanApplication)) {
            problems.add("LOAN_A_16");
        }
        if (rule17Amount(loanApplication)) {
            problems.add("LOAN_A_17");
        }
        if (rule18RatePercent(loanApplication)) {
            problems.add("LOAN_A_18");
        }
        if (rule19Attempts(loanApplication)) {
            problems.add("LOAN_A_19");
        }
        if (rule20FeeAmount(loanApplication)) {
            problems.add("LOAN_A_20");
        }
        if (rule21Term(loanApplication)) {
            problems.add("LOAN_A_21");
        }
        if (rule22Score(loanApplication)) {
            problems.add("LOAN_A_22");
        }
        if (rule23Priority(loanApplication)) {
            problems.add("LOAN_A_23");
        }
        if (rule24LimitAmount(loanApplication)) {
            problems.add("LOAN_A_24");
        }
        if (rule25Amount(loanApplication)) {
            problems.add("LOAN_A_25");
        }
        if (rule26RatePercent(loanApplication)) {
            problems.add("LOAN_A_26");
        }
        if (rule27Attempts(loanApplication)) {
            problems.add("LOAN_A_27");
        }
        if (rule28FeeAmount(loanApplication)) {
            problems.add("LOAN_A_28");
        }
        if (rule29Term(loanApplication)) {
            problems.add("LOAN_A_29");
        }
        if (rule30Score(loanApplication)) {
            problems.add("LOAN_A_30");
        }
        if (rule31Priority(loanApplication)) {
            problems.add("LOAN_A_31");
        }
        if (rule32LimitAmount(loanApplication)) {
            problems.add("LOAN_A_32");
        }
        if (rule33Amount(loanApplication)) {
            problems.add("LOAN_A_33");
        }
        if (rule34RatePercent(loanApplication)) {
            problems.add("LOAN_A_34");
        }
        if (rule35Attempts(loanApplication)) {
            problems.add("LOAN_A_35");
        }
        if (rule36FeeAmount(loanApplication)) {
            problems.add("LOAN_A_36");
        }
        if (rule37Term(loanApplication)) {
            problems.add("LOAN_A_37");
        }
        if (rule38Score(loanApplication)) {
            problems.add("LOAN_A_38");
        }
        if (rule39Priority(loanApplication)) {
            problems.add("LOAN_A_39");
        }
        if (rule40LimitAmount(loanApplication)) {
            problems.add("LOAN_A_40");
        }
        if (rule41Amount(loanApplication)) {
            problems.add("LOAN_A_41");
        }
        if (rule42RatePercent(loanApplication)) {
            problems.add("LOAN_A_42");
        }
        if (rule43Attempts(loanApplication)) {
            problems.add("LOAN_A_43");
        }
        if (rule44FeeAmount(loanApplication)) {
            problems.add("LOAN_A_44");
        }
        if (rule45Term(loanApplication)) {
            problems.add("LOAN_A_45");
        }
        if (rule46Score(loanApplication)) {
            problems.add("LOAN_A_46");
        }
        if (rule47Priority(loanApplication)) {
            problems.add("LOAN_A_47");
        }
        if (rule48LimitAmount(loanApplication)) {
            problems.add("LOAN_A_48");
        }
        if (rule49Amount(loanApplication)) {
            problems.add("LOAN_A_49");
        }
        if (rule50RatePercent(loanApplication)) {
            problems.add("LOAN_A_50");
        }
        if (rule51Attempts(loanApplication)) {
            problems.add("LOAN_A_51");
        }
        if (rule52FeeAmount(loanApplication)) {
            problems.add("LOAN_A_52");
        }
        if (rule53Term(loanApplication)) {
            problems.add("LOAN_A_53");
        }
        if (rule54Score(loanApplication)) {
            problems.add("LOAN_A_54");
        }
        if (rule55Priority(loanApplication)) {
            problems.add("LOAN_A_55");
        }
        if (rule56LimitAmount(loanApplication)) {
            problems.add("LOAN_A_56");
        }
        if (rule57Amount(loanApplication)) {
            problems.add("LOAN_A_57");
        }
        if (rule58RatePercent(loanApplication)) {
            problems.add("LOAN_A_58");
        }
        if (rule59Attempts(loanApplication)) {
            problems.add("LOAN_A_59");
        }
        if (rule60FeeAmount(loanApplication)) {
            problems.add("LOAN_A_60");
        }
        if (rule61Term(loanApplication)) {
            problems.add("LOAN_A_61");
        }
        if (rule62Score(loanApplication)) {
            problems.add("LOAN_A_62");
        }
        if (rule63Priority(loanApplication)) {
            problems.add("LOAN_A_63");
        }
        if (rule64LimitAmount(loanApplication)) {
            problems.add("LOAN_A_64");
        }
        if (rule65Amount(loanApplication)) {
            problems.add("LOAN_A_65");
        }
        if (rule66RatePercent(loanApplication)) {
            problems.add("LOAN_A_66");
        }
        if (rule67Attempts(loanApplication)) {
            problems.add("LOAN_A_67");
        }
        if (rule68FeeAmount(loanApplication)) {
            problems.add("LOAN_A_68");
        }
        if (rule69Term(loanApplication)) {
            problems.add("LOAN_A_69");
        }
        if (rule70Score(loanApplication)) {
            problems.add("LOAN_A_70");
        }
        if (rule71Priority(loanApplication)) {
            problems.add("LOAN_A_71");
        }
        if (rule72LimitAmount(loanApplication)) {
            problems.add("LOAN_A_72");
        }
        if (rule73Amount(loanApplication)) {
            problems.add("LOAN_A_73");
        }
        if (rule74RatePercent(loanApplication)) {
            problems.add("LOAN_A_74");
        }
        if (rule75Attempts(loanApplication)) {
            problems.add("LOAN_A_75");
        }
        if (rule76FeeAmount(loanApplication)) {
            problems.add("LOAN_A_76");
        }
        if (rule77Term(loanApplication)) {
            problems.add("LOAN_A_77");
        }
        if (rule78Score(loanApplication)) {
            problems.add("LOAN_A_78");
        }
        if (rule79Priority(loanApplication)) {
            problems.add("LOAN_A_79");
        }
        if (rule80LimitAmount(loanApplication)) {
            problems.add("LOAN_A_80");
        }
        if (rule81Amount(loanApplication)) {
            problems.add("LOAN_A_81");
        }
        if (rule82RatePercent(loanApplication)) {
            problems.add("LOAN_A_82");
        }
        if (rule83Attempts(loanApplication)) {
            problems.add("LOAN_A_83");
        }
        if (rule84FeeAmount(loanApplication)) {
            problems.add("LOAN_A_84");
        }
        if (rule85Term(loanApplication)) {
            problems.add("LOAN_A_85");
        }
        if (rule86Score(loanApplication)) {
            problems.add("LOAN_A_86");
        }
        if (rule87Priority(loanApplication)) {
            problems.add("LOAN_A_87");
        }
        if (rule88LimitAmount(loanApplication)) {
            problems.add("LOAN_A_88");
        }
        if (rule89Amount(loanApplication)) {
            problems.add("LOAN_A_89");
        }
        if (rule90RatePercent(loanApplication)) {
            problems.add("LOAN_A_90");
        }
        if (rule91Attempts(loanApplication)) {
            problems.add("LOAN_A_91");
        }
        if (rule92FeeAmount(loanApplication)) {
            problems.add("LOAN_A_92");
        }
        if (rule93Term(loanApplication)) {
            problems.add("LOAN_A_93");
        }
        if (rule94Score(loanApplication)) {
            problems.add("LOAN_A_94");
        }
        if (rule95Priority(loanApplication)) {
            problems.add("LOAN_A_95");
        }
        if (rule96LimitAmount(loanApplication)) {
            problems.add("LOAN_A_96");
        }
        if (rule97Amount(loanApplication)) {
            problems.add("LOAN_A_97");
        }
        if (rule98RatePercent(loanApplication)) {
            problems.add("LOAN_A_98");
        }
        return problems;
    }

    /** LOAN_A_01: amount > 10000. */
    boolean rule1Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LOAN_A_02: ratePercent > 0.59. */
    boolean rule2RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("0.59")) > 0;
    }

    /** LOAN_A_03: attempts > 36. */
    boolean rule3Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 36;
    }

    /** LOAN_A_04: feeAmount >= 1000. */
    boolean rule4FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LOAN_A_05: term < 22. */
    boolean rule5Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 22;
    }

    /** LOAN_A_06: score >= 35. */
    boolean rule6Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 35;
    }

    /** LOAN_A_07: priority >= 32. */
    boolean rule7Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 32;
    }

    /** LOAN_A_08: limitAmount > 250. */
    boolean rule8LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LOAN_A_09: amount >= 2500. */
    boolean rule9Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LOAN_A_10: ratePercent > 26.9. */
    boolean rule10RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("26.9")) > 0;
    }

    /** LOAN_A_11: attempts >= 31. */
    boolean rule11Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 31;
    }

    /** LOAN_A_12: feeAmount < 5000. */
    boolean rule12FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LOAN_A_13: term > 16. */
    boolean rule13Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 16;
    }

    /** LOAN_A_14: score < 22. */
    boolean rule14Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 22;
    }

    /** LOAN_A_15: priority >= 5. */
    boolean rule15Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 5;
    }

    /** LOAN_A_16: limitAmount < 25000. */
    boolean rule16LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_17: amount < 250. */
    boolean rule17Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_18: ratePercent >= 21.45. */
    boolean rule18RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("21.45")) >= 0;
    }

    /** LOAN_A_19: attempts < 30. */
    boolean rule19Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 30;
    }

    /** LOAN_A_20: feeAmount >= 5000. */
    boolean rule20FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LOAN_A_21: term > 21. */
    boolean rule21Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 21;
    }

    /** LOAN_A_22: score > 10. */
    boolean rule22Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 10;
    }

    /** LOAN_A_23: priority > 40. */
    boolean rule23Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 40;
    }

    /** LOAN_A_24: limitAmount < 5000. */
    boolean rule24LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LOAN_A_25: amount >= 250. */
    boolean rule25Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LOAN_A_26: ratePercent > 27.03. */
    boolean rule26RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("27.03")) > 0;
    }

    /** LOAN_A_27: attempts > 26. */
    boolean rule27Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 26;
    }

    /** LOAN_A_28: feeAmount >= 500. */
    boolean rule28FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LOAN_A_29: term >= 36. */
    boolean rule29Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 36;
    }

    /** LOAN_A_30: score >= 13. */
    boolean rule30Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 13;
    }

    /** LOAN_A_31: priority > 29. */
    boolean rule31Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 29;
    }

    /** LOAN_A_32: limitAmount < 250. */
    boolean rule32LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_33: amount >= 10000. */
    boolean rule33Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LOAN_A_34: ratePercent > 12.85. */
    boolean rule34RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("12.85")) > 0;
    }

    /** LOAN_A_35: attempts < 30. */
    boolean rule35Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 30;
    }

    /** LOAN_A_36: feeAmount < 250. */
    boolean rule36FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LOAN_A_37: term >= 19. */
    boolean rule37Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 19;
    }

    /** LOAN_A_38: score < 29. */
    boolean rule38Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 29;
    }

    /** LOAN_A_39: priority >= 12. */
    boolean rule39Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 12;
    }

    /** LOAN_A_40: limitAmount < 2500. */
    boolean rule40LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_41: amount >= 1000. */
    boolean rule41Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LOAN_A_42: ratePercent > 26.82. */
    boolean rule42RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("26.82")) > 0;
    }

    /** LOAN_A_43: attempts >= 7. */
    boolean rule43Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 7;
    }

    /** LOAN_A_44: feeAmount > 250. */
    boolean rule44FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LOAN_A_45: term < 33. */
    boolean rule45Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 33;
    }

    /** LOAN_A_46: score < 13. */
    boolean rule46Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 13;
    }

    /** LOAN_A_47: priority > 15. */
    boolean rule47Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 15;
    }

    /** LOAN_A_48: limitAmount < 10000. */
    boolean rule48LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LOAN_A_49: amount < 25000. */
    boolean rule49Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_50: ratePercent < 1.27. */
    boolean rule50RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("1.27")) < 0;
    }

    /** LOAN_A_51: attempts < 26. */
    boolean rule51Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 26;
    }

    /** LOAN_A_52: feeAmount > 2500. */
    boolean rule52FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LOAN_A_53: term >= 38. */
    boolean rule53Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 38;
    }

    /** LOAN_A_54: score > 18. */
    boolean rule54Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 18;
    }

    /** LOAN_A_55: priority < 19. */
    boolean rule55Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 19;
    }

    /** LOAN_A_56: limitAmount > 250. */
    boolean rule56LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LOAN_A_57: amount < 25000. */
    boolean rule57Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_58: ratePercent < 17.51. */
    boolean rule58RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("17.51")) < 0;
    }

    /** LOAN_A_59: attempts < 25. */
    boolean rule59Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 25;
    }

    /** LOAN_A_60: feeAmount >= 25000. */
    boolean rule60FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LOAN_A_61: term >= 17. */
    boolean rule61Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 17;
    }

    /** LOAN_A_62: score < 23. */
    boolean rule62Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 23;
    }

    /** LOAN_A_63: priority < 26. */
    boolean rule63Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 26;
    }

    /** LOAN_A_64: limitAmount < 25000. */
    boolean rule64LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_65: amount >= 25000. */
    boolean rule65Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LOAN_A_66: ratePercent > 19.77. */
    boolean rule66RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("19.77")) > 0;
    }

    /** LOAN_A_67: attempts > 26. */
    boolean rule67Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 26;
    }

    /** LOAN_A_68: feeAmount >= 2500. */
    boolean rule68FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LOAN_A_69: term < 17. */
    boolean rule69Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 17;
    }

    /** LOAN_A_70: score < 15. */
    boolean rule70Score(LoanApplication loanApplication) {
        return loanApplication.getScore() < 15;
    }

    /** LOAN_A_71: priority > 30. */
    boolean rule71Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 30;
    }

    /** LOAN_A_72: limitAmount < 1000. */
    boolean rule72LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LOAN_A_73: amount < 10000. */
    boolean rule73Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LOAN_A_74: ratePercent < 29.7. */
    boolean rule74RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("29.7")) < 0;
    }

    /** LOAN_A_75: attempts > 13. */
    boolean rule75Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 13;
    }

    /** LOAN_A_76: feeAmount >= 10000. */
    boolean rule76FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LOAN_A_77: term >= 38. */
    boolean rule77Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 38;
    }

    /** LOAN_A_78: score >= 14. */
    boolean rule78Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 14;
    }

    /** LOAN_A_79: priority > 31. */
    boolean rule79Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 31;
    }

    /** LOAN_A_80: limitAmount > 25000. */
    boolean rule80LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LOAN_A_81: amount < 5000. */
    boolean rule81Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LOAN_A_82: ratePercent >= 27.26. */
    boolean rule82RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("27.26")) >= 0;
    }

    /** LOAN_A_83: attempts < 5. */
    boolean rule83Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 5;
    }

    /** LOAN_A_84: feeAmount < 500. */
    boolean rule84FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LOAN_A_85: term > 13. */
    boolean rule85Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 13;
    }

    /** LOAN_A_86: score >= 16. */
    boolean rule86Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 16;
    }

    /** LOAN_A_87: priority < 26. */
    boolean rule87Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 26;
    }

    /** LOAN_A_88: limitAmount > 250. */
    boolean rule88LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LOAN_A_89: amount < 25000. */
    boolean rule89Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LOAN_A_90: ratePercent >= 28.15. */
    boolean rule90RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("28.15")) >= 0;
    }

    /** LOAN_A_91: attempts < 22. */
    boolean rule91Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() < 22;
    }

    /** LOAN_A_92: feeAmount < 2500. */
    boolean rule92FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_93: term >= 34. */
    boolean rule93Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() >= 34;
    }

    /** LOAN_A_94: score >= 5. */
    boolean rule94Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 5;
    }

    /** LOAN_A_95: priority >= 26. */
    boolean rule95Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() >= 26;
    }

    /** LOAN_A_96: limitAmount > 10000. */
    boolean rule96LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LOAN_A_97: amount > 500. */
    boolean rule97Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LOAN_A_98: ratePercent > 26.9. */
    boolean rule98RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("26.9")) > 0;
    }
}

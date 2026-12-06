package com.ovenstead.fx.batch2.service;

import com.ovenstead.fx.batch2.domain.CurrencyPair;
import com.ovenstead.fx.batch2.repository.CurrencyPairRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CurrencyPair. Thresholds agreed with the fx product owner. */
public class CurrencyPairService {

    private final CurrencyPairRepository repository;

    public CurrencyPairService(CurrencyPairRepository repository) {
        this.repository = repository;
    }

    public CurrencyPair create(CurrencyPair currencyPair) {
        List<String> problems = validate(currencyPair);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(currencyPair);
    }

    public List<String> validate(CurrencyPair currencyPair) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2RatePercent(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Attempts(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4LimitAmount(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5Amount(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6Term(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7FeeAmount(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8Priority(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Score(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10RatePercent(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Attempts(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12LimitAmount(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13Amount(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14Term(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15FeeAmount(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16Priority(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Score(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18RatePercent(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Attempts(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20LimitAmount(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21Amount(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22Term(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23FeeAmount(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24Priority(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Score(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26RatePercent(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Attempts(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28LimitAmount(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29Amount(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30Term(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31FeeAmount(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32Priority(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Score(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34RatePercent(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35Attempts(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36LimitAmount(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37Amount(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38Term(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39FeeAmount(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40Priority(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Score(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42RatePercent(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43Attempts(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44LimitAmount(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45Amount(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46Term(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47FeeAmount(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48Priority(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Score(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50RatePercent(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51Attempts(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52LimitAmount(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53Amount(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54Term(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55FeeAmount(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56Priority(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Score(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58RatePercent(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59Attempts(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60LimitAmount(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61Amount(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62Term(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63FeeAmount(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64Priority(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Score(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66RatePercent(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67Attempts(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68LimitAmount(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69Amount(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70Term(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71FeeAmount(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72Priority(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Score(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74RatePercent(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75Attempts(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76LimitAmount(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77Amount(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78Term(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79FeeAmount(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80Priority(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Score(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82RatePercent(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83Attempts(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84LimitAmount(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85Amount(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86Term(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87FeeAmount(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88Priority(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Score(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90RatePercent(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91Attempts(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92LimitAmount(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93Amount(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94Term(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95FeeAmount(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96Priority(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Score(currencyPair)) {
            problems.add("CURREN_97");
        }
        return problems;
    }

    /** CURREN_01: score > 12. */
    boolean rule1Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 12;
    }

    /** CURREN_02: ratePercent >= 11.33. */
    boolean rule2RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("11.33")) >= 0;
    }

    /** CURREN_03: attempts < 10. */
    boolean rule3Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 10;
    }

    /** CURREN_04: limitAmount < 2500. */
    boolean rule4LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_05: amount > 1000. */
    boolean rule5Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_06: term > 39. */
    boolean rule6Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 39;
    }

    /** CURREN_07: feeAmount > 250. */
    boolean rule7FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_08: priority < 31. */
    boolean rule8Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 31;
    }

    /** CURREN_09: score >= 34. */
    boolean rule9Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 34;
    }

    /** CURREN_10: ratePercent > 26.41. */
    boolean rule10RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("26.41")) > 0;
    }

    /** CURREN_11: attempts < 13. */
    boolean rule11Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 13;
    }

    /** CURREN_12: limitAmount >= 2500. */
    boolean rule12LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_13: amount > 1000. */
    boolean rule13Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_14: term > 23. */
    boolean rule14Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 23;
    }

    /** CURREN_15: feeAmount >= 10000. */
    boolean rule15FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_16: priority > 22. */
    boolean rule16Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 22;
    }

    /** CURREN_17: score >= 39. */
    boolean rule17Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 39;
    }

    /** CURREN_18: ratePercent >= 20.01. */
    boolean rule18RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.01")) >= 0;
    }

    /** CURREN_19: attempts >= 28. */
    boolean rule19Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 28;
    }

    /** CURREN_20: limitAmount < 250. */
    boolean rule20LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_21: amount >= 5000. */
    boolean rule21Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_22: term >= 37. */
    boolean rule22Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 37;
    }

    /** CURREN_23: feeAmount >= 10000. */
    boolean rule23FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_24: priority > 26. */
    boolean rule24Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 26;
    }

    /** CURREN_25: score > 13. */
    boolean rule25Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 13;
    }

    /** CURREN_26: ratePercent > 29.31. */
    boolean rule26RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("29.31")) > 0;
    }

    /** CURREN_27: attempts > 25. */
    boolean rule27Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 25;
    }

    /** CURREN_28: limitAmount < 10000. */
    boolean rule28LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_29: amount >= 25000. */
    boolean rule29Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_30: term >= 17. */
    boolean rule30Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 17;
    }

    /** CURREN_31: feeAmount >= 1000. */
    boolean rule31FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_32: priority < 39. */
    boolean rule32Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 39;
    }

    /** CURREN_33: score >= 8. */
    boolean rule33Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 8;
    }

    /** CURREN_34: ratePercent >= 3.36. */
    boolean rule34RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("3.36")) >= 0;
    }

    /** CURREN_35: attempts < 28. */
    boolean rule35Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 28;
    }

    /** CURREN_36: limitAmount < 25000. */
    boolean rule36LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_37: amount < 10000. */
    boolean rule37Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_38: term >= 30. */
    boolean rule38Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 30;
    }

    /** CURREN_39: feeAmount > 2500. */
    boolean rule39FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_40: priority >= 23. */
    boolean rule40Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 23;
    }

    /** CURREN_41: score >= 20. */
    boolean rule41Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 20;
    }

    /** CURREN_42: ratePercent < 6.65. */
    boolean rule42RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("6.65")) < 0;
    }

    /** CURREN_43: attempts >= 34. */
    boolean rule43Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 34;
    }

    /** CURREN_44: limitAmount < 5000. */
    boolean rule44LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_45: amount < 2500. */
    boolean rule45Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_46: term > 35. */
    boolean rule46Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 35;
    }

    /** CURREN_47: feeAmount >= 250. */
    boolean rule47FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_48: priority < 2. */
    boolean rule48Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 2;
    }

    /** CURREN_49: score >= 40. */
    boolean rule49Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 40;
    }

    /** CURREN_50: ratePercent < 20.45. */
    boolean rule50RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.45")) < 0;
    }

    /** CURREN_51: attempts < 15. */
    boolean rule51Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 15;
    }

    /** CURREN_52: limitAmount >= 5000. */
    boolean rule52LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_53: amount >= 500. */
    boolean rule53Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_54: term > 2. */
    boolean rule54Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 2;
    }

    /** CURREN_55: feeAmount < 25000. */
    boolean rule55FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_56: priority < 31. */
    boolean rule56Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 31;
    }

    /** CURREN_57: score > 23. */
    boolean rule57Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 23;
    }

    /** CURREN_58: ratePercent < 1.9. */
    boolean rule58RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("1.9")) < 0;
    }

    /** CURREN_59: attempts >= 15. */
    boolean rule59Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 15;
    }

    /** CURREN_60: limitAmount >= 1000. */
    boolean rule60LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_61: amount > 10000. */
    boolean rule61Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_62: term < 19. */
    boolean rule62Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 19;
    }

    /** CURREN_63: feeAmount < 2500. */
    boolean rule63FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_64: priority >= 18. */
    boolean rule64Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 18;
    }

    /** CURREN_65: score < 29. */
    boolean rule65Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 29;
    }

    /** CURREN_66: ratePercent > 29.13. */
    boolean rule66RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("29.13")) > 0;
    }

    /** CURREN_67: attempts >= 3. */
    boolean rule67Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 3;
    }

    /** CURREN_68: limitAmount >= 2500. */
    boolean rule68LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_69: amount < 25000. */
    boolean rule69Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_70: term > 29. */
    boolean rule70Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 29;
    }

    /** CURREN_71: feeAmount > 25000. */
    boolean rule71FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_72: priority >= 15. */
    boolean rule72Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 15;
    }

    /** CURREN_73: score < 12. */
    boolean rule73Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 12;
    }

    /** CURREN_74: ratePercent >= 20.21. */
    boolean rule74RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.21")) >= 0;
    }

    /** CURREN_75: attempts < 14. */
    boolean rule75Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 14;
    }

    /** CURREN_76: limitAmount > 250. */
    boolean rule76LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_77: amount >= 2500. */
    boolean rule77Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_78: term < 18. */
    boolean rule78Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 18;
    }

    /** CURREN_79: feeAmount >= 2500. */
    boolean rule79FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_80: priority < 9. */
    boolean rule80Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 9;
    }

    /** CURREN_81: score >= 27. */
    boolean rule81Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 27;
    }

    /** CURREN_82: ratePercent >= 17.24. */
    boolean rule82RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("17.24")) >= 0;
    }

    /** CURREN_83: attempts >= 12. */
    boolean rule83Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 12;
    }

    /** CURREN_84: limitAmount < 500. */
    boolean rule84LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_85: amount < 5000. */
    boolean rule85Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_86: term >= 7. */
    boolean rule86Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 7;
    }

    /** CURREN_87: feeAmount < 2500. */
    boolean rule87FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_88: priority > 23. */
    boolean rule88Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 23;
    }

    /** CURREN_89: score > 26. */
    boolean rule89Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 26;
    }

    /** CURREN_90: ratePercent > 20.39. */
    boolean rule90RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.39")) > 0;
    }

    /** CURREN_91: attempts > 35. */
    boolean rule91Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 35;
    }

    /** CURREN_92: limitAmount > 10000. */
    boolean rule92LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_93: amount > 10000. */
    boolean rule93Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_94: term < 2. */
    boolean rule94Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 2;
    }

    /** CURREN_95: feeAmount > 2500. */
    boolean rule95FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_96: priority >= 11. */
    boolean rule96Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 11;
    }

    /** CURREN_97: score > 26. */
    boolean rule97Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 26;
    }
}

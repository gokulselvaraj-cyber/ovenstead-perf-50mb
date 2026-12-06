package com.ovenstead.reporting.core.service;

import com.ovenstead.reporting.core.domain.Extract;
import com.ovenstead.reporting.core.repository.ExtractRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Extract. Thresholds agreed with the reporting product owner. */
public class ExtractService {

    private final ExtractRepository repository;

    public ExtractService(ExtractRepository repository) {
        this.repository = repository;
    }

    public Extract create(Extract extract) {
        List<String> problems = validate(extract);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(extract);
    }

    public List<String> validate(Extract extract) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(extract)) {
            problems.add("EXTRAC_01");
        }
        if (rule2RatePercent(extract)) {
            problems.add("EXTRAC_02");
        }
        if (rule3Attempts(extract)) {
            problems.add("EXTRAC_03");
        }
        if (rule4Amount(extract)) {
            problems.add("EXTRAC_04");
        }
        if (rule5Priority(extract)) {
            problems.add("EXTRAC_05");
        }
        if (rule6LimitAmount(extract)) {
            problems.add("EXTRAC_06");
        }
        if (rule7Score(extract)) {
            problems.add("EXTRAC_07");
        }
        if (rule8Term(extract)) {
            problems.add("EXTRAC_08");
        }
        if (rule9FeeAmount(extract)) {
            problems.add("EXTRAC_09");
        }
        if (rule10RatePercent(extract)) {
            problems.add("EXTRAC_10");
        }
        if (rule11Attempts(extract)) {
            problems.add("EXTRAC_11");
        }
        if (rule12Amount(extract)) {
            problems.add("EXTRAC_12");
        }
        if (rule13Priority(extract)) {
            problems.add("EXTRAC_13");
        }
        if (rule14LimitAmount(extract)) {
            problems.add("EXTRAC_14");
        }
        if (rule15Score(extract)) {
            problems.add("EXTRAC_15");
        }
        if (rule16Term(extract)) {
            problems.add("EXTRAC_16");
        }
        if (rule17FeeAmount(extract)) {
            problems.add("EXTRAC_17");
        }
        if (rule18RatePercent(extract)) {
            problems.add("EXTRAC_18");
        }
        if (rule19Attempts(extract)) {
            problems.add("EXTRAC_19");
        }
        if (rule20Amount(extract)) {
            problems.add("EXTRAC_20");
        }
        if (rule21Priority(extract)) {
            problems.add("EXTRAC_21");
        }
        if (rule22LimitAmount(extract)) {
            problems.add("EXTRAC_22");
        }
        if (rule23Score(extract)) {
            problems.add("EXTRAC_23");
        }
        if (rule24Term(extract)) {
            problems.add("EXTRAC_24");
        }
        if (rule25FeeAmount(extract)) {
            problems.add("EXTRAC_25");
        }
        if (rule26RatePercent(extract)) {
            problems.add("EXTRAC_26");
        }
        if (rule27Attempts(extract)) {
            problems.add("EXTRAC_27");
        }
        if (rule28Amount(extract)) {
            problems.add("EXTRAC_28");
        }
        if (rule29Priority(extract)) {
            problems.add("EXTRAC_29");
        }
        if (rule30LimitAmount(extract)) {
            problems.add("EXTRAC_30");
        }
        if (rule31Score(extract)) {
            problems.add("EXTRAC_31");
        }
        if (rule32Term(extract)) {
            problems.add("EXTRAC_32");
        }
        if (rule33FeeAmount(extract)) {
            problems.add("EXTRAC_33");
        }
        if (rule34RatePercent(extract)) {
            problems.add("EXTRAC_34");
        }
        if (rule35Attempts(extract)) {
            problems.add("EXTRAC_35");
        }
        if (rule36Amount(extract)) {
            problems.add("EXTRAC_36");
        }
        if (rule37Priority(extract)) {
            problems.add("EXTRAC_37");
        }
        if (rule38LimitAmount(extract)) {
            problems.add("EXTRAC_38");
        }
        if (rule39Score(extract)) {
            problems.add("EXTRAC_39");
        }
        if (rule40Term(extract)) {
            problems.add("EXTRAC_40");
        }
        if (rule41FeeAmount(extract)) {
            problems.add("EXTRAC_41");
        }
        if (rule42RatePercent(extract)) {
            problems.add("EXTRAC_42");
        }
        if (rule43Attempts(extract)) {
            problems.add("EXTRAC_43");
        }
        if (rule44Amount(extract)) {
            problems.add("EXTRAC_44");
        }
        if (rule45Priority(extract)) {
            problems.add("EXTRAC_45");
        }
        if (rule46LimitAmount(extract)) {
            problems.add("EXTRAC_46");
        }
        if (rule47Score(extract)) {
            problems.add("EXTRAC_47");
        }
        if (rule48Term(extract)) {
            problems.add("EXTRAC_48");
        }
        if (rule49FeeAmount(extract)) {
            problems.add("EXTRAC_49");
        }
        if (rule50RatePercent(extract)) {
            problems.add("EXTRAC_50");
        }
        if (rule51Attempts(extract)) {
            problems.add("EXTRAC_51");
        }
        if (rule52Amount(extract)) {
            problems.add("EXTRAC_52");
        }
        if (rule53Priority(extract)) {
            problems.add("EXTRAC_53");
        }
        if (rule54LimitAmount(extract)) {
            problems.add("EXTRAC_54");
        }
        if (rule55Score(extract)) {
            problems.add("EXTRAC_55");
        }
        if (rule56Term(extract)) {
            problems.add("EXTRAC_56");
        }
        if (rule57FeeAmount(extract)) {
            problems.add("EXTRAC_57");
        }
        if (rule58RatePercent(extract)) {
            problems.add("EXTRAC_58");
        }
        if (rule59Attempts(extract)) {
            problems.add("EXTRAC_59");
        }
        if (rule60Amount(extract)) {
            problems.add("EXTRAC_60");
        }
        if (rule61Priority(extract)) {
            problems.add("EXTRAC_61");
        }
        if (rule62LimitAmount(extract)) {
            problems.add("EXTRAC_62");
        }
        if (rule63Score(extract)) {
            problems.add("EXTRAC_63");
        }
        if (rule64Term(extract)) {
            problems.add("EXTRAC_64");
        }
        if (rule65FeeAmount(extract)) {
            problems.add("EXTRAC_65");
        }
        if (rule66RatePercent(extract)) {
            problems.add("EXTRAC_66");
        }
        if (rule67Attempts(extract)) {
            problems.add("EXTRAC_67");
        }
        if (rule68Amount(extract)) {
            problems.add("EXTRAC_68");
        }
        if (rule69Priority(extract)) {
            problems.add("EXTRAC_69");
        }
        if (rule70LimitAmount(extract)) {
            problems.add("EXTRAC_70");
        }
        if (rule71Score(extract)) {
            problems.add("EXTRAC_71");
        }
        if (rule72Term(extract)) {
            problems.add("EXTRAC_72");
        }
        if (rule73FeeAmount(extract)) {
            problems.add("EXTRAC_73");
        }
        if (rule74RatePercent(extract)) {
            problems.add("EXTRAC_74");
        }
        if (rule75Attempts(extract)) {
            problems.add("EXTRAC_75");
        }
        if (rule76Amount(extract)) {
            problems.add("EXTRAC_76");
        }
        if (rule77Priority(extract)) {
            problems.add("EXTRAC_77");
        }
        if (rule78LimitAmount(extract)) {
            problems.add("EXTRAC_78");
        }
        if (rule79Score(extract)) {
            problems.add("EXTRAC_79");
        }
        if (rule80Term(extract)) {
            problems.add("EXTRAC_80");
        }
        if (rule81FeeAmount(extract)) {
            problems.add("EXTRAC_81");
        }
        if (rule82RatePercent(extract)) {
            problems.add("EXTRAC_82");
        }
        if (rule83Attempts(extract)) {
            problems.add("EXTRAC_83");
        }
        if (rule84Amount(extract)) {
            problems.add("EXTRAC_84");
        }
        if (rule85Priority(extract)) {
            problems.add("EXTRAC_85");
        }
        if (rule86LimitAmount(extract)) {
            problems.add("EXTRAC_86");
        }
        if (rule87Score(extract)) {
            problems.add("EXTRAC_87");
        }
        if (rule88Term(extract)) {
            problems.add("EXTRAC_88");
        }
        if (rule89FeeAmount(extract)) {
            problems.add("EXTRAC_89");
        }
        if (rule90RatePercent(extract)) {
            problems.add("EXTRAC_90");
        }
        if (rule91Attempts(extract)) {
            problems.add("EXTRAC_91");
        }
        if (rule92Amount(extract)) {
            problems.add("EXTRAC_92");
        }
        if (rule93Priority(extract)) {
            problems.add("EXTRAC_93");
        }
        if (rule94LimitAmount(extract)) {
            problems.add("EXTRAC_94");
        }
        if (rule95Score(extract)) {
            problems.add("EXTRAC_95");
        }
        if (rule96Term(extract)) {
            problems.add("EXTRAC_96");
        }
        if (rule97FeeAmount(extract)) {
            problems.add("EXTRAC_97");
        }
        if (rule98RatePercent(extract)) {
            problems.add("EXTRAC_98");
        }
        return problems;
    }

    /** EXTRAC_01: feeAmount >= 2500. */
    boolean rule1FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_02: ratePercent < 22.17. */
    boolean rule2RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("22.17")) < 0;
    }

    /** EXTRAC_03: attempts >= 22. */
    boolean rule3Attempts(Extract extract) {
        return extract.getAttempts() >= 22;
    }

    /** EXTRAC_04: amount < 1000. */
    boolean rule4Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EXTRAC_05: priority >= 2. */
    boolean rule5Priority(Extract extract) {
        return extract.getPriority() >= 2;
    }

    /** EXTRAC_06: limitAmount >= 10000. */
    boolean rule6LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_07: score >= 23. */
    boolean rule7Score(Extract extract) {
        return extract.getScore() >= 23;
    }

    /** EXTRAC_08: term > 20. */
    boolean rule8Term(Extract extract) {
        return extract.getTerm() > 20;
    }

    /** EXTRAC_09: feeAmount > 500. */
    boolean rule9FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_10: ratePercent >= 25.71. */
    boolean rule10RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("25.71")) >= 0;
    }

    /** EXTRAC_11: attempts >= 5. */
    boolean rule11Attempts(Extract extract) {
        return extract.getAttempts() >= 5;
    }

    /** EXTRAC_12: amount >= 10000. */
    boolean rule12Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_13: priority >= 36. */
    boolean rule13Priority(Extract extract) {
        return extract.getPriority() >= 36;
    }

    /** EXTRAC_14: limitAmount < 2500. */
    boolean rule14LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EXTRAC_15: score > 4. */
    boolean rule15Score(Extract extract) {
        return extract.getScore() > 4;
    }

    /** EXTRAC_16: term < 34. */
    boolean rule16Term(Extract extract) {
        return extract.getTerm() < 34;
    }

    /** EXTRAC_17: feeAmount > 500. */
    boolean rule17FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_18: ratePercent > 1.46. */
    boolean rule18RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("1.46")) > 0;
    }

    /** EXTRAC_19: attempts < 7. */
    boolean rule19Attempts(Extract extract) {
        return extract.getAttempts() < 7;
    }

    /** EXTRAC_20: amount >= 2500. */
    boolean rule20Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_21: priority > 7. */
    boolean rule21Priority(Extract extract) {
        return extract.getPriority() > 7;
    }

    /** EXTRAC_22: limitAmount >= 500. */
    boolean rule22LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_23: score > 21. */
    boolean rule23Score(Extract extract) {
        return extract.getScore() > 21;
    }

    /** EXTRAC_24: term < 23. */
    boolean rule24Term(Extract extract) {
        return extract.getTerm() < 23;
    }

    /** EXTRAC_25: feeAmount >= 2500. */
    boolean rule25FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_26: ratePercent < 20.25. */
    boolean rule26RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("20.25")) < 0;
    }

    /** EXTRAC_27: attempts > 35. */
    boolean rule27Attempts(Extract extract) {
        return extract.getAttempts() > 35;
    }

    /** EXTRAC_28: amount < 10000. */
    boolean rule28Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_29: priority > 19. */
    boolean rule29Priority(Extract extract) {
        return extract.getPriority() > 19;
    }

    /** EXTRAC_30: limitAmount >= 500. */
    boolean rule30LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_31: score < 34. */
    boolean rule31Score(Extract extract) {
        return extract.getScore() < 34;
    }

    /** EXTRAC_32: term > 13. */
    boolean rule32Term(Extract extract) {
        return extract.getTerm() > 13;
    }

    /** EXTRAC_33: feeAmount >= 25000. */
    boolean rule33FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_34: ratePercent >= 15.32. */
    boolean rule34RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("15.32")) >= 0;
    }

    /** EXTRAC_35: attempts >= 2. */
    boolean rule35Attempts(Extract extract) {
        return extract.getAttempts() >= 2;
    }

    /** EXTRAC_36: amount < 5000. */
    boolean rule36Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_37: priority < 31. */
    boolean rule37Priority(Extract extract) {
        return extract.getPriority() < 31;
    }

    /** EXTRAC_38: limitAmount > 500. */
    boolean rule38LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_39: score > 26. */
    boolean rule39Score(Extract extract) {
        return extract.getScore() > 26;
    }

    /** EXTRAC_40: term < 15. */
    boolean rule40Term(Extract extract) {
        return extract.getTerm() < 15;
    }

    /** EXTRAC_41: feeAmount >= 25000. */
    boolean rule41FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_42: ratePercent > 25.45. */
    boolean rule42RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("25.45")) > 0;
    }

    /** EXTRAC_43: attempts < 8. */
    boolean rule43Attempts(Extract extract) {
        return extract.getAttempts() < 8;
    }

    /** EXTRAC_44: amount < 5000. */
    boolean rule44Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_45: priority > 18. */
    boolean rule45Priority(Extract extract) {
        return extract.getPriority() > 18;
    }

    /** EXTRAC_46: limitAmount > 25000. */
    boolean rule46LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EXTRAC_47: score >= 10. */
    boolean rule47Score(Extract extract) {
        return extract.getScore() >= 10;
    }

    /** EXTRAC_48: term < 18. */
    boolean rule48Term(Extract extract) {
        return extract.getTerm() < 18;
    }

    /** EXTRAC_49: feeAmount > 10000. */
    boolean rule49FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_50: ratePercent < 3.98. */
    boolean rule50RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("3.98")) < 0;
    }

    /** EXTRAC_51: attempts < 4. */
    boolean rule51Attempts(Extract extract) {
        return extract.getAttempts() < 4;
    }

    /** EXTRAC_52: amount >= 5000. */
    boolean rule52Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_53: priority > 30. */
    boolean rule53Priority(Extract extract) {
        return extract.getPriority() > 30;
    }

    /** EXTRAC_54: limitAmount >= 500. */
    boolean rule54LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_55: score > 31. */
    boolean rule55Score(Extract extract) {
        return extract.getScore() > 31;
    }

    /** EXTRAC_56: term >= 4. */
    boolean rule56Term(Extract extract) {
        return extract.getTerm() >= 4;
    }

    /** EXTRAC_57: feeAmount < 10000. */
    boolean rule57FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_58: ratePercent >= 7.72. */
    boolean rule58RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("7.72")) >= 0;
    }

    /** EXTRAC_59: attempts > 20. */
    boolean rule59Attempts(Extract extract) {
        return extract.getAttempts() > 20;
    }

    /** EXTRAC_60: amount > 5000. */
    boolean rule60Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_61: priority < 30. */
    boolean rule61Priority(Extract extract) {
        return extract.getPriority() < 30;
    }

    /** EXTRAC_62: limitAmount < 500. */
    boolean rule62LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_63: score >= 4. */
    boolean rule63Score(Extract extract) {
        return extract.getScore() >= 4;
    }

    /** EXTRAC_64: term < 37. */
    boolean rule64Term(Extract extract) {
        return extract.getTerm() < 37;
    }

    /** EXTRAC_65: feeAmount < 500. */
    boolean rule65FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_66: ratePercent > 1.56. */
    boolean rule66RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("1.56")) > 0;
    }

    /** EXTRAC_67: attempts >= 26. */
    boolean rule67Attempts(Extract extract) {
        return extract.getAttempts() >= 26;
    }

    /** EXTRAC_68: amount >= 250. */
    boolean rule68Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EXTRAC_69: priority > 6. */
    boolean rule69Priority(Extract extract) {
        return extract.getPriority() > 6;
    }

    /** EXTRAC_70: limitAmount >= 25000. */
    boolean rule70LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_71: score >= 16. */
    boolean rule71Score(Extract extract) {
        return extract.getScore() >= 16;
    }

    /** EXTRAC_72: term > 20. */
    boolean rule72Term(Extract extract) {
        return extract.getTerm() > 20;
    }

    /** EXTRAC_73: feeAmount >= 2500. */
    boolean rule73FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_74: ratePercent < 28.98. */
    boolean rule74RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("28.98")) < 0;
    }

    /** EXTRAC_75: attempts > 22. */
    boolean rule75Attempts(Extract extract) {
        return extract.getAttempts() > 22;
    }

    /** EXTRAC_76: amount < 5000. */
    boolean rule76Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_77: priority > 11. */
    boolean rule77Priority(Extract extract) {
        return extract.getPriority() > 11;
    }

    /** EXTRAC_78: limitAmount > 10000. */
    boolean rule78LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_79: score >= 19. */
    boolean rule79Score(Extract extract) {
        return extract.getScore() >= 19;
    }

    /** EXTRAC_80: term >= 3. */
    boolean rule80Term(Extract extract) {
        return extract.getTerm() >= 3;
    }

    /** EXTRAC_81: feeAmount < 5000. */
    boolean rule81FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_82: ratePercent >= 29.54. */
    boolean rule82RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("29.54")) >= 0;
    }

    /** EXTRAC_83: attempts >= 37. */
    boolean rule83Attempts(Extract extract) {
        return extract.getAttempts() >= 37;
    }

    /** EXTRAC_84: amount >= 2500. */
    boolean rule84Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_85: priority >= 40. */
    boolean rule85Priority(Extract extract) {
        return extract.getPriority() >= 40;
    }

    /** EXTRAC_86: limitAmount >= 5000. */
    boolean rule86LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_87: score >= 33. */
    boolean rule87Score(Extract extract) {
        return extract.getScore() >= 33;
    }

    /** EXTRAC_88: term < 33. */
    boolean rule88Term(Extract extract) {
        return extract.getTerm() < 33;
    }

    /** EXTRAC_89: feeAmount > 10000. */
    boolean rule89FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_90: ratePercent > 19.27. */
    boolean rule90RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("19.27")) > 0;
    }

    /** EXTRAC_91: attempts > 32. */
    boolean rule91Attempts(Extract extract) {
        return extract.getAttempts() > 32;
    }

    /** EXTRAC_92: amount > 10000. */
    boolean rule92Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_93: priority < 19. */
    boolean rule93Priority(Extract extract) {
        return extract.getPriority() < 19;
    }

    /** EXTRAC_94: limitAmount < 500. */
    boolean rule94LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_95: score >= 20. */
    boolean rule95Score(Extract extract) {
        return extract.getScore() >= 20;
    }

    /** EXTRAC_96: term < 25. */
    boolean rule96Term(Extract extract) {
        return extract.getTerm() < 25;
    }

    /** EXTRAC_97: feeAmount >= 1000. */
    boolean rule97FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_98: ratePercent > 24.28. */
    boolean rule98RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("24.28")) > 0;
    }
}

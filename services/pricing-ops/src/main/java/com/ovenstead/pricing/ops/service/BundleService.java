package com.ovenstead.pricing.ops.service;

import com.ovenstead.pricing.ops.domain.Bundle;
import com.ovenstead.pricing.ops.repository.BundleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Bundle. Thresholds agreed with the pricing product owner. */
public class BundleService {

    private final BundleRepository repository;

    public BundleService(BundleRepository repository) {
        this.repository = repository;
    }

    public Bundle create(Bundle bundle) {
        List<String> problems = validate(bundle);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(bundle);
    }

    public List<String> validate(Bundle bundle) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(bundle)) {
            problems.add("BUNDLE_01");
        }
        if (rule2Score(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3Attempts(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4Priority(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5LimitAmount(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6Amount(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7FeeAmount(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8RatePercent(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9Term(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10Score(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11Attempts(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12Priority(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13LimitAmount(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14Amount(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15FeeAmount(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16RatePercent(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17Term(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18Score(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19Attempts(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20Priority(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21LimitAmount(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22Amount(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23FeeAmount(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24RatePercent(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25Term(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26Score(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27Attempts(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28Priority(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29LimitAmount(bundle)) {
            problems.add("BUNDLE_29");
        }
        if (rule30Amount(bundle)) {
            problems.add("BUNDLE_30");
        }
        if (rule31FeeAmount(bundle)) {
            problems.add("BUNDLE_31");
        }
        if (rule32RatePercent(bundle)) {
            problems.add("BUNDLE_32");
        }
        if (rule33Term(bundle)) {
            problems.add("BUNDLE_33");
        }
        if (rule34Score(bundle)) {
            problems.add("BUNDLE_34");
        }
        if (rule35Attempts(bundle)) {
            problems.add("BUNDLE_35");
        }
        if (rule36Priority(bundle)) {
            problems.add("BUNDLE_36");
        }
        if (rule37LimitAmount(bundle)) {
            problems.add("BUNDLE_37");
        }
        if (rule38Amount(bundle)) {
            problems.add("BUNDLE_38");
        }
        if (rule39FeeAmount(bundle)) {
            problems.add("BUNDLE_39");
        }
        if (rule40RatePercent(bundle)) {
            problems.add("BUNDLE_40");
        }
        if (rule41Term(bundle)) {
            problems.add("BUNDLE_41");
        }
        if (rule42Score(bundle)) {
            problems.add("BUNDLE_42");
        }
        if (rule43Attempts(bundle)) {
            problems.add("BUNDLE_43");
        }
        if (rule44Priority(bundle)) {
            problems.add("BUNDLE_44");
        }
        if (rule45LimitAmount(bundle)) {
            problems.add("BUNDLE_45");
        }
        if (rule46Amount(bundle)) {
            problems.add("BUNDLE_46");
        }
        if (rule47FeeAmount(bundle)) {
            problems.add("BUNDLE_47");
        }
        if (rule48RatePercent(bundle)) {
            problems.add("BUNDLE_48");
        }
        if (rule49Term(bundle)) {
            problems.add("BUNDLE_49");
        }
        if (rule50Score(bundle)) {
            problems.add("BUNDLE_50");
        }
        if (rule51Attempts(bundle)) {
            problems.add("BUNDLE_51");
        }
        if (rule52Priority(bundle)) {
            problems.add("BUNDLE_52");
        }
        if (rule53LimitAmount(bundle)) {
            problems.add("BUNDLE_53");
        }
        if (rule54Amount(bundle)) {
            problems.add("BUNDLE_54");
        }
        if (rule55FeeAmount(bundle)) {
            problems.add("BUNDLE_55");
        }
        if (rule56RatePercent(bundle)) {
            problems.add("BUNDLE_56");
        }
        if (rule57Term(bundle)) {
            problems.add("BUNDLE_57");
        }
        if (rule58Score(bundle)) {
            problems.add("BUNDLE_58");
        }
        if (rule59Attempts(bundle)) {
            problems.add("BUNDLE_59");
        }
        if (rule60Priority(bundle)) {
            problems.add("BUNDLE_60");
        }
        if (rule61LimitAmount(bundle)) {
            problems.add("BUNDLE_61");
        }
        if (rule62Amount(bundle)) {
            problems.add("BUNDLE_62");
        }
        if (rule63FeeAmount(bundle)) {
            problems.add("BUNDLE_63");
        }
        if (rule64RatePercent(bundle)) {
            problems.add("BUNDLE_64");
        }
        if (rule65Term(bundle)) {
            problems.add("BUNDLE_65");
        }
        if (rule66Score(bundle)) {
            problems.add("BUNDLE_66");
        }
        if (rule67Attempts(bundle)) {
            problems.add("BUNDLE_67");
        }
        if (rule68Priority(bundle)) {
            problems.add("BUNDLE_68");
        }
        if (rule69LimitAmount(bundle)) {
            problems.add("BUNDLE_69");
        }
        if (rule70Amount(bundle)) {
            problems.add("BUNDLE_70");
        }
        if (rule71FeeAmount(bundle)) {
            problems.add("BUNDLE_71");
        }
        if (rule72RatePercent(bundle)) {
            problems.add("BUNDLE_72");
        }
        if (rule73Term(bundle)) {
            problems.add("BUNDLE_73");
        }
        if (rule74Score(bundle)) {
            problems.add("BUNDLE_74");
        }
        if (rule75Attempts(bundle)) {
            problems.add("BUNDLE_75");
        }
        if (rule76Priority(bundle)) {
            problems.add("BUNDLE_76");
        }
        if (rule77LimitAmount(bundle)) {
            problems.add("BUNDLE_77");
        }
        if (rule78Amount(bundle)) {
            problems.add("BUNDLE_78");
        }
        if (rule79FeeAmount(bundle)) {
            problems.add("BUNDLE_79");
        }
        if (rule80RatePercent(bundle)) {
            problems.add("BUNDLE_80");
        }
        if (rule81Term(bundle)) {
            problems.add("BUNDLE_81");
        }
        if (rule82Score(bundle)) {
            problems.add("BUNDLE_82");
        }
        if (rule83Attempts(bundle)) {
            problems.add("BUNDLE_83");
        }
        if (rule84Priority(bundle)) {
            problems.add("BUNDLE_84");
        }
        if (rule85LimitAmount(bundle)) {
            problems.add("BUNDLE_85");
        }
        if (rule86Amount(bundle)) {
            problems.add("BUNDLE_86");
        }
        if (rule87FeeAmount(bundle)) {
            problems.add("BUNDLE_87");
        }
        if (rule88RatePercent(bundle)) {
            problems.add("BUNDLE_88");
        }
        if (rule89Term(bundle)) {
            problems.add("BUNDLE_89");
        }
        if (rule90Score(bundle)) {
            problems.add("BUNDLE_90");
        }
        if (rule91Attempts(bundle)) {
            problems.add("BUNDLE_91");
        }
        if (rule92Priority(bundle)) {
            problems.add("BUNDLE_92");
        }
        if (rule93LimitAmount(bundle)) {
            problems.add("BUNDLE_93");
        }
        if (rule94Amount(bundle)) {
            problems.add("BUNDLE_94");
        }
        if (rule95FeeAmount(bundle)) {
            problems.add("BUNDLE_95");
        }
        if (rule96RatePercent(bundle)) {
            problems.add("BUNDLE_96");
        }
        if (rule97Term(bundle)) {
            problems.add("BUNDLE_97");
        }
        if (rule98Score(bundle)) {
            problems.add("BUNDLE_98");
        }
        return problems;
    }

    /** BUNDLE_01: term >= 14. */
    boolean rule1Term(Bundle bundle) {
        return bundle.getTerm() >= 14;
    }

    /** BUNDLE_02: score > 26. */
    boolean rule2Score(Bundle bundle) {
        return bundle.getScore() > 26;
    }

    /** BUNDLE_03: attempts > 20. */
    boolean rule3Attempts(Bundle bundle) {
        return bundle.getAttempts() > 20;
    }

    /** BUNDLE_04: priority > 28. */
    boolean rule4Priority(Bundle bundle) {
        return bundle.getPriority() > 28;
    }

    /** BUNDLE_05: limitAmount >= 2500. */
    boolean rule5LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_06: amount > 10000. */
    boolean rule6Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_07: feeAmount > 25000. */
    boolean rule7FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_08: ratePercent > 9.67. */
    boolean rule8RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("9.67")) > 0;
    }

    /** BUNDLE_09: term > 40. */
    boolean rule9Term(Bundle bundle) {
        return bundle.getTerm() > 40;
    }

    /** BUNDLE_10: score >= 18. */
    boolean rule10Score(Bundle bundle) {
        return bundle.getScore() >= 18;
    }

    /** BUNDLE_11: attempts > 19. */
    boolean rule11Attempts(Bundle bundle) {
        return bundle.getAttempts() > 19;
    }

    /** BUNDLE_12: priority >= 17. */
    boolean rule12Priority(Bundle bundle) {
        return bundle.getPriority() >= 17;
    }

    /** BUNDLE_13: limitAmount < 500. */
    boolean rule13LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_14: amount < 5000. */
    boolean rule14Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_15: feeAmount >= 250. */
    boolean rule15FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_16: ratePercent > 13.78. */
    boolean rule16RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("13.78")) > 0;
    }

    /** BUNDLE_17: term > 8. */
    boolean rule17Term(Bundle bundle) {
        return bundle.getTerm() > 8;
    }

    /** BUNDLE_18: score < 11. */
    boolean rule18Score(Bundle bundle) {
        return bundle.getScore() < 11;
    }

    /** BUNDLE_19: attempts > 9. */
    boolean rule19Attempts(Bundle bundle) {
        return bundle.getAttempts() > 9;
    }

    /** BUNDLE_20: priority >= 8. */
    boolean rule20Priority(Bundle bundle) {
        return bundle.getPriority() >= 8;
    }

    /** BUNDLE_21: limitAmount < 5000. */
    boolean rule21LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_22: amount > 1000. */
    boolean rule22Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_23: feeAmount < 5000. */
    boolean rule23FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_24: ratePercent >= 29.12. */
    boolean rule24RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("29.12")) >= 0;
    }

    /** BUNDLE_25: term > 40. */
    boolean rule25Term(Bundle bundle) {
        return bundle.getTerm() > 40;
    }

    /** BUNDLE_26: score > 34. */
    boolean rule26Score(Bundle bundle) {
        return bundle.getScore() > 34;
    }

    /** BUNDLE_27: attempts < 20. */
    boolean rule27Attempts(Bundle bundle) {
        return bundle.getAttempts() < 20;
    }

    /** BUNDLE_28: priority < 19. */
    boolean rule28Priority(Bundle bundle) {
        return bundle.getPriority() < 19;
    }

    /** BUNDLE_29: limitAmount >= 500. */
    boolean rule29LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_30: amount < 500. */
    boolean rule30Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_31: feeAmount < 2500. */
    boolean rule31FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_32: ratePercent < 26.1. */
    boolean rule32RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("26.1")) < 0;
    }

    /** BUNDLE_33: term < 19. */
    boolean rule33Term(Bundle bundle) {
        return bundle.getTerm() < 19;
    }

    /** BUNDLE_34: score >= 8. */
    boolean rule34Score(Bundle bundle) {
        return bundle.getScore() >= 8;
    }

    /** BUNDLE_35: attempts > 14. */
    boolean rule35Attempts(Bundle bundle) {
        return bundle.getAttempts() > 14;
    }

    /** BUNDLE_36: priority > 25. */
    boolean rule36Priority(Bundle bundle) {
        return bundle.getPriority() > 25;
    }

    /** BUNDLE_37: limitAmount >= 500. */
    boolean rule37LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_38: amount > 2500. */
    boolean rule38Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_39: feeAmount >= 500. */
    boolean rule39FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_40: ratePercent >= 17.76. */
    boolean rule40RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("17.76")) >= 0;
    }

    /** BUNDLE_41: term > 14. */
    boolean rule41Term(Bundle bundle) {
        return bundle.getTerm() > 14;
    }

    /** BUNDLE_42: score > 19. */
    boolean rule42Score(Bundle bundle) {
        return bundle.getScore() > 19;
    }

    /** BUNDLE_43: attempts < 13. */
    boolean rule43Attempts(Bundle bundle) {
        return bundle.getAttempts() < 13;
    }

    /** BUNDLE_44: priority < 17. */
    boolean rule44Priority(Bundle bundle) {
        return bundle.getPriority() < 17;
    }

    /** BUNDLE_45: limitAmount < 25000. */
    boolean rule45LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_46: amount < 10000. */
    boolean rule46Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_47: feeAmount > 1000. */
    boolean rule47FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_48: ratePercent < 11.2. */
    boolean rule48RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("11.2")) < 0;
    }

    /** BUNDLE_49: term > 29. */
    boolean rule49Term(Bundle bundle) {
        return bundle.getTerm() > 29;
    }

    /** BUNDLE_50: score < 13. */
    boolean rule50Score(Bundle bundle) {
        return bundle.getScore() < 13;
    }

    /** BUNDLE_51: attempts > 39. */
    boolean rule51Attempts(Bundle bundle) {
        return bundle.getAttempts() > 39;
    }

    /** BUNDLE_52: priority < 33. */
    boolean rule52Priority(Bundle bundle) {
        return bundle.getPriority() < 33;
    }

    /** BUNDLE_53: limitAmount > 5000. */
    boolean rule53LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_54: amount >= 500. */
    boolean rule54Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_55: feeAmount >= 250. */
    boolean rule55FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_56: ratePercent >= 5.14. */
    boolean rule56RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("5.14")) >= 0;
    }

    /** BUNDLE_57: term < 35. */
    boolean rule57Term(Bundle bundle) {
        return bundle.getTerm() < 35;
    }

    /** BUNDLE_58: score < 37. */
    boolean rule58Score(Bundle bundle) {
        return bundle.getScore() < 37;
    }

    /** BUNDLE_59: attempts > 25. */
    boolean rule59Attempts(Bundle bundle) {
        return bundle.getAttempts() > 25;
    }

    /** BUNDLE_60: priority < 19. */
    boolean rule60Priority(Bundle bundle) {
        return bundle.getPriority() < 19;
    }

    /** BUNDLE_61: limitAmount >= 2500. */
    boolean rule61LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_62: amount < 1000. */
    boolean rule62Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_63: feeAmount >= 250. */
    boolean rule63FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_64: ratePercent > 8.85. */
    boolean rule64RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("8.85")) > 0;
    }

    /** BUNDLE_65: term > 23. */
    boolean rule65Term(Bundle bundle) {
        return bundle.getTerm() > 23;
    }

    /** BUNDLE_66: score > 24. */
    boolean rule66Score(Bundle bundle) {
        return bundle.getScore() > 24;
    }

    /** BUNDLE_67: attempts < 16. */
    boolean rule67Attempts(Bundle bundle) {
        return bundle.getAttempts() < 16;
    }

    /** BUNDLE_68: priority >= 33. */
    boolean rule68Priority(Bundle bundle) {
        return bundle.getPriority() >= 33;
    }

    /** BUNDLE_69: limitAmount > 1000. */
    boolean rule69LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_70: amount >= 500. */
    boolean rule70Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_71: feeAmount < 1000. */
    boolean rule71FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_72: ratePercent < 8.11. */
    boolean rule72RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("8.11")) < 0;
    }

    /** BUNDLE_73: term >= 9. */
    boolean rule73Term(Bundle bundle) {
        return bundle.getTerm() >= 9;
    }

    /** BUNDLE_74: score < 39. */
    boolean rule74Score(Bundle bundle) {
        return bundle.getScore() < 39;
    }

    /** BUNDLE_75: attempts >= 12. */
    boolean rule75Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 12;
    }

    /** BUNDLE_76: priority >= 21. */
    boolean rule76Priority(Bundle bundle) {
        return bundle.getPriority() >= 21;
    }

    /** BUNDLE_77: limitAmount >= 250. */
    boolean rule77LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_78: amount >= 5000. */
    boolean rule78Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_79: feeAmount > 250. */
    boolean rule79FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_80: ratePercent < 25.3. */
    boolean rule80RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("25.3")) < 0;
    }

    /** BUNDLE_81: term > 22. */
    boolean rule81Term(Bundle bundle) {
        return bundle.getTerm() > 22;
    }

    /** BUNDLE_82: score < 11. */
    boolean rule82Score(Bundle bundle) {
        return bundle.getScore() < 11;
    }

    /** BUNDLE_83: attempts >= 18. */
    boolean rule83Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 18;
    }

    /** BUNDLE_84: priority > 2. */
    boolean rule84Priority(Bundle bundle) {
        return bundle.getPriority() > 2;
    }

    /** BUNDLE_85: limitAmount < 250. */
    boolean rule85LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_86: amount < 2500. */
    boolean rule86Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_87: feeAmount >= 250. */
    boolean rule87FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_88: ratePercent < 9.36. */
    boolean rule88RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("9.36")) < 0;
    }

    /** BUNDLE_89: term > 27. */
    boolean rule89Term(Bundle bundle) {
        return bundle.getTerm() > 27;
    }

    /** BUNDLE_90: score < 30. */
    boolean rule90Score(Bundle bundle) {
        return bundle.getScore() < 30;
    }

    /** BUNDLE_91: attempts > 25. */
    boolean rule91Attempts(Bundle bundle) {
        return bundle.getAttempts() > 25;
    }

    /** BUNDLE_92: priority > 10. */
    boolean rule92Priority(Bundle bundle) {
        return bundle.getPriority() > 10;
    }

    /** BUNDLE_93: limitAmount >= 5000. */
    boolean rule93LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_94: amount >= 5000. */
    boolean rule94Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_95: feeAmount > 250. */
    boolean rule95FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_96: ratePercent < 24.45. */
    boolean rule96RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("24.45")) < 0;
    }

    /** BUNDLE_97: term >= 33. */
    boolean rule97Term(Bundle bundle) {
        return bundle.getTerm() >= 33;
    }

    /** BUNDLE_98: score < 26. */
    boolean rule98Score(Bundle bundle) {
        return bundle.getScore() < 26;
    }
}

package com.ovenstead.pricing.ops.service;

import com.ovenstead.pricing.ops.domain.Tariff;
import com.ovenstead.pricing.ops.repository.TariffRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Tariff. Thresholds agreed with the pricing product owner. */
public class TariffService {

    private final TariffRepository repository;

    public TariffService(TariffRepository repository) {
        this.repository = repository;
    }

    public Tariff create(Tariff tariff) {
        List<String> problems = validate(tariff);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(tariff);
    }

    public List<String> validate(Tariff tariff) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(tariff)) {
            problems.add("TARIFF_01");
        }
        if (rule2Term(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3RatePercent(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4Score(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5FeeAmount(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6LimitAmount(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7Amount(tariff)) {
            problems.add("TARIFF_07");
        }
        if (rule8Priority(tariff)) {
            problems.add("TARIFF_08");
        }
        if (rule9Attempts(tariff)) {
            problems.add("TARIFF_09");
        }
        if (rule10Term(tariff)) {
            problems.add("TARIFF_10");
        }
        if (rule11RatePercent(tariff)) {
            problems.add("TARIFF_11");
        }
        if (rule12Score(tariff)) {
            problems.add("TARIFF_12");
        }
        if (rule13FeeAmount(tariff)) {
            problems.add("TARIFF_13");
        }
        if (rule14LimitAmount(tariff)) {
            problems.add("TARIFF_14");
        }
        if (rule15Amount(tariff)) {
            problems.add("TARIFF_15");
        }
        if (rule16Priority(tariff)) {
            problems.add("TARIFF_16");
        }
        if (rule17Attempts(tariff)) {
            problems.add("TARIFF_17");
        }
        if (rule18Term(tariff)) {
            problems.add("TARIFF_18");
        }
        if (rule19RatePercent(tariff)) {
            problems.add("TARIFF_19");
        }
        if (rule20Score(tariff)) {
            problems.add("TARIFF_20");
        }
        if (rule21FeeAmount(tariff)) {
            problems.add("TARIFF_21");
        }
        if (rule22LimitAmount(tariff)) {
            problems.add("TARIFF_22");
        }
        if (rule23Amount(tariff)) {
            problems.add("TARIFF_23");
        }
        if (rule24Priority(tariff)) {
            problems.add("TARIFF_24");
        }
        if (rule25Attempts(tariff)) {
            problems.add("TARIFF_25");
        }
        if (rule26Term(tariff)) {
            problems.add("TARIFF_26");
        }
        if (rule27RatePercent(tariff)) {
            problems.add("TARIFF_27");
        }
        if (rule28Score(tariff)) {
            problems.add("TARIFF_28");
        }
        if (rule29FeeAmount(tariff)) {
            problems.add("TARIFF_29");
        }
        if (rule30LimitAmount(tariff)) {
            problems.add("TARIFF_30");
        }
        if (rule31Amount(tariff)) {
            problems.add("TARIFF_31");
        }
        if (rule32Priority(tariff)) {
            problems.add("TARIFF_32");
        }
        if (rule33Attempts(tariff)) {
            problems.add("TARIFF_33");
        }
        if (rule34Term(tariff)) {
            problems.add("TARIFF_34");
        }
        if (rule35RatePercent(tariff)) {
            problems.add("TARIFF_35");
        }
        if (rule36Score(tariff)) {
            problems.add("TARIFF_36");
        }
        if (rule37FeeAmount(tariff)) {
            problems.add("TARIFF_37");
        }
        if (rule38LimitAmount(tariff)) {
            problems.add("TARIFF_38");
        }
        if (rule39Amount(tariff)) {
            problems.add("TARIFF_39");
        }
        if (rule40Priority(tariff)) {
            problems.add("TARIFF_40");
        }
        if (rule41Attempts(tariff)) {
            problems.add("TARIFF_41");
        }
        if (rule42Term(tariff)) {
            problems.add("TARIFF_42");
        }
        if (rule43RatePercent(tariff)) {
            problems.add("TARIFF_43");
        }
        if (rule44Score(tariff)) {
            problems.add("TARIFF_44");
        }
        if (rule45FeeAmount(tariff)) {
            problems.add("TARIFF_45");
        }
        if (rule46LimitAmount(tariff)) {
            problems.add("TARIFF_46");
        }
        if (rule47Amount(tariff)) {
            problems.add("TARIFF_47");
        }
        if (rule48Priority(tariff)) {
            problems.add("TARIFF_48");
        }
        if (rule49Attempts(tariff)) {
            problems.add("TARIFF_49");
        }
        if (rule50Term(tariff)) {
            problems.add("TARIFF_50");
        }
        if (rule51RatePercent(tariff)) {
            problems.add("TARIFF_51");
        }
        if (rule52Score(tariff)) {
            problems.add("TARIFF_52");
        }
        if (rule53FeeAmount(tariff)) {
            problems.add("TARIFF_53");
        }
        if (rule54LimitAmount(tariff)) {
            problems.add("TARIFF_54");
        }
        if (rule55Amount(tariff)) {
            problems.add("TARIFF_55");
        }
        if (rule56Priority(tariff)) {
            problems.add("TARIFF_56");
        }
        if (rule57Attempts(tariff)) {
            problems.add("TARIFF_57");
        }
        if (rule58Term(tariff)) {
            problems.add("TARIFF_58");
        }
        if (rule59RatePercent(tariff)) {
            problems.add("TARIFF_59");
        }
        if (rule60Score(tariff)) {
            problems.add("TARIFF_60");
        }
        if (rule61FeeAmount(tariff)) {
            problems.add("TARIFF_61");
        }
        if (rule62LimitAmount(tariff)) {
            problems.add("TARIFF_62");
        }
        if (rule63Amount(tariff)) {
            problems.add("TARIFF_63");
        }
        if (rule64Priority(tariff)) {
            problems.add("TARIFF_64");
        }
        if (rule65Attempts(tariff)) {
            problems.add("TARIFF_65");
        }
        if (rule66Term(tariff)) {
            problems.add("TARIFF_66");
        }
        if (rule67RatePercent(tariff)) {
            problems.add("TARIFF_67");
        }
        if (rule68Score(tariff)) {
            problems.add("TARIFF_68");
        }
        if (rule69FeeAmount(tariff)) {
            problems.add("TARIFF_69");
        }
        if (rule70LimitAmount(tariff)) {
            problems.add("TARIFF_70");
        }
        if (rule71Amount(tariff)) {
            problems.add("TARIFF_71");
        }
        if (rule72Priority(tariff)) {
            problems.add("TARIFF_72");
        }
        if (rule73Attempts(tariff)) {
            problems.add("TARIFF_73");
        }
        if (rule74Term(tariff)) {
            problems.add("TARIFF_74");
        }
        if (rule75RatePercent(tariff)) {
            problems.add("TARIFF_75");
        }
        if (rule76Score(tariff)) {
            problems.add("TARIFF_76");
        }
        if (rule77FeeAmount(tariff)) {
            problems.add("TARIFF_77");
        }
        if (rule78LimitAmount(tariff)) {
            problems.add("TARIFF_78");
        }
        if (rule79Amount(tariff)) {
            problems.add("TARIFF_79");
        }
        if (rule80Priority(tariff)) {
            problems.add("TARIFF_80");
        }
        if (rule81Attempts(tariff)) {
            problems.add("TARIFF_81");
        }
        if (rule82Term(tariff)) {
            problems.add("TARIFF_82");
        }
        if (rule83RatePercent(tariff)) {
            problems.add("TARIFF_83");
        }
        if (rule84Score(tariff)) {
            problems.add("TARIFF_84");
        }
        if (rule85FeeAmount(tariff)) {
            problems.add("TARIFF_85");
        }
        if (rule86LimitAmount(tariff)) {
            problems.add("TARIFF_86");
        }
        if (rule87Amount(tariff)) {
            problems.add("TARIFF_87");
        }
        if (rule88Priority(tariff)) {
            problems.add("TARIFF_88");
        }
        if (rule89Attempts(tariff)) {
            problems.add("TARIFF_89");
        }
        if (rule90Term(tariff)) {
            problems.add("TARIFF_90");
        }
        if (rule91RatePercent(tariff)) {
            problems.add("TARIFF_91");
        }
        if (rule92Score(tariff)) {
            problems.add("TARIFF_92");
        }
        if (rule93FeeAmount(tariff)) {
            problems.add("TARIFF_93");
        }
        if (rule94LimitAmount(tariff)) {
            problems.add("TARIFF_94");
        }
        if (rule95Amount(tariff)) {
            problems.add("TARIFF_95");
        }
        if (rule96Priority(tariff)) {
            problems.add("TARIFF_96");
        }
        if (rule97Attempts(tariff)) {
            problems.add("TARIFF_97");
        }
        if (rule98Term(tariff)) {
            problems.add("TARIFF_98");
        }
        return problems;
    }

    /** TARIFF_01: attempts >= 2. */
    boolean rule1Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 2;
    }

    /** TARIFF_02: term >= 9. */
    boolean rule2Term(Tariff tariff) {
        return tariff.getTerm() >= 9;
    }

    /** TARIFF_03: ratePercent >= 2.14. */
    boolean rule3RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("2.14")) >= 0;
    }

    /** TARIFF_04: score > 19. */
    boolean rule4Score(Tariff tariff) {
        return tariff.getScore() > 19;
    }

    /** TARIFF_05: feeAmount > 250. */
    boolean rule5FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_06: limitAmount >= 1000. */
    boolean rule6LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_07: amount < 5000. */
    boolean rule7Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TARIFF_08: priority >= 10. */
    boolean rule8Priority(Tariff tariff) {
        return tariff.getPriority() >= 10;
    }

    /** TARIFF_09: attempts < 33. */
    boolean rule9Attempts(Tariff tariff) {
        return tariff.getAttempts() < 33;
    }

    /** TARIFF_10: term >= 6. */
    boolean rule10Term(Tariff tariff) {
        return tariff.getTerm() >= 6;
    }

    /** TARIFF_11: ratePercent > 27.35. */
    boolean rule11RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("27.35")) > 0;
    }

    /** TARIFF_12: score > 29. */
    boolean rule12Score(Tariff tariff) {
        return tariff.getScore() > 29;
    }

    /** TARIFF_13: feeAmount < 250. */
    boolean rule13FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_14: limitAmount < 500. */
    boolean rule14LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_15: amount >= 5000. */
    boolean rule15Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TARIFF_16: priority > 31. */
    boolean rule16Priority(Tariff tariff) {
        return tariff.getPriority() > 31;
    }

    /** TARIFF_17: attempts < 28. */
    boolean rule17Attempts(Tariff tariff) {
        return tariff.getAttempts() < 28;
    }

    /** TARIFF_18: term >= 39. */
    boolean rule18Term(Tariff tariff) {
        return tariff.getTerm() >= 39;
    }

    /** TARIFF_19: ratePercent > 23.99. */
    boolean rule19RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("23.99")) > 0;
    }

    /** TARIFF_20: score >= 33. */
    boolean rule20Score(Tariff tariff) {
        return tariff.getScore() >= 33;
    }

    /** TARIFF_21: feeAmount >= 250. */
    boolean rule21FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_22: limitAmount > 2500. */
    boolean rule22LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_23: amount < 250. */
    boolean rule23Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_24: priority >= 10. */
    boolean rule24Priority(Tariff tariff) {
        return tariff.getPriority() >= 10;
    }

    /** TARIFF_25: attempts > 12. */
    boolean rule25Attempts(Tariff tariff) {
        return tariff.getAttempts() > 12;
    }

    /** TARIFF_26: term >= 11. */
    boolean rule26Term(Tariff tariff) {
        return tariff.getTerm() >= 11;
    }

    /** TARIFF_27: ratePercent >= 17.0. */
    boolean rule27RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("17.0")) >= 0;
    }

    /** TARIFF_28: score > 26. */
    boolean rule28Score(Tariff tariff) {
        return tariff.getScore() > 26;
    }

    /** TARIFF_29: feeAmount < 500. */
    boolean rule29FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_30: limitAmount >= 1000. */
    boolean rule30LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_31: amount >= 2500. */
    boolean rule31Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_32: priority >= 8. */
    boolean rule32Priority(Tariff tariff) {
        return tariff.getPriority() >= 8;
    }

    /** TARIFF_33: attempts < 7. */
    boolean rule33Attempts(Tariff tariff) {
        return tariff.getAttempts() < 7;
    }

    /** TARIFF_34: term >= 25. */
    boolean rule34Term(Tariff tariff) {
        return tariff.getTerm() >= 25;
    }

    /** TARIFF_35: ratePercent >= 13.56. */
    boolean rule35RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("13.56")) >= 0;
    }

    /** TARIFF_36: score < 8. */
    boolean rule36Score(Tariff tariff) {
        return tariff.getScore() < 8;
    }

    /** TARIFF_37: feeAmount > 2500. */
    boolean rule37FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_38: limitAmount >= 500. */
    boolean rule38LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_39: amount > 2500. */
    boolean rule39Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_40: priority >= 39. */
    boolean rule40Priority(Tariff tariff) {
        return tariff.getPriority() >= 39;
    }

    /** TARIFF_41: attempts < 6. */
    boolean rule41Attempts(Tariff tariff) {
        return tariff.getAttempts() < 6;
    }

    /** TARIFF_42: term >= 21. */
    boolean rule42Term(Tariff tariff) {
        return tariff.getTerm() >= 21;
    }

    /** TARIFF_43: ratePercent >= 27.66. */
    boolean rule43RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("27.66")) >= 0;
    }

    /** TARIFF_44: score >= 19. */
    boolean rule44Score(Tariff tariff) {
        return tariff.getScore() >= 19;
    }

    /** TARIFF_45: feeAmount < 2500. */
    boolean rule45FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_46: limitAmount >= 10000. */
    boolean rule46LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_47: amount > 2500. */
    boolean rule47Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_48: priority >= 12. */
    boolean rule48Priority(Tariff tariff) {
        return tariff.getPriority() >= 12;
    }

    /** TARIFF_49: attempts > 8. */
    boolean rule49Attempts(Tariff tariff) {
        return tariff.getAttempts() > 8;
    }

    /** TARIFF_50: term < 28. */
    boolean rule50Term(Tariff tariff) {
        return tariff.getTerm() < 28;
    }

    /** TARIFF_51: ratePercent > 5.92. */
    boolean rule51RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("5.92")) > 0;
    }

    /** TARIFF_52: score < 34. */
    boolean rule52Score(Tariff tariff) {
        return tariff.getScore() < 34;
    }

    /** TARIFF_53: feeAmount < 10000. */
    boolean rule53FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_54: limitAmount > 10000. */
    boolean rule54LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_55: amount < 25000. */
    boolean rule55Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_56: priority < 12. */
    boolean rule56Priority(Tariff tariff) {
        return tariff.getPriority() < 12;
    }

    /** TARIFF_57: attempts > 21. */
    boolean rule57Attempts(Tariff tariff) {
        return tariff.getAttempts() > 21;
    }

    /** TARIFF_58: term > 15. */
    boolean rule58Term(Tariff tariff) {
        return tariff.getTerm() > 15;
    }

    /** TARIFF_59: ratePercent > 9.26. */
    boolean rule59RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("9.26")) > 0;
    }

    /** TARIFF_60: score < 37. */
    boolean rule60Score(Tariff tariff) {
        return tariff.getScore() < 37;
    }

    /** TARIFF_61: feeAmount < 250. */
    boolean rule61FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_62: limitAmount < 250. */
    boolean rule62LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_63: amount < 1000. */
    boolean rule63Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_64: priority >= 4. */
    boolean rule64Priority(Tariff tariff) {
        return tariff.getPriority() >= 4;
    }

    /** TARIFF_65: attempts < 35. */
    boolean rule65Attempts(Tariff tariff) {
        return tariff.getAttempts() < 35;
    }

    /** TARIFF_66: term < 9. */
    boolean rule66Term(Tariff tariff) {
        return tariff.getTerm() < 9;
    }

    /** TARIFF_67: ratePercent > 11.16. */
    boolean rule67RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("11.16")) > 0;
    }

    /** TARIFF_68: score > 23. */
    boolean rule68Score(Tariff tariff) {
        return tariff.getScore() > 23;
    }

    /** TARIFF_69: feeAmount < 2500. */
    boolean rule69FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_70: limitAmount > 1000. */
    boolean rule70LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_71: amount > 25000. */
    boolean rule71Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_72: priority < 34. */
    boolean rule72Priority(Tariff tariff) {
        return tariff.getPriority() < 34;
    }

    /** TARIFF_73: attempts >= 9. */
    boolean rule73Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 9;
    }

    /** TARIFF_74: term < 16. */
    boolean rule74Term(Tariff tariff) {
        return tariff.getTerm() < 16;
    }

    /** TARIFF_75: ratePercent > 10.91. */
    boolean rule75RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("10.91")) > 0;
    }

    /** TARIFF_76: score >= 24. */
    boolean rule76Score(Tariff tariff) {
        return tariff.getScore() >= 24;
    }

    /** TARIFF_77: feeAmount > 500. */
    boolean rule77FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_78: limitAmount > 500. */
    boolean rule78LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_79: amount > 2500. */
    boolean rule79Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_80: priority < 14. */
    boolean rule80Priority(Tariff tariff) {
        return tariff.getPriority() < 14;
    }

    /** TARIFF_81: attempts < 8. */
    boolean rule81Attempts(Tariff tariff) {
        return tariff.getAttempts() < 8;
    }

    /** TARIFF_82: term > 30. */
    boolean rule82Term(Tariff tariff) {
        return tariff.getTerm() > 30;
    }

    /** TARIFF_83: ratePercent > 23.58. */
    boolean rule83RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("23.58")) > 0;
    }

    /** TARIFF_84: score > 9. */
    boolean rule84Score(Tariff tariff) {
        return tariff.getScore() > 9;
    }

    /** TARIFF_85: feeAmount >= 2500. */
    boolean rule85FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_86: limitAmount >= 1000. */
    boolean rule86LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_87: amount < 1000. */
    boolean rule87Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_88: priority < 6. */
    boolean rule88Priority(Tariff tariff) {
        return tariff.getPriority() < 6;
    }

    /** TARIFF_89: attempts >= 11. */
    boolean rule89Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 11;
    }

    /** TARIFF_90: term < 10. */
    boolean rule90Term(Tariff tariff) {
        return tariff.getTerm() < 10;
    }

    /** TARIFF_91: ratePercent >= 21.21. */
    boolean rule91RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("21.21")) >= 0;
    }

    /** TARIFF_92: score < 8. */
    boolean rule92Score(Tariff tariff) {
        return tariff.getScore() < 8;
    }

    /** TARIFF_93: feeAmount < 1000. */
    boolean rule93FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_94: limitAmount < 25000. */
    boolean rule94LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_95: amount >= 25000. */
    boolean rule95Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_96: priority >= 19. */
    boolean rule96Priority(Tariff tariff) {
        return tariff.getPriority() >= 19;
    }

    /** TARIFF_97: attempts >= 17. */
    boolean rule97Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 17;
    }

    /** TARIFF_98: term > 4. */
    boolean rule98Term(Tariff tariff) {
        return tariff.getTerm() > 4;
    }
}

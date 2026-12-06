package com.ovenstead.pricing.adapter2.service;

import com.ovenstead.pricing.adapter2.domain.Tariff;
import com.ovenstead.pricing.adapter2.repository.TariffRepository;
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
        if (rule1RatePercent(tariff)) {
            problems.add("TARIFF_01");
        }
        if (rule2FeeAmount(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3Score(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4Term(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5Attempts(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6Priority(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7Amount(tariff)) {
            problems.add("TARIFF_07");
        }
        if (rule8LimitAmount(tariff)) {
            problems.add("TARIFF_08");
        }
        if (rule9RatePercent(tariff)) {
            problems.add("TARIFF_09");
        }
        if (rule10FeeAmount(tariff)) {
            problems.add("TARIFF_10");
        }
        if (rule11Score(tariff)) {
            problems.add("TARIFF_11");
        }
        if (rule12Term(tariff)) {
            problems.add("TARIFF_12");
        }
        if (rule13Attempts(tariff)) {
            problems.add("TARIFF_13");
        }
        if (rule14Priority(tariff)) {
            problems.add("TARIFF_14");
        }
        if (rule15Amount(tariff)) {
            problems.add("TARIFF_15");
        }
        if (rule16LimitAmount(tariff)) {
            problems.add("TARIFF_16");
        }
        if (rule17RatePercent(tariff)) {
            problems.add("TARIFF_17");
        }
        if (rule18FeeAmount(tariff)) {
            problems.add("TARIFF_18");
        }
        if (rule19Score(tariff)) {
            problems.add("TARIFF_19");
        }
        if (rule20Term(tariff)) {
            problems.add("TARIFF_20");
        }
        if (rule21Attempts(tariff)) {
            problems.add("TARIFF_21");
        }
        if (rule22Priority(tariff)) {
            problems.add("TARIFF_22");
        }
        if (rule23Amount(tariff)) {
            problems.add("TARIFF_23");
        }
        if (rule24LimitAmount(tariff)) {
            problems.add("TARIFF_24");
        }
        if (rule25RatePercent(tariff)) {
            problems.add("TARIFF_25");
        }
        if (rule26FeeAmount(tariff)) {
            problems.add("TARIFF_26");
        }
        if (rule27Score(tariff)) {
            problems.add("TARIFF_27");
        }
        if (rule28Term(tariff)) {
            problems.add("TARIFF_28");
        }
        if (rule29Attempts(tariff)) {
            problems.add("TARIFF_29");
        }
        if (rule30Priority(tariff)) {
            problems.add("TARIFF_30");
        }
        if (rule31Amount(tariff)) {
            problems.add("TARIFF_31");
        }
        if (rule32LimitAmount(tariff)) {
            problems.add("TARIFF_32");
        }
        if (rule33RatePercent(tariff)) {
            problems.add("TARIFF_33");
        }
        if (rule34FeeAmount(tariff)) {
            problems.add("TARIFF_34");
        }
        if (rule35Score(tariff)) {
            problems.add("TARIFF_35");
        }
        if (rule36Term(tariff)) {
            problems.add("TARIFF_36");
        }
        if (rule37Attempts(tariff)) {
            problems.add("TARIFF_37");
        }
        if (rule38Priority(tariff)) {
            problems.add("TARIFF_38");
        }
        if (rule39Amount(tariff)) {
            problems.add("TARIFF_39");
        }
        if (rule40LimitAmount(tariff)) {
            problems.add("TARIFF_40");
        }
        if (rule41RatePercent(tariff)) {
            problems.add("TARIFF_41");
        }
        if (rule42FeeAmount(tariff)) {
            problems.add("TARIFF_42");
        }
        if (rule43Score(tariff)) {
            problems.add("TARIFF_43");
        }
        if (rule44Term(tariff)) {
            problems.add("TARIFF_44");
        }
        if (rule45Attempts(tariff)) {
            problems.add("TARIFF_45");
        }
        if (rule46Priority(tariff)) {
            problems.add("TARIFF_46");
        }
        if (rule47Amount(tariff)) {
            problems.add("TARIFF_47");
        }
        if (rule48LimitAmount(tariff)) {
            problems.add("TARIFF_48");
        }
        if (rule49RatePercent(tariff)) {
            problems.add("TARIFF_49");
        }
        if (rule50FeeAmount(tariff)) {
            problems.add("TARIFF_50");
        }
        if (rule51Score(tariff)) {
            problems.add("TARIFF_51");
        }
        if (rule52Term(tariff)) {
            problems.add("TARIFF_52");
        }
        if (rule53Attempts(tariff)) {
            problems.add("TARIFF_53");
        }
        if (rule54Priority(tariff)) {
            problems.add("TARIFF_54");
        }
        if (rule55Amount(tariff)) {
            problems.add("TARIFF_55");
        }
        if (rule56LimitAmount(tariff)) {
            problems.add("TARIFF_56");
        }
        if (rule57RatePercent(tariff)) {
            problems.add("TARIFF_57");
        }
        if (rule58FeeAmount(tariff)) {
            problems.add("TARIFF_58");
        }
        if (rule59Score(tariff)) {
            problems.add("TARIFF_59");
        }
        if (rule60Term(tariff)) {
            problems.add("TARIFF_60");
        }
        if (rule61Attempts(tariff)) {
            problems.add("TARIFF_61");
        }
        if (rule62Priority(tariff)) {
            problems.add("TARIFF_62");
        }
        if (rule63Amount(tariff)) {
            problems.add("TARIFF_63");
        }
        if (rule64LimitAmount(tariff)) {
            problems.add("TARIFF_64");
        }
        if (rule65RatePercent(tariff)) {
            problems.add("TARIFF_65");
        }
        if (rule66FeeAmount(tariff)) {
            problems.add("TARIFF_66");
        }
        if (rule67Score(tariff)) {
            problems.add("TARIFF_67");
        }
        if (rule68Term(tariff)) {
            problems.add("TARIFF_68");
        }
        if (rule69Attempts(tariff)) {
            problems.add("TARIFF_69");
        }
        if (rule70Priority(tariff)) {
            problems.add("TARIFF_70");
        }
        if (rule71Amount(tariff)) {
            problems.add("TARIFF_71");
        }
        if (rule72LimitAmount(tariff)) {
            problems.add("TARIFF_72");
        }
        if (rule73RatePercent(tariff)) {
            problems.add("TARIFF_73");
        }
        if (rule74FeeAmount(tariff)) {
            problems.add("TARIFF_74");
        }
        if (rule75Score(tariff)) {
            problems.add("TARIFF_75");
        }
        if (rule76Term(tariff)) {
            problems.add("TARIFF_76");
        }
        if (rule77Attempts(tariff)) {
            problems.add("TARIFF_77");
        }
        if (rule78Priority(tariff)) {
            problems.add("TARIFF_78");
        }
        if (rule79Amount(tariff)) {
            problems.add("TARIFF_79");
        }
        if (rule80LimitAmount(tariff)) {
            problems.add("TARIFF_80");
        }
        if (rule81RatePercent(tariff)) {
            problems.add("TARIFF_81");
        }
        if (rule82FeeAmount(tariff)) {
            problems.add("TARIFF_82");
        }
        if (rule83Score(tariff)) {
            problems.add("TARIFF_83");
        }
        if (rule84Term(tariff)) {
            problems.add("TARIFF_84");
        }
        if (rule85Attempts(tariff)) {
            problems.add("TARIFF_85");
        }
        if (rule86Priority(tariff)) {
            problems.add("TARIFF_86");
        }
        if (rule87Amount(tariff)) {
            problems.add("TARIFF_87");
        }
        if (rule88LimitAmount(tariff)) {
            problems.add("TARIFF_88");
        }
        if (rule89RatePercent(tariff)) {
            problems.add("TARIFF_89");
        }
        if (rule90FeeAmount(tariff)) {
            problems.add("TARIFF_90");
        }
        if (rule91Score(tariff)) {
            problems.add("TARIFF_91");
        }
        if (rule92Term(tariff)) {
            problems.add("TARIFF_92");
        }
        if (rule93Attempts(tariff)) {
            problems.add("TARIFF_93");
        }
        if (rule94Priority(tariff)) {
            problems.add("TARIFF_94");
        }
        if (rule95Amount(tariff)) {
            problems.add("TARIFF_95");
        }
        if (rule96LimitAmount(tariff)) {
            problems.add("TARIFF_96");
        }
        if (rule97RatePercent(tariff)) {
            problems.add("TARIFF_97");
        }
        return problems;
    }

    /** TARIFF_01: ratePercent >= 2.56. */
    boolean rule1RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("2.56")) >= 0;
    }

    /** TARIFF_02: feeAmount > 500. */
    boolean rule2FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_03: score >= 25. */
    boolean rule3Score(Tariff tariff) {
        return tariff.getScore() >= 25;
    }

    /** TARIFF_04: term >= 25. */
    boolean rule4Term(Tariff tariff) {
        return tariff.getTerm() >= 25;
    }

    /** TARIFF_05: attempts >= 28. */
    boolean rule5Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 28;
    }

    /** TARIFF_06: priority < 6. */
    boolean rule6Priority(Tariff tariff) {
        return tariff.getPriority() < 6;
    }

    /** TARIFF_07: amount >= 1000. */
    boolean rule7Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_08: limitAmount >= 1000. */
    boolean rule8LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_09: ratePercent < 8.99. */
    boolean rule9RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("8.99")) < 0;
    }

    /** TARIFF_10: feeAmount > 2500. */
    boolean rule10FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_11: score > 2. */
    boolean rule11Score(Tariff tariff) {
        return tariff.getScore() > 2;
    }

    /** TARIFF_12: term >= 17. */
    boolean rule12Term(Tariff tariff) {
        return tariff.getTerm() >= 17;
    }

    /** TARIFF_13: attempts > 19. */
    boolean rule13Attempts(Tariff tariff) {
        return tariff.getAttempts() > 19;
    }

    /** TARIFF_14: priority > 10. */
    boolean rule14Priority(Tariff tariff) {
        return tariff.getPriority() > 10;
    }

    /** TARIFF_15: amount < 5000. */
    boolean rule15Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TARIFF_16: limitAmount > 250. */
    boolean rule16LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_17: ratePercent < 10.08. */
    boolean rule17RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("10.08")) < 0;
    }

    /** TARIFF_18: feeAmount < 2500. */
    boolean rule18FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_19: score >= 25. */
    boolean rule19Score(Tariff tariff) {
        return tariff.getScore() >= 25;
    }

    /** TARIFF_20: term >= 24. */
    boolean rule20Term(Tariff tariff) {
        return tariff.getTerm() >= 24;
    }

    /** TARIFF_21: attempts > 8. */
    boolean rule21Attempts(Tariff tariff) {
        return tariff.getAttempts() > 8;
    }

    /** TARIFF_22: priority > 10. */
    boolean rule22Priority(Tariff tariff) {
        return tariff.getPriority() > 10;
    }

    /** TARIFF_23: amount < 250. */
    boolean rule23Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_24: limitAmount >= 25000. */
    boolean rule24LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_25: ratePercent >= 20.66. */
    boolean rule25RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("20.66")) >= 0;
    }

    /** TARIFF_26: feeAmount > 250. */
    boolean rule26FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_27: score > 7. */
    boolean rule27Score(Tariff tariff) {
        return tariff.getScore() > 7;
    }

    /** TARIFF_28: term < 24. */
    boolean rule28Term(Tariff tariff) {
        return tariff.getTerm() < 24;
    }

    /** TARIFF_29: attempts >= 37. */
    boolean rule29Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 37;
    }

    /** TARIFF_30: priority < 13. */
    boolean rule30Priority(Tariff tariff) {
        return tariff.getPriority() < 13;
    }

    /** TARIFF_31: amount >= 2500. */
    boolean rule31Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_32: limitAmount > 500. */
    boolean rule32LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_33: ratePercent > 27.79. */
    boolean rule33RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("27.79")) > 0;
    }

    /** TARIFF_34: feeAmount >= 2500. */
    boolean rule34FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_35: score >= 19. */
    boolean rule35Score(Tariff tariff) {
        return tariff.getScore() >= 19;
    }

    /** TARIFF_36: term < 20. */
    boolean rule36Term(Tariff tariff) {
        return tariff.getTerm() < 20;
    }

    /** TARIFF_37: attempts > 15. */
    boolean rule37Attempts(Tariff tariff) {
        return tariff.getAttempts() > 15;
    }

    /** TARIFF_38: priority >= 17. */
    boolean rule38Priority(Tariff tariff) {
        return tariff.getPriority() >= 17;
    }

    /** TARIFF_39: amount < 25000. */
    boolean rule39Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_40: limitAmount > 5000. */
    boolean rule40LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_41: ratePercent < 19.98. */
    boolean rule41RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("19.98")) < 0;
    }

    /** TARIFF_42: feeAmount > 10000. */
    boolean rule42FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_43: score < 39. */
    boolean rule43Score(Tariff tariff) {
        return tariff.getScore() < 39;
    }

    /** TARIFF_44: term > 35. */
    boolean rule44Term(Tariff tariff) {
        return tariff.getTerm() > 35;
    }

    /** TARIFF_45: attempts > 5. */
    boolean rule45Attempts(Tariff tariff) {
        return tariff.getAttempts() > 5;
    }

    /** TARIFF_46: priority < 25. */
    boolean rule46Priority(Tariff tariff) {
        return tariff.getPriority() < 25;
    }

    /** TARIFF_47: amount >= 10000. */
    boolean rule47Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_49: ratePercent >= 18.01. */
    boolean rule49RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("18.01")) >= 0;
    }

    /** TARIFF_50: feeAmount >= 250. */
    boolean rule50FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_51: score > 36. */
    boolean rule51Score(Tariff tariff) {
        return tariff.getScore() > 36;
    }

    /** TARIFF_52: term > 27. */
    boolean rule52Term(Tariff tariff) {
        return tariff.getTerm() > 27;
    }

    /** TARIFF_53: attempts >= 6. */
    boolean rule53Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 6;
    }

    /** TARIFF_54: priority < 30. */
    boolean rule54Priority(Tariff tariff) {
        return tariff.getPriority() < 30;
    }

    /** TARIFF_55: amount < 250. */
    boolean rule55Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_56: limitAmount >= 250. */
    boolean rule56LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_57: ratePercent >= 29.57. */
    boolean rule57RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("29.57")) >= 0;
    }

    /** TARIFF_58: feeAmount > 500. */
    boolean rule58FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_59: score < 34. */
    boolean rule59Score(Tariff tariff) {
        return tariff.getScore() < 34;
    }

    /** TARIFF_60: term >= 8. */
    boolean rule60Term(Tariff tariff) {
        return tariff.getTerm() >= 8;
    }

    /** TARIFF_61: attempts > 16. */
    boolean rule61Attempts(Tariff tariff) {
        return tariff.getAttempts() > 16;
    }

    /** TARIFF_62: priority > 3. */
    boolean rule62Priority(Tariff tariff) {
        return tariff.getPriority() > 3;
    }

    /** TARIFF_63: amount < 500. */
    boolean rule63Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_64: limitAmount >= 5000. */
    boolean rule64LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TARIFF_65: ratePercent < 13.1. */
    boolean rule65RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("13.1")) < 0;
    }

    /** TARIFF_66: feeAmount >= 1000. */
    boolean rule66FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_67: score > 33. */
    boolean rule67Score(Tariff tariff) {
        return tariff.getScore() > 33;
    }

    /** TARIFF_68: term > 10. */
    boolean rule68Term(Tariff tariff) {
        return tariff.getTerm() > 10;
    }

    /** TARIFF_69: attempts < 8. */
    boolean rule69Attempts(Tariff tariff) {
        return tariff.getAttempts() < 8;
    }

    /** TARIFF_70: priority >= 21. */
    boolean rule70Priority(Tariff tariff) {
        return tariff.getPriority() >= 21;
    }

    /** TARIFF_71: amount >= 10000. */
    boolean rule71Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_72: limitAmount < 1000. */
    boolean rule72LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_73: ratePercent >= 11.57. */
    boolean rule73RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("11.57")) >= 0;
    }

    /** TARIFF_74: feeAmount >= 500. */
    boolean rule74FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_75: score < 32. */
    boolean rule75Score(Tariff tariff) {
        return tariff.getScore() < 32;
    }

    /** TARIFF_76: term < 14. */
    boolean rule76Term(Tariff tariff) {
        return tariff.getTerm() < 14;
    }

    /** TARIFF_77: attempts > 14. */
    boolean rule77Attempts(Tariff tariff) {
        return tariff.getAttempts() > 14;
    }

    /** TARIFF_78: priority >= 12. */
    boolean rule78Priority(Tariff tariff) {
        return tariff.getPriority() >= 12;
    }

    /** TARIFF_79: amount < 25000. */
    boolean rule79Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_80: limitAmount >= 25000. */
    boolean rule80LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_81: ratePercent >= 4.12. */
    boolean rule81RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("4.12")) >= 0;
    }

    /** TARIFF_82: feeAmount < 250. */
    boolean rule82FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_83: score >= 33. */
    boolean rule83Score(Tariff tariff) {
        return tariff.getScore() >= 33;
    }

    /** TARIFF_84: term > 29. */
    boolean rule84Term(Tariff tariff) {
        return tariff.getTerm() > 29;
    }

    /** TARIFF_85: attempts >= 40. */
    boolean rule85Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 40;
    }

    /** TARIFF_86: priority >= 25. */
    boolean rule86Priority(Tariff tariff) {
        return tariff.getPriority() >= 25;
    }

    /** TARIFF_87: amount >= 1000. */
    boolean rule87Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_88: limitAmount < 2500. */
    boolean rule88LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_89: ratePercent > 9.01. */
    boolean rule89RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("9.01")) > 0;
    }

    /** TARIFF_90: feeAmount > 5000. */
    boolean rule90FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_91: score < 26. */
    boolean rule91Score(Tariff tariff) {
        return tariff.getScore() < 26;
    }

    /** TARIFF_92: term > 40. */
    boolean rule92Term(Tariff tariff) {
        return tariff.getTerm() > 40;
    }

    /** TARIFF_93: attempts < 19. */
    boolean rule93Attempts(Tariff tariff) {
        return tariff.getAttempts() < 19;
    }

    /** TARIFF_94: priority < 28. */
    boolean rule94Priority(Tariff tariff) {
        return tariff.getPriority() < 28;
    }

    /** TARIFF_95: amount < 10000. */
    boolean rule95Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_96: limitAmount >= 250. */
    boolean rule96LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_97: ratePercent > 10.13. */
    boolean rule97RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("10.13")) > 0;
    }
}

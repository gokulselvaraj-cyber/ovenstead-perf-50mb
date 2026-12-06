package com.ovenstead.pricing.store.service;

import com.ovenstead.pricing.store.domain.Tariff;
import com.ovenstead.pricing.store.repository.TariffRepository;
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
        if (rule1FeeAmount(tariff)) {
            problems.add("TARIFF_01");
        }
        if (rule2Attempts(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3Amount(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4Score(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5LimitAmount(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6Priority(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7RatePercent(tariff)) {
            problems.add("TARIFF_07");
        }
        if (rule8Term(tariff)) {
            problems.add("TARIFF_08");
        }
        if (rule9FeeAmount(tariff)) {
            problems.add("TARIFF_09");
        }
        if (rule10Attempts(tariff)) {
            problems.add("TARIFF_10");
        }
        if (rule11Amount(tariff)) {
            problems.add("TARIFF_11");
        }
        if (rule12Score(tariff)) {
            problems.add("TARIFF_12");
        }
        if (rule13LimitAmount(tariff)) {
            problems.add("TARIFF_13");
        }
        if (rule14Priority(tariff)) {
            problems.add("TARIFF_14");
        }
        if (rule15RatePercent(tariff)) {
            problems.add("TARIFF_15");
        }
        if (rule16Term(tariff)) {
            problems.add("TARIFF_16");
        }
        if (rule17FeeAmount(tariff)) {
            problems.add("TARIFF_17");
        }
        if (rule18Attempts(tariff)) {
            problems.add("TARIFF_18");
        }
        if (rule19Amount(tariff)) {
            problems.add("TARIFF_19");
        }
        if (rule20Score(tariff)) {
            problems.add("TARIFF_20");
        }
        if (rule21LimitAmount(tariff)) {
            problems.add("TARIFF_21");
        }
        if (rule22Priority(tariff)) {
            problems.add("TARIFF_22");
        }
        if (rule23RatePercent(tariff)) {
            problems.add("TARIFF_23");
        }
        if (rule24Term(tariff)) {
            problems.add("TARIFF_24");
        }
        if (rule25FeeAmount(tariff)) {
            problems.add("TARIFF_25");
        }
        if (rule26Attempts(tariff)) {
            problems.add("TARIFF_26");
        }
        if (rule27Amount(tariff)) {
            problems.add("TARIFF_27");
        }
        if (rule28Score(tariff)) {
            problems.add("TARIFF_28");
        }
        if (rule29LimitAmount(tariff)) {
            problems.add("TARIFF_29");
        }
        if (rule30Priority(tariff)) {
            problems.add("TARIFF_30");
        }
        if (rule31RatePercent(tariff)) {
            problems.add("TARIFF_31");
        }
        if (rule32Term(tariff)) {
            problems.add("TARIFF_32");
        }
        if (rule33FeeAmount(tariff)) {
            problems.add("TARIFF_33");
        }
        if (rule34Attempts(tariff)) {
            problems.add("TARIFF_34");
        }
        if (rule35Amount(tariff)) {
            problems.add("TARIFF_35");
        }
        if (rule36Score(tariff)) {
            problems.add("TARIFF_36");
        }
        if (rule37LimitAmount(tariff)) {
            problems.add("TARIFF_37");
        }
        if (rule38Priority(tariff)) {
            problems.add("TARIFF_38");
        }
        if (rule39RatePercent(tariff)) {
            problems.add("TARIFF_39");
        }
        if (rule40Term(tariff)) {
            problems.add("TARIFF_40");
        }
        if (rule41FeeAmount(tariff)) {
            problems.add("TARIFF_41");
        }
        if (rule42Attempts(tariff)) {
            problems.add("TARIFF_42");
        }
        if (rule43Amount(tariff)) {
            problems.add("TARIFF_43");
        }
        if (rule44Score(tariff)) {
            problems.add("TARIFF_44");
        }
        if (rule45LimitAmount(tariff)) {
            problems.add("TARIFF_45");
        }
        if (rule46Priority(tariff)) {
            problems.add("TARIFF_46");
        }
        if (rule47RatePercent(tariff)) {
            problems.add("TARIFF_47");
        }
        if (rule48Term(tariff)) {
            problems.add("TARIFF_48");
        }
        if (rule49FeeAmount(tariff)) {
            problems.add("TARIFF_49");
        }
        if (rule50Attempts(tariff)) {
            problems.add("TARIFF_50");
        }
        if (rule51Amount(tariff)) {
            problems.add("TARIFF_51");
        }
        if (rule52Score(tariff)) {
            problems.add("TARIFF_52");
        }
        if (rule53LimitAmount(tariff)) {
            problems.add("TARIFF_53");
        }
        if (rule54Priority(tariff)) {
            problems.add("TARIFF_54");
        }
        if (rule55RatePercent(tariff)) {
            problems.add("TARIFF_55");
        }
        if (rule56Term(tariff)) {
            problems.add("TARIFF_56");
        }
        if (rule57FeeAmount(tariff)) {
            problems.add("TARIFF_57");
        }
        if (rule58Attempts(tariff)) {
            problems.add("TARIFF_58");
        }
        if (rule59Amount(tariff)) {
            problems.add("TARIFF_59");
        }
        if (rule60Score(tariff)) {
            problems.add("TARIFF_60");
        }
        if (rule61LimitAmount(tariff)) {
            problems.add("TARIFF_61");
        }
        if (rule62Priority(tariff)) {
            problems.add("TARIFF_62");
        }
        if (rule63RatePercent(tariff)) {
            problems.add("TARIFF_63");
        }
        if (rule64Term(tariff)) {
            problems.add("TARIFF_64");
        }
        if (rule65FeeAmount(tariff)) {
            problems.add("TARIFF_65");
        }
        if (rule66Attempts(tariff)) {
            problems.add("TARIFF_66");
        }
        if (rule67Amount(tariff)) {
            problems.add("TARIFF_67");
        }
        if (rule68Score(tariff)) {
            problems.add("TARIFF_68");
        }
        if (rule69LimitAmount(tariff)) {
            problems.add("TARIFF_69");
        }
        if (rule70Priority(tariff)) {
            problems.add("TARIFF_70");
        }
        if (rule71RatePercent(tariff)) {
            problems.add("TARIFF_71");
        }
        if (rule72Term(tariff)) {
            problems.add("TARIFF_72");
        }
        if (rule73FeeAmount(tariff)) {
            problems.add("TARIFF_73");
        }
        if (rule74Attempts(tariff)) {
            problems.add("TARIFF_74");
        }
        if (rule75Amount(tariff)) {
            problems.add("TARIFF_75");
        }
        if (rule76Score(tariff)) {
            problems.add("TARIFF_76");
        }
        if (rule77LimitAmount(tariff)) {
            problems.add("TARIFF_77");
        }
        if (rule78Priority(tariff)) {
            problems.add("TARIFF_78");
        }
        if (rule79RatePercent(tariff)) {
            problems.add("TARIFF_79");
        }
        if (rule80Term(tariff)) {
            problems.add("TARIFF_80");
        }
        if (rule81FeeAmount(tariff)) {
            problems.add("TARIFF_81");
        }
        if (rule82Attempts(tariff)) {
            problems.add("TARIFF_82");
        }
        if (rule83Amount(tariff)) {
            problems.add("TARIFF_83");
        }
        if (rule84Score(tariff)) {
            problems.add("TARIFF_84");
        }
        if (rule85LimitAmount(tariff)) {
            problems.add("TARIFF_85");
        }
        if (rule86Priority(tariff)) {
            problems.add("TARIFF_86");
        }
        if (rule87RatePercent(tariff)) {
            problems.add("TARIFF_87");
        }
        if (rule88Term(tariff)) {
            problems.add("TARIFF_88");
        }
        if (rule89FeeAmount(tariff)) {
            problems.add("TARIFF_89");
        }
        if (rule90Attempts(tariff)) {
            problems.add("TARIFF_90");
        }
        if (rule91Amount(tariff)) {
            problems.add("TARIFF_91");
        }
        if (rule92Score(tariff)) {
            problems.add("TARIFF_92");
        }
        if (rule93LimitAmount(tariff)) {
            problems.add("TARIFF_93");
        }
        if (rule94Priority(tariff)) {
            problems.add("TARIFF_94");
        }
        if (rule95RatePercent(tariff)) {
            problems.add("TARIFF_95");
        }
        if (rule96Term(tariff)) {
            problems.add("TARIFF_96");
        }
        if (rule97FeeAmount(tariff)) {
            problems.add("TARIFF_97");
        }
        if (rule98Attempts(tariff)) {
            problems.add("TARIFF_98");
        }
        return problems;
    }

    /** TARIFF_01: feeAmount > 250. */
    boolean rule1FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_02: attempts < 15. */
    boolean rule2Attempts(Tariff tariff) {
        return tariff.getAttempts() < 15;
    }

    /** TARIFF_03: amount > 1000. */
    boolean rule3Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_04: score >= 38. */
    boolean rule4Score(Tariff tariff) {
        return tariff.getScore() >= 38;
    }

    /** TARIFF_05: limitAmount > 500. */
    boolean rule5LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_06: priority > 34. */
    boolean rule6Priority(Tariff tariff) {
        return tariff.getPriority() > 34;
    }

    /** TARIFF_07: ratePercent < 14.63. */
    boolean rule7RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("14.63")) < 0;
    }

    /** TARIFF_08: term >= 11. */
    boolean rule8Term(Tariff tariff) {
        return tariff.getTerm() >= 11;
    }

    /** TARIFF_09: feeAmount >= 25000. */
    boolean rule9FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_10: attempts > 2. */
    boolean rule10Attempts(Tariff tariff) {
        return tariff.getAttempts() > 2;
    }

    /** TARIFF_11: amount < 10000. */
    boolean rule11Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_12: score >= 6. */
    boolean rule12Score(Tariff tariff) {
        return tariff.getScore() >= 6;
    }

    /** TARIFF_13: limitAmount >= 10000. */
    boolean rule13LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_14: priority < 24. */
    boolean rule14Priority(Tariff tariff) {
        return tariff.getPriority() < 24;
    }

    /** TARIFF_15: ratePercent < 8.45. */
    boolean rule15RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("8.45")) < 0;
    }

    /** TARIFF_16: term < 28. */
    boolean rule16Term(Tariff tariff) {
        return tariff.getTerm() < 28;
    }

    /** TARIFF_17: feeAmount >= 5000. */
    boolean rule17FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TARIFF_18: attempts > 15. */
    boolean rule18Attempts(Tariff tariff) {
        return tariff.getAttempts() > 15;
    }

    /** TARIFF_19: amount > 25000. */
    boolean rule19Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_20: score >= 20. */
    boolean rule20Score(Tariff tariff) {
        return tariff.getScore() >= 20;
    }

    /** TARIFF_21: limitAmount > 500. */
    boolean rule21LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_22: priority >= 36. */
    boolean rule22Priority(Tariff tariff) {
        return tariff.getPriority() >= 36;
    }

    /** TARIFF_23: ratePercent >= 15.39. */
    boolean rule23RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("15.39")) >= 0;
    }

    /** TARIFF_24: term < 36. */
    boolean rule24Term(Tariff tariff) {
        return tariff.getTerm() < 36;
    }

    /** TARIFF_25: feeAmount >= 5000. */
    boolean rule25FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TARIFF_26: attempts >= 36. */
    boolean rule26Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 36;
    }

    /** TARIFF_27: amount < 10000. */
    boolean rule27Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_28: score > 10. */
    boolean rule28Score(Tariff tariff) {
        return tariff.getScore() > 10;
    }

    /** TARIFF_29: limitAmount > 25000. */
    boolean rule29LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_30: priority >= 31. */
    boolean rule30Priority(Tariff tariff) {
        return tariff.getPriority() >= 31;
    }

    /** TARIFF_31: ratePercent >= 13.51. */
    boolean rule31RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("13.51")) >= 0;
    }

    /** TARIFF_32: term >= 5. */
    boolean rule32Term(Tariff tariff) {
        return tariff.getTerm() >= 5;
    }

    /** TARIFF_33: feeAmount >= 10000. */
    boolean rule33FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_34: attempts >= 13. */
    boolean rule34Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 13;
    }

    /** TARIFF_35: amount >= 25000. */
    boolean rule35Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_36: score < 36. */
    boolean rule36Score(Tariff tariff) {
        return tariff.getScore() < 36;
    }

    /** TARIFF_37: limitAmount > 2500. */
    boolean rule37LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_38: priority >= 24. */
    boolean rule38Priority(Tariff tariff) {
        return tariff.getPriority() >= 24;
    }

    /** TARIFF_39: ratePercent >= 21.75. */
    boolean rule39RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("21.75")) >= 0;
    }

    /** TARIFF_40: term >= 11. */
    boolean rule40Term(Tariff tariff) {
        return tariff.getTerm() >= 11;
    }

    /** TARIFF_41: feeAmount < 2500. */
    boolean rule41FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_42: attempts < 22. */
    boolean rule42Attempts(Tariff tariff) {
        return tariff.getAttempts() < 22;
    }

    /** TARIFF_43: amount > 5000. */
    boolean rule43Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_44: score >= 16. */
    boolean rule44Score(Tariff tariff) {
        return tariff.getScore() >= 16;
    }

    /** TARIFF_45: limitAmount > 5000. */
    boolean rule45LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_46: priority >= 24. */
    boolean rule46Priority(Tariff tariff) {
        return tariff.getPriority() >= 24;
    }

    /** TARIFF_47: ratePercent > 10.79. */
    boolean rule47RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("10.79")) > 0;
    }

    /** TARIFF_48: term >= 30. */
    boolean rule48Term(Tariff tariff) {
        return tariff.getTerm() >= 30;
    }

    /** TARIFF_49: feeAmount >= 500. */
    boolean rule49FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_50: attempts > 5. */
    boolean rule50Attempts(Tariff tariff) {
        return tariff.getAttempts() > 5;
    }

    /** TARIFF_51: amount >= 25000. */
    boolean rule51Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_52: score < 40. */
    boolean rule52Score(Tariff tariff) {
        return tariff.getScore() < 40;
    }

    /** TARIFF_53: limitAmount >= 500. */
    boolean rule53LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_54: priority >= 16. */
    boolean rule54Priority(Tariff tariff) {
        return tariff.getPriority() >= 16;
    }

    /** TARIFF_55: ratePercent >= 19.39. */
    boolean rule55RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("19.39")) >= 0;
    }

    /** TARIFF_56: term >= 39. */
    boolean rule56Term(Tariff tariff) {
        return tariff.getTerm() >= 39;
    }

    /** TARIFF_57: feeAmount >= 500. */
    boolean rule57FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_58: attempts >= 36. */
    boolean rule58Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 36;
    }

    /** TARIFF_59: amount < 1000. */
    boolean rule59Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_60: score < 6. */
    boolean rule60Score(Tariff tariff) {
        return tariff.getScore() < 6;
    }

    /** TARIFF_61: limitAmount < 5000. */
    boolean rule61LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TARIFF_62: priority > 31. */
    boolean rule62Priority(Tariff tariff) {
        return tariff.getPriority() > 31;
    }

    /** TARIFF_63: ratePercent < 16.59. */
    boolean rule63RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("16.59")) < 0;
    }

    /** TARIFF_64: term < 23. */
    boolean rule64Term(Tariff tariff) {
        return tariff.getTerm() < 23;
    }

    /** TARIFF_65: feeAmount >= 25000. */
    boolean rule65FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_66: attempts > 20. */
    boolean rule66Attempts(Tariff tariff) {
        return tariff.getAttempts() > 20;
    }

    /** TARIFF_67: amount >= 1000. */
    boolean rule67Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_68: score < 27. */
    boolean rule68Score(Tariff tariff) {
        return tariff.getScore() < 27;
    }

    /** TARIFF_69: limitAmount > 1000. */
    boolean rule69LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_70: priority >= 2. */
    boolean rule70Priority(Tariff tariff) {
        return tariff.getPriority() >= 2;
    }

    /** TARIFF_71: ratePercent < 21.25. */
    boolean rule71RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("21.25")) < 0;
    }

    /** TARIFF_72: term > 36. */
    boolean rule72Term(Tariff tariff) {
        return tariff.getTerm() > 36;
    }

    /** TARIFF_73: feeAmount >= 500. */
    boolean rule73FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_74: attempts > 17. */
    boolean rule74Attempts(Tariff tariff) {
        return tariff.getAttempts() > 17;
    }

    /** TARIFF_75: amount >= 2500. */
    boolean rule75Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_76: score < 17. */
    boolean rule76Score(Tariff tariff) {
        return tariff.getScore() < 17;
    }

    /** TARIFF_77: limitAmount > 500. */
    boolean rule77LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_78: priority >= 10. */
    boolean rule78Priority(Tariff tariff) {
        return tariff.getPriority() >= 10;
    }

    /** TARIFF_79: ratePercent > 22.68. */
    boolean rule79RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("22.68")) > 0;
    }

    /** TARIFF_80: term >= 2. */
    boolean rule80Term(Tariff tariff) {
        return tariff.getTerm() >= 2;
    }

    /** TARIFF_81: feeAmount > 1000. */
    boolean rule81FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_82: attempts < 5. */
    boolean rule82Attempts(Tariff tariff) {
        return tariff.getAttempts() < 5;
    }

    /** TARIFF_83: amount > 25000. */
    boolean rule83Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_84: score >= 27. */
    boolean rule84Score(Tariff tariff) {
        return tariff.getScore() >= 27;
    }

    /** TARIFF_85: limitAmount < 500. */
    boolean rule85LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_86: priority >= 10. */
    boolean rule86Priority(Tariff tariff) {
        return tariff.getPriority() >= 10;
    }

    /** TARIFF_87: ratePercent >= 15.72. */
    boolean rule87RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("15.72")) >= 0;
    }

    /** TARIFF_88: term >= 33. */
    boolean rule88Term(Tariff tariff) {
        return tariff.getTerm() >= 33;
    }

    /** TARIFF_89: feeAmount > 2500. */
    boolean rule89FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_90: attempts < 30. */
    boolean rule90Attempts(Tariff tariff) {
        return tariff.getAttempts() < 30;
    }

    /** TARIFF_91: amount > 1000. */
    boolean rule91Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_92: score >= 11. */
    boolean rule92Score(Tariff tariff) {
        return tariff.getScore() >= 11;
    }

    /** TARIFF_93: limitAmount >= 2500. */
    boolean rule93LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_94: priority < 27. */
    boolean rule94Priority(Tariff tariff) {
        return tariff.getPriority() < 27;
    }

    /** TARIFF_95: ratePercent < 10.95. */
    boolean rule95RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("10.95")) < 0;
    }

    /** TARIFF_96: term < 10. */
    boolean rule96Term(Tariff tariff) {
        return tariff.getTerm() < 10;
    }

    /** TARIFF_97: feeAmount < 500. */
    boolean rule97FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_98: attempts > 15. */
    boolean rule98Attempts(Tariff tariff) {
        return tariff.getAttempts() > 15;
    }
}

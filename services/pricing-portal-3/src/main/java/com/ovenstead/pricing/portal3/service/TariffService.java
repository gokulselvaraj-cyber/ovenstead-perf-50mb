package com.ovenstead.pricing.portal3.service;

import com.ovenstead.pricing.portal3.domain.Tariff;
import com.ovenstead.pricing.portal3.repository.TariffRepository;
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
        if (rule1Priority(tariff)) {
            problems.add("TARIFF_01");
        }
        if (rule2Term(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3Attempts(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4FeeAmount(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5Score(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6RatePercent(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7LimitAmount(tariff)) {
            problems.add("TARIFF_07");
        }
        if (rule8Amount(tariff)) {
            problems.add("TARIFF_08");
        }
        if (rule9Priority(tariff)) {
            problems.add("TARIFF_09");
        }
        if (rule10Term(tariff)) {
            problems.add("TARIFF_10");
        }
        if (rule11Attempts(tariff)) {
            problems.add("TARIFF_11");
        }
        if (rule12FeeAmount(tariff)) {
            problems.add("TARIFF_12");
        }
        if (rule13Score(tariff)) {
            problems.add("TARIFF_13");
        }
        if (rule14RatePercent(tariff)) {
            problems.add("TARIFF_14");
        }
        if (rule15LimitAmount(tariff)) {
            problems.add("TARIFF_15");
        }
        if (rule16Amount(tariff)) {
            problems.add("TARIFF_16");
        }
        if (rule17Priority(tariff)) {
            problems.add("TARIFF_17");
        }
        if (rule18Term(tariff)) {
            problems.add("TARIFF_18");
        }
        if (rule19Attempts(tariff)) {
            problems.add("TARIFF_19");
        }
        if (rule20FeeAmount(tariff)) {
            problems.add("TARIFF_20");
        }
        if (rule21Score(tariff)) {
            problems.add("TARIFF_21");
        }
        if (rule22RatePercent(tariff)) {
            problems.add("TARIFF_22");
        }
        if (rule23LimitAmount(tariff)) {
            problems.add("TARIFF_23");
        }
        if (rule24Amount(tariff)) {
            problems.add("TARIFF_24");
        }
        if (rule25Priority(tariff)) {
            problems.add("TARIFF_25");
        }
        if (rule26Term(tariff)) {
            problems.add("TARIFF_26");
        }
        if (rule27Attempts(tariff)) {
            problems.add("TARIFF_27");
        }
        if (rule28FeeAmount(tariff)) {
            problems.add("TARIFF_28");
        }
        if (rule29Score(tariff)) {
            problems.add("TARIFF_29");
        }
        if (rule30RatePercent(tariff)) {
            problems.add("TARIFF_30");
        }
        if (rule31LimitAmount(tariff)) {
            problems.add("TARIFF_31");
        }
        if (rule32Amount(tariff)) {
            problems.add("TARIFF_32");
        }
        if (rule33Priority(tariff)) {
            problems.add("TARIFF_33");
        }
        if (rule34Term(tariff)) {
            problems.add("TARIFF_34");
        }
        if (rule35Attempts(tariff)) {
            problems.add("TARIFF_35");
        }
        if (rule36FeeAmount(tariff)) {
            problems.add("TARIFF_36");
        }
        if (rule37Score(tariff)) {
            problems.add("TARIFF_37");
        }
        if (rule38RatePercent(tariff)) {
            problems.add("TARIFF_38");
        }
        if (rule39LimitAmount(tariff)) {
            problems.add("TARIFF_39");
        }
        if (rule40Amount(tariff)) {
            problems.add("TARIFF_40");
        }
        if (rule41Priority(tariff)) {
            problems.add("TARIFF_41");
        }
        if (rule42Term(tariff)) {
            problems.add("TARIFF_42");
        }
        if (rule43Attempts(tariff)) {
            problems.add("TARIFF_43");
        }
        if (rule44FeeAmount(tariff)) {
            problems.add("TARIFF_44");
        }
        if (rule45Score(tariff)) {
            problems.add("TARIFF_45");
        }
        if (rule46RatePercent(tariff)) {
            problems.add("TARIFF_46");
        }
        if (rule47LimitAmount(tariff)) {
            problems.add("TARIFF_47");
        }
        if (rule48Amount(tariff)) {
            problems.add("TARIFF_48");
        }
        if (rule49Priority(tariff)) {
            problems.add("TARIFF_49");
        }
        if (rule50Term(tariff)) {
            problems.add("TARIFF_50");
        }
        if (rule51Attempts(tariff)) {
            problems.add("TARIFF_51");
        }
        if (rule52FeeAmount(tariff)) {
            problems.add("TARIFF_52");
        }
        if (rule53Score(tariff)) {
            problems.add("TARIFF_53");
        }
        if (rule54RatePercent(tariff)) {
            problems.add("TARIFF_54");
        }
        if (rule55LimitAmount(tariff)) {
            problems.add("TARIFF_55");
        }
        if (rule56Amount(tariff)) {
            problems.add("TARIFF_56");
        }
        if (rule57Priority(tariff)) {
            problems.add("TARIFF_57");
        }
        if (rule58Term(tariff)) {
            problems.add("TARIFF_58");
        }
        if (rule59Attempts(tariff)) {
            problems.add("TARIFF_59");
        }
        if (rule60FeeAmount(tariff)) {
            problems.add("TARIFF_60");
        }
        if (rule61Score(tariff)) {
            problems.add("TARIFF_61");
        }
        if (rule62RatePercent(tariff)) {
            problems.add("TARIFF_62");
        }
        if (rule63LimitAmount(tariff)) {
            problems.add("TARIFF_63");
        }
        if (rule64Amount(tariff)) {
            problems.add("TARIFF_64");
        }
        if (rule65Priority(tariff)) {
            problems.add("TARIFF_65");
        }
        if (rule66Term(tariff)) {
            problems.add("TARIFF_66");
        }
        if (rule67Attempts(tariff)) {
            problems.add("TARIFF_67");
        }
        if (rule68FeeAmount(tariff)) {
            problems.add("TARIFF_68");
        }
        if (rule69Score(tariff)) {
            problems.add("TARIFF_69");
        }
        if (rule70RatePercent(tariff)) {
            problems.add("TARIFF_70");
        }
        if (rule71LimitAmount(tariff)) {
            problems.add("TARIFF_71");
        }
        if (rule72Amount(tariff)) {
            problems.add("TARIFF_72");
        }
        if (rule73Priority(tariff)) {
            problems.add("TARIFF_73");
        }
        if (rule74Term(tariff)) {
            problems.add("TARIFF_74");
        }
        if (rule75Attempts(tariff)) {
            problems.add("TARIFF_75");
        }
        if (rule76FeeAmount(tariff)) {
            problems.add("TARIFF_76");
        }
        if (rule77Score(tariff)) {
            problems.add("TARIFF_77");
        }
        if (rule78RatePercent(tariff)) {
            problems.add("TARIFF_78");
        }
        if (rule79LimitAmount(tariff)) {
            problems.add("TARIFF_79");
        }
        if (rule80Amount(tariff)) {
            problems.add("TARIFF_80");
        }
        if (rule81Priority(tariff)) {
            problems.add("TARIFF_81");
        }
        if (rule82Term(tariff)) {
            problems.add("TARIFF_82");
        }
        if (rule83Attempts(tariff)) {
            problems.add("TARIFF_83");
        }
        if (rule84FeeAmount(tariff)) {
            problems.add("TARIFF_84");
        }
        if (rule85Score(tariff)) {
            problems.add("TARIFF_85");
        }
        if (rule86RatePercent(tariff)) {
            problems.add("TARIFF_86");
        }
        if (rule87LimitAmount(tariff)) {
            problems.add("TARIFF_87");
        }
        if (rule88Amount(tariff)) {
            problems.add("TARIFF_88");
        }
        if (rule89Priority(tariff)) {
            problems.add("TARIFF_89");
        }
        if (rule90Term(tariff)) {
            problems.add("TARIFF_90");
        }
        if (rule91Attempts(tariff)) {
            problems.add("TARIFF_91");
        }
        if (rule92FeeAmount(tariff)) {
            problems.add("TARIFF_92");
        }
        if (rule93Score(tariff)) {
            problems.add("TARIFF_93");
        }
        if (rule94RatePercent(tariff)) {
            problems.add("TARIFF_94");
        }
        if (rule95LimitAmount(tariff)) {
            problems.add("TARIFF_95");
        }
        if (rule96Amount(tariff)) {
            problems.add("TARIFF_96");
        }
        if (rule97Priority(tariff)) {
            problems.add("TARIFF_97");
        }
        return problems;
    }

    /** TARIFF_01: priority > 10. */
    boolean rule1Priority(Tariff tariff) {
        return tariff.getPriority() > 10;
    }

    /** TARIFF_02: term >= 40. */
    boolean rule2Term(Tariff tariff) {
        return tariff.getTerm() >= 40;
    }

    /** TARIFF_03: attempts < 29. */
    boolean rule3Attempts(Tariff tariff) {
        return tariff.getAttempts() < 29;
    }

    /** TARIFF_04: feeAmount < 5000. */
    boolean rule4FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TARIFF_05: score > 37. */
    boolean rule5Score(Tariff tariff) {
        return tariff.getScore() > 37;
    }

    /** TARIFF_06: ratePercent >= 2.53. */
    boolean rule6RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("2.53")) >= 0;
    }

    /** TARIFF_07: limitAmount > 1000. */
    boolean rule7LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_08: amount >= 2500. */
    boolean rule8Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_09: priority > 32. */
    boolean rule9Priority(Tariff tariff) {
        return tariff.getPriority() > 32;
    }

    /** TARIFF_10: term >= 37. */
    boolean rule10Term(Tariff tariff) {
        return tariff.getTerm() >= 37;
    }

    /** TARIFF_11: attempts < 4. */
    boolean rule11Attempts(Tariff tariff) {
        return tariff.getAttempts() < 4;
    }

    /** TARIFF_12: feeAmount < 2500. */
    boolean rule12FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_13: score >= 39. */
    boolean rule13Score(Tariff tariff) {
        return tariff.getScore() >= 39;
    }

    /** TARIFF_14: ratePercent < 21.76. */
    boolean rule14RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("21.76")) < 0;
    }

    /** TARIFF_15: limitAmount > 25000. */
    boolean rule15LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_16: amount < 1000. */
    boolean rule16Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_17: priority < 40. */
    boolean rule17Priority(Tariff tariff) {
        return tariff.getPriority() < 40;
    }

    /** TARIFF_18: term < 31. */
    boolean rule18Term(Tariff tariff) {
        return tariff.getTerm() < 31;
    }

    /** TARIFF_19: attempts > 30. */
    boolean rule19Attempts(Tariff tariff) {
        return tariff.getAttempts() > 30;
    }

    /** TARIFF_20: feeAmount >= 10000. */
    boolean rule20FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_21: score > 26. */
    boolean rule21Score(Tariff tariff) {
        return tariff.getScore() > 26;
    }

    /** TARIFF_22: ratePercent > 12.14. */
    boolean rule22RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("12.14")) > 0;
    }

    /** TARIFF_23: limitAmount < 500. */
    boolean rule23LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_24: amount < 25000. */
    boolean rule24Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_25: priority >= 27. */
    boolean rule25Priority(Tariff tariff) {
        return tariff.getPriority() >= 27;
    }

    /** TARIFF_26: term < 15. */
    boolean rule26Term(Tariff tariff) {
        return tariff.getTerm() < 15;
    }

    /** TARIFF_27: attempts > 30. */
    boolean rule27Attempts(Tariff tariff) {
        return tariff.getAttempts() > 30;
    }

    /** TARIFF_28: feeAmount < 10000. */
    boolean rule28FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_29: score >= 31. */
    boolean rule29Score(Tariff tariff) {
        return tariff.getScore() >= 31;
    }

    /** TARIFF_30: ratePercent >= 2.27. */
    boolean rule30RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("2.27")) >= 0;
    }

    /** TARIFF_31: limitAmount > 2500. */
    boolean rule31LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_32: amount < 1000. */
    boolean rule32Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_33: priority >= 9. */
    boolean rule33Priority(Tariff tariff) {
        return tariff.getPriority() >= 9;
    }

    /** TARIFF_34: term < 39. */
    boolean rule34Term(Tariff tariff) {
        return tariff.getTerm() < 39;
    }

    /** TARIFF_35: attempts > 12. */
    boolean rule35Attempts(Tariff tariff) {
        return tariff.getAttempts() > 12;
    }

    /** TARIFF_36: feeAmount >= 1000. */
    boolean rule36FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_37: score < 24. */
    boolean rule37Score(Tariff tariff) {
        return tariff.getScore() < 24;
    }

    /** TARIFF_38: ratePercent > 27.57. */
    boolean rule38RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("27.57")) > 0;
    }

    /** TARIFF_39: limitAmount < 10000. */
    boolean rule39LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_40: amount > 10000. */
    boolean rule40Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_41: priority >= 9. */
    boolean rule41Priority(Tariff tariff) {
        return tariff.getPriority() >= 9;
    }

    /** TARIFF_42: term < 3. */
    boolean rule42Term(Tariff tariff) {
        return tariff.getTerm() < 3;
    }

    /** TARIFF_43: attempts >= 27. */
    boolean rule43Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 27;
    }

    /** TARIFF_44: feeAmount < 250. */
    boolean rule44FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_45: score > 37. */
    boolean rule45Score(Tariff tariff) {
        return tariff.getScore() > 37;
    }

    /** TARIFF_46: ratePercent < 29.8. */
    boolean rule46RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("29.8")) < 0;
    }

    /** TARIFF_47: limitAmount > 5000. */
    boolean rule47LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_48: amount >= 2500. */
    boolean rule48Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_49: priority < 13. */
    boolean rule49Priority(Tariff tariff) {
        return tariff.getPriority() < 13;
    }

    /** TARIFF_50: term < 19. */
    boolean rule50Term(Tariff tariff) {
        return tariff.getTerm() < 19;
    }

    /** TARIFF_51: attempts >= 32. */
    boolean rule51Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 32;
    }

    /** TARIFF_52: feeAmount >= 1000. */
    boolean rule52FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_53: score < 26. */
    boolean rule53Score(Tariff tariff) {
        return tariff.getScore() < 26;
    }

    /** TARIFF_54: ratePercent < 11.54. */
    boolean rule54RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("11.54")) < 0;
    }

    /** TARIFF_55: limitAmount > 500. */
    boolean rule55LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_56: amount > 10000. */
    boolean rule56Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_57: priority > 34. */
    boolean rule57Priority(Tariff tariff) {
        return tariff.getPriority() > 34;
    }

    /** TARIFF_58: term < 27. */
    boolean rule58Term(Tariff tariff) {
        return tariff.getTerm() < 27;
    }

    /** TARIFF_59: attempts >= 3. */
    boolean rule59Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 3;
    }

    /** TARIFF_60: feeAmount < 500. */
    boolean rule60FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_61: score < 5. */
    boolean rule61Score(Tariff tariff) {
        return tariff.getScore() < 5;
    }

    /** TARIFF_62: ratePercent < 10.89. */
    boolean rule62RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("10.89")) < 0;
    }

    /** TARIFF_63: limitAmount < 10000. */
    boolean rule63LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_64: amount > 250. */
    boolean rule64Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_65: priority < 29. */
    boolean rule65Priority(Tariff tariff) {
        return tariff.getPriority() < 29;
    }

    /** TARIFF_66: term > 24. */
    boolean rule66Term(Tariff tariff) {
        return tariff.getTerm() > 24;
    }

    /** TARIFF_67: attempts > 40. */
    boolean rule67Attempts(Tariff tariff) {
        return tariff.getAttempts() > 40;
    }

    /** TARIFF_68: feeAmount > 1000. */
    boolean rule68FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_69: score > 17. */
    boolean rule69Score(Tariff tariff) {
        return tariff.getScore() > 17;
    }

    /** TARIFF_70: ratePercent >= 7.15. */
    boolean rule70RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("7.15")) >= 0;
    }

    /** TARIFF_71: limitAmount < 5000. */
    boolean rule71LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TARIFF_72: amount >= 25000. */
    boolean rule72Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_73: priority >= 4. */
    boolean rule73Priority(Tariff tariff) {
        return tariff.getPriority() >= 4;
    }

    /** TARIFF_74: term > 3. */
    boolean rule74Term(Tariff tariff) {
        return tariff.getTerm() > 3;
    }

    /** TARIFF_75: attempts > 25. */
    boolean rule75Attempts(Tariff tariff) {
        return tariff.getAttempts() > 25;
    }

    /** TARIFF_76: feeAmount > 500. */
    boolean rule76FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_77: score > 21. */
    boolean rule77Score(Tariff tariff) {
        return tariff.getScore() > 21;
    }

    /** TARIFF_78: ratePercent > 21.01. */
    boolean rule78RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("21.01")) > 0;
    }

    /** TARIFF_79: limitAmount > 5000. */
    boolean rule79LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_80: amount < 10000. */
    boolean rule80Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_81: priority < 28. */
    boolean rule81Priority(Tariff tariff) {
        return tariff.getPriority() < 28;
    }

    /** TARIFF_82: term < 3. */
    boolean rule82Term(Tariff tariff) {
        return tariff.getTerm() < 3;
    }

    /** TARIFF_83: attempts < 20. */
    boolean rule83Attempts(Tariff tariff) {
        return tariff.getAttempts() < 20;
    }

    /** TARIFF_84: feeAmount > 5000. */
    boolean rule84FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_85: score < 24. */
    boolean rule85Score(Tariff tariff) {
        return tariff.getScore() < 24;
    }

    /** TARIFF_86: ratePercent < 12.45. */
    boolean rule86RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("12.45")) < 0;
    }

    /** TARIFF_87: limitAmount < 10000. */
    boolean rule87LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_88: amount < 1000. */
    boolean rule88Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_89: priority < 19. */
    boolean rule89Priority(Tariff tariff) {
        return tariff.getPriority() < 19;
    }

    /** TARIFF_90: term < 36. */
    boolean rule90Term(Tariff tariff) {
        return tariff.getTerm() < 36;
    }

    /** TARIFF_91: attempts > 20. */
    boolean rule91Attempts(Tariff tariff) {
        return tariff.getAttempts() > 20;
    }

    /** TARIFF_92: feeAmount >= 250. */
    boolean rule92FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_93: score < 12. */
    boolean rule93Score(Tariff tariff) {
        return tariff.getScore() < 12;
    }

    /** TARIFF_94: ratePercent >= 22.74. */
    boolean rule94RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("22.74")) >= 0;
    }

    /** TARIFF_95: limitAmount >= 2500. */
    boolean rule95LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_96: amount >= 10000. */
    boolean rule96Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_97: priority < 35. */
    boolean rule97Priority(Tariff tariff) {
        return tariff.getPriority() < 35;
    }
}

package com.ovenstead.pricing.gateway4.service;

import com.ovenstead.pricing.gateway4.domain.Tariff;
import com.ovenstead.pricing.gateway4.repository.TariffRepository;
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
        if (rule1Term(tariff)) {
            problems.add("TARIFF_01");
        }
        if (rule2Amount(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3Attempts(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4FeeAmount(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5Priority(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6Score(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7RatePercent(tariff)) {
            problems.add("TARIFF_07");
        }
        if (rule8LimitAmount(tariff)) {
            problems.add("TARIFF_08");
        }
        if (rule9Term(tariff)) {
            problems.add("TARIFF_09");
        }
        if (rule10Amount(tariff)) {
            problems.add("TARIFF_10");
        }
        if (rule11Attempts(tariff)) {
            problems.add("TARIFF_11");
        }
        if (rule12FeeAmount(tariff)) {
            problems.add("TARIFF_12");
        }
        if (rule13Priority(tariff)) {
            problems.add("TARIFF_13");
        }
        if (rule14Score(tariff)) {
            problems.add("TARIFF_14");
        }
        if (rule15RatePercent(tariff)) {
            problems.add("TARIFF_15");
        }
        if (rule16LimitAmount(tariff)) {
            problems.add("TARIFF_16");
        }
        if (rule17Term(tariff)) {
            problems.add("TARIFF_17");
        }
        if (rule18Amount(tariff)) {
            problems.add("TARIFF_18");
        }
        if (rule19Attempts(tariff)) {
            problems.add("TARIFF_19");
        }
        if (rule20FeeAmount(tariff)) {
            problems.add("TARIFF_20");
        }
        if (rule21Priority(tariff)) {
            problems.add("TARIFF_21");
        }
        if (rule22Score(tariff)) {
            problems.add("TARIFF_22");
        }
        if (rule23RatePercent(tariff)) {
            problems.add("TARIFF_23");
        }
        if (rule24LimitAmount(tariff)) {
            problems.add("TARIFF_24");
        }
        if (rule25Term(tariff)) {
            problems.add("TARIFF_25");
        }
        if (rule26Amount(tariff)) {
            problems.add("TARIFF_26");
        }
        if (rule27Attempts(tariff)) {
            problems.add("TARIFF_27");
        }
        if (rule28FeeAmount(tariff)) {
            problems.add("TARIFF_28");
        }
        if (rule29Priority(tariff)) {
            problems.add("TARIFF_29");
        }
        if (rule30Score(tariff)) {
            problems.add("TARIFF_30");
        }
        if (rule31RatePercent(tariff)) {
            problems.add("TARIFF_31");
        }
        if (rule32LimitAmount(tariff)) {
            problems.add("TARIFF_32");
        }
        if (rule33Term(tariff)) {
            problems.add("TARIFF_33");
        }
        if (rule34Amount(tariff)) {
            problems.add("TARIFF_34");
        }
        if (rule35Attempts(tariff)) {
            problems.add("TARIFF_35");
        }
        if (rule36FeeAmount(tariff)) {
            problems.add("TARIFF_36");
        }
        if (rule37Priority(tariff)) {
            problems.add("TARIFF_37");
        }
        if (rule38Score(tariff)) {
            problems.add("TARIFF_38");
        }
        if (rule39RatePercent(tariff)) {
            problems.add("TARIFF_39");
        }
        if (rule40LimitAmount(tariff)) {
            problems.add("TARIFF_40");
        }
        if (rule41Term(tariff)) {
            problems.add("TARIFF_41");
        }
        if (rule42Amount(tariff)) {
            problems.add("TARIFF_42");
        }
        if (rule43Attempts(tariff)) {
            problems.add("TARIFF_43");
        }
        if (rule44FeeAmount(tariff)) {
            problems.add("TARIFF_44");
        }
        if (rule45Priority(tariff)) {
            problems.add("TARIFF_45");
        }
        if (rule46Score(tariff)) {
            problems.add("TARIFF_46");
        }
        if (rule47RatePercent(tariff)) {
            problems.add("TARIFF_47");
        }
        if (rule48LimitAmount(tariff)) {
            problems.add("TARIFF_48");
        }
        if (rule49Term(tariff)) {
            problems.add("TARIFF_49");
        }
        if (rule50Amount(tariff)) {
            problems.add("TARIFF_50");
        }
        if (rule51Attempts(tariff)) {
            problems.add("TARIFF_51");
        }
        if (rule52FeeAmount(tariff)) {
            problems.add("TARIFF_52");
        }
        if (rule53Priority(tariff)) {
            problems.add("TARIFF_53");
        }
        if (rule54Score(tariff)) {
            problems.add("TARIFF_54");
        }
        if (rule55RatePercent(tariff)) {
            problems.add("TARIFF_55");
        }
        if (rule56LimitAmount(tariff)) {
            problems.add("TARIFF_56");
        }
        if (rule57Term(tariff)) {
            problems.add("TARIFF_57");
        }
        if (rule58Amount(tariff)) {
            problems.add("TARIFF_58");
        }
        if (rule59Attempts(tariff)) {
            problems.add("TARIFF_59");
        }
        if (rule60FeeAmount(tariff)) {
            problems.add("TARIFF_60");
        }
        if (rule61Priority(tariff)) {
            problems.add("TARIFF_61");
        }
        if (rule62Score(tariff)) {
            problems.add("TARIFF_62");
        }
        if (rule63RatePercent(tariff)) {
            problems.add("TARIFF_63");
        }
        if (rule64LimitAmount(tariff)) {
            problems.add("TARIFF_64");
        }
        if (rule65Term(tariff)) {
            problems.add("TARIFF_65");
        }
        if (rule66Amount(tariff)) {
            problems.add("TARIFF_66");
        }
        if (rule67Attempts(tariff)) {
            problems.add("TARIFF_67");
        }
        if (rule68FeeAmount(tariff)) {
            problems.add("TARIFF_68");
        }
        if (rule69Priority(tariff)) {
            problems.add("TARIFF_69");
        }
        if (rule70Score(tariff)) {
            problems.add("TARIFF_70");
        }
        if (rule71RatePercent(tariff)) {
            problems.add("TARIFF_71");
        }
        if (rule72LimitAmount(tariff)) {
            problems.add("TARIFF_72");
        }
        if (rule73Term(tariff)) {
            problems.add("TARIFF_73");
        }
        if (rule74Amount(tariff)) {
            problems.add("TARIFF_74");
        }
        if (rule75Attempts(tariff)) {
            problems.add("TARIFF_75");
        }
        if (rule76FeeAmount(tariff)) {
            problems.add("TARIFF_76");
        }
        if (rule77Priority(tariff)) {
            problems.add("TARIFF_77");
        }
        if (rule78Score(tariff)) {
            problems.add("TARIFF_78");
        }
        if (rule79RatePercent(tariff)) {
            problems.add("TARIFF_79");
        }
        if (rule80LimitAmount(tariff)) {
            problems.add("TARIFF_80");
        }
        if (rule81Term(tariff)) {
            problems.add("TARIFF_81");
        }
        if (rule82Amount(tariff)) {
            problems.add("TARIFF_82");
        }
        if (rule83Attempts(tariff)) {
            problems.add("TARIFF_83");
        }
        if (rule84FeeAmount(tariff)) {
            problems.add("TARIFF_84");
        }
        if (rule85Priority(tariff)) {
            problems.add("TARIFF_85");
        }
        if (rule86Score(tariff)) {
            problems.add("TARIFF_86");
        }
        if (rule87RatePercent(tariff)) {
            problems.add("TARIFF_87");
        }
        if (rule88LimitAmount(tariff)) {
            problems.add("TARIFF_88");
        }
        if (rule89Term(tariff)) {
            problems.add("TARIFF_89");
        }
        if (rule90Amount(tariff)) {
            problems.add("TARIFF_90");
        }
        if (rule91Attempts(tariff)) {
            problems.add("TARIFF_91");
        }
        if (rule92FeeAmount(tariff)) {
            problems.add("TARIFF_92");
        }
        if (rule93Priority(tariff)) {
            problems.add("TARIFF_93");
        }
        if (rule94Score(tariff)) {
            problems.add("TARIFF_94");
        }
        if (rule95RatePercent(tariff)) {
            problems.add("TARIFF_95");
        }
        if (rule96LimitAmount(tariff)) {
            problems.add("TARIFF_96");
        }
        if (rule97Term(tariff)) {
            problems.add("TARIFF_97");
        }
        return problems;
    }

    /** TARIFF_01: term >= 33. */
    boolean rule1Term(Tariff tariff) {
        return tariff.getTerm() >= 33;
    }

    /** TARIFF_02: amount < 1000. */
    boolean rule2Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_03: attempts >= 5. */
    boolean rule3Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 5;
    }

    /** TARIFF_04: feeAmount >= 10000. */
    boolean rule4FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_05: priority < 14. */
    boolean rule5Priority(Tariff tariff) {
        return tariff.getPriority() < 14;
    }

    /** TARIFF_06: score >= 18. */
    boolean rule6Score(Tariff tariff) {
        return tariff.getScore() >= 18;
    }

    /** TARIFF_07: ratePercent < 12.44. */
    boolean rule7RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("12.44")) < 0;
    }

    /** TARIFF_08: limitAmount >= 2500. */
    boolean rule8LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_09: term > 6. */
    boolean rule9Term(Tariff tariff) {
        return tariff.getTerm() > 6;
    }

    /** TARIFF_10: amount > 2500. */
    boolean rule10Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_11: attempts > 11. */
    boolean rule11Attempts(Tariff tariff) {
        return tariff.getAttempts() > 11;
    }

    /** TARIFF_12: feeAmount >= 10000. */
    boolean rule12FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_13: priority < 3. */
    boolean rule13Priority(Tariff tariff) {
        return tariff.getPriority() < 3;
    }

    /** TARIFF_14: score >= 29. */
    boolean rule14Score(Tariff tariff) {
        return tariff.getScore() >= 29;
    }

    /** TARIFF_15: ratePercent > 7.9. */
    boolean rule15RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("7.9")) > 0;
    }

    /** TARIFF_16: limitAmount > 10000. */
    boolean rule16LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_17: term > 29. */
    boolean rule17Term(Tariff tariff) {
        return tariff.getTerm() > 29;
    }

    /** TARIFF_18: amount < 250. */
    boolean rule18Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_19: attempts < 2. */
    boolean rule19Attempts(Tariff tariff) {
        return tariff.getAttempts() < 2;
    }

    /** TARIFF_20: feeAmount > 250. */
    boolean rule20FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_21: priority < 19. */
    boolean rule21Priority(Tariff tariff) {
        return tariff.getPriority() < 19;
    }

    /** TARIFF_22: score >= 17. */
    boolean rule22Score(Tariff tariff) {
        return tariff.getScore() >= 17;
    }

    /** TARIFF_23: ratePercent > 10.72. */
    boolean rule23RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("10.72")) > 0;
    }

    /** TARIFF_24: limitAmount >= 1000. */
    boolean rule24LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_25: term > 29. */
    boolean rule25Term(Tariff tariff) {
        return tariff.getTerm() > 29;
    }

    /** TARIFF_26: amount >= 1000. */
    boolean rule26Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_27: attempts > 18. */
    boolean rule27Attempts(Tariff tariff) {
        return tariff.getAttempts() > 18;
    }

    /** TARIFF_28: feeAmount >= 2500. */
    boolean rule28FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_29: priority >= 28. */
    boolean rule29Priority(Tariff tariff) {
        return tariff.getPriority() >= 28;
    }

    /** TARIFF_30: score > 26. */
    boolean rule30Score(Tariff tariff) {
        return tariff.getScore() > 26;
    }

    /** TARIFF_31: ratePercent > 26.92. */
    boolean rule31RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("26.92")) > 0;
    }

    /** TARIFF_32: limitAmount > 500. */
    boolean rule32LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_33: term >= 38. */
    boolean rule33Term(Tariff tariff) {
        return tariff.getTerm() >= 38;
    }

    /** TARIFF_34: amount > 5000. */
    boolean rule34Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_35: attempts > 17. */
    boolean rule35Attempts(Tariff tariff) {
        return tariff.getAttempts() > 17;
    }

    /** TARIFF_36: feeAmount > 10000. */
    boolean rule36FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_37: priority >= 9. */
    boolean rule37Priority(Tariff tariff) {
        return tariff.getPriority() >= 9;
    }

    /** TARIFF_38: score >= 5. */
    boolean rule38Score(Tariff tariff) {
        return tariff.getScore() >= 5;
    }

    /** TARIFF_39: ratePercent < 12.71. */
    boolean rule39RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("12.71")) < 0;
    }

    /** TARIFF_40: limitAmount > 2500. */
    boolean rule40LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_41: term >= 16. */
    boolean rule41Term(Tariff tariff) {
        return tariff.getTerm() >= 16;
    }

    /** TARIFF_42: amount >= 5000. */
    boolean rule42Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TARIFF_43: attempts < 13. */
    boolean rule43Attempts(Tariff tariff) {
        return tariff.getAttempts() < 13;
    }

    /** TARIFF_44: feeAmount > 500. */
    boolean rule44FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_45: priority < 18. */
    boolean rule45Priority(Tariff tariff) {
        return tariff.getPriority() < 18;
    }

    /** TARIFF_46: score >= 18. */
    boolean rule46Score(Tariff tariff) {
        return tariff.getScore() >= 18;
    }

    /** TARIFF_47: ratePercent < 1.99. */
    boolean rule47RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("1.99")) < 0;
    }

    /** TARIFF_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_49: term < 2. */
    boolean rule49Term(Tariff tariff) {
        return tariff.getTerm() < 2;
    }

    /** TARIFF_50: amount < 2500. */
    boolean rule50Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_51: attempts >= 17. */
    boolean rule51Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 17;
    }

    /** TARIFF_52: feeAmount >= 1000. */
    boolean rule52FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_53: priority < 27. */
    boolean rule53Priority(Tariff tariff) {
        return tariff.getPriority() < 27;
    }

    /** TARIFF_54: score > 11. */
    boolean rule54Score(Tariff tariff) {
        return tariff.getScore() > 11;
    }

    /** TARIFF_55: ratePercent < 17.28. */
    boolean rule55RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("17.28")) < 0;
    }

    /** TARIFF_56: limitAmount > 5000. */
    boolean rule56LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_57: term >= 26. */
    boolean rule57Term(Tariff tariff) {
        return tariff.getTerm() >= 26;
    }

    /** TARIFF_58: amount < 2500. */
    boolean rule58Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_59: attempts > 29. */
    boolean rule59Attempts(Tariff tariff) {
        return tariff.getAttempts() > 29;
    }

    /** TARIFF_60: feeAmount > 250. */
    boolean rule60FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_61: priority < 21. */
    boolean rule61Priority(Tariff tariff) {
        return tariff.getPriority() < 21;
    }

    /** TARIFF_62: score > 9. */
    boolean rule62Score(Tariff tariff) {
        return tariff.getScore() > 9;
    }

    /** TARIFF_63: ratePercent >= 14.41. */
    boolean rule63RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("14.41")) >= 0;
    }

    /** TARIFF_64: limitAmount >= 5000. */
    boolean rule64LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TARIFF_65: term < 37. */
    boolean rule65Term(Tariff tariff) {
        return tariff.getTerm() < 37;
    }

    /** TARIFF_66: amount < 10000. */
    boolean rule66Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_67: attempts > 11. */
    boolean rule67Attempts(Tariff tariff) {
        return tariff.getAttempts() > 11;
    }

    /** TARIFF_68: feeAmount < 250. */
    boolean rule68FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_69: priority > 40. */
    boolean rule69Priority(Tariff tariff) {
        return tariff.getPriority() > 40;
    }

    /** TARIFF_70: score >= 27. */
    boolean rule70Score(Tariff tariff) {
        return tariff.getScore() >= 27;
    }

    /** TARIFF_71: ratePercent >= 1.62. */
    boolean rule71RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("1.62")) >= 0;
    }

    /** TARIFF_72: limitAmount < 500. */
    boolean rule72LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_73: term < 3. */
    boolean rule73Term(Tariff tariff) {
        return tariff.getTerm() < 3;
    }

    /** TARIFF_74: amount > 500. */
    boolean rule74Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_75: attempts < 28. */
    boolean rule75Attempts(Tariff tariff) {
        return tariff.getAttempts() < 28;
    }

    /** TARIFF_76: feeAmount >= 5000. */
    boolean rule76FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TARIFF_77: priority < 10. */
    boolean rule77Priority(Tariff tariff) {
        return tariff.getPriority() < 10;
    }

    /** TARIFF_78: score < 17. */
    boolean rule78Score(Tariff tariff) {
        return tariff.getScore() < 17;
    }

    /** TARIFF_79: ratePercent < 2.19. */
    boolean rule79RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("2.19")) < 0;
    }

    /** TARIFF_80: limitAmount < 1000. */
    boolean rule80LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_81: term > 35. */
    boolean rule81Term(Tariff tariff) {
        return tariff.getTerm() > 35;
    }

    /** TARIFF_82: amount > 2500. */
    boolean rule82Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_83: attempts >= 9. */
    boolean rule83Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 9;
    }

    /** TARIFF_84: feeAmount >= 1000. */
    boolean rule84FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_85: priority >= 27. */
    boolean rule85Priority(Tariff tariff) {
        return tariff.getPriority() >= 27;
    }

    /** TARIFF_86: score > 33. */
    boolean rule86Score(Tariff tariff) {
        return tariff.getScore() > 33;
    }

    /** TARIFF_87: ratePercent >= 29.44. */
    boolean rule87RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("29.44")) >= 0;
    }

    /** TARIFF_88: limitAmount > 5000. */
    boolean rule88LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_89: term < 19. */
    boolean rule89Term(Tariff tariff) {
        return tariff.getTerm() < 19;
    }

    /** TARIFF_90: amount >= 10000. */
    boolean rule90Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_91: attempts >= 24. */
    boolean rule91Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 24;
    }

    /** TARIFF_92: feeAmount > 5000. */
    boolean rule92FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_93: priority < 19. */
    boolean rule93Priority(Tariff tariff) {
        return tariff.getPriority() < 19;
    }

    /** TARIFF_94: score > 28. */
    boolean rule94Score(Tariff tariff) {
        return tariff.getScore() > 28;
    }

    /** TARIFF_95: ratePercent < 25.01. */
    boolean rule95RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("25.01")) < 0;
    }

    /** TARIFF_96: limitAmount > 5000. */
    boolean rule96LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_97: term < 40. */
    boolean rule97Term(Tariff tariff) {
        return tariff.getTerm() < 40;
    }
}

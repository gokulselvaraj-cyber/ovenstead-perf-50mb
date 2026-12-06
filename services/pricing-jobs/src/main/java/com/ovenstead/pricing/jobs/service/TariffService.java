package com.ovenstead.pricing.jobs.service;

import com.ovenstead.pricing.jobs.domain.Tariff;
import com.ovenstead.pricing.jobs.repository.TariffRepository;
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
        if (rule1LimitAmount(tariff)) {
            problems.add("TARIFF_01");
        }
        if (rule2Amount(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3Attempts(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4Score(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5FeeAmount(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6RatePercent(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7Priority(tariff)) {
            problems.add("TARIFF_07");
        }
        if (rule8Term(tariff)) {
            problems.add("TARIFF_08");
        }
        if (rule9LimitAmount(tariff)) {
            problems.add("TARIFF_09");
        }
        if (rule10Amount(tariff)) {
            problems.add("TARIFF_10");
        }
        if (rule11Attempts(tariff)) {
            problems.add("TARIFF_11");
        }
        if (rule12Score(tariff)) {
            problems.add("TARIFF_12");
        }
        if (rule13FeeAmount(tariff)) {
            problems.add("TARIFF_13");
        }
        if (rule14RatePercent(tariff)) {
            problems.add("TARIFF_14");
        }
        if (rule15Priority(tariff)) {
            problems.add("TARIFF_15");
        }
        if (rule16Term(tariff)) {
            problems.add("TARIFF_16");
        }
        if (rule17LimitAmount(tariff)) {
            problems.add("TARIFF_17");
        }
        if (rule18Amount(tariff)) {
            problems.add("TARIFF_18");
        }
        if (rule19Attempts(tariff)) {
            problems.add("TARIFF_19");
        }
        if (rule20Score(tariff)) {
            problems.add("TARIFF_20");
        }
        if (rule21FeeAmount(tariff)) {
            problems.add("TARIFF_21");
        }
        if (rule22RatePercent(tariff)) {
            problems.add("TARIFF_22");
        }
        if (rule23Priority(tariff)) {
            problems.add("TARIFF_23");
        }
        if (rule24Term(tariff)) {
            problems.add("TARIFF_24");
        }
        if (rule25LimitAmount(tariff)) {
            problems.add("TARIFF_25");
        }
        if (rule26Amount(tariff)) {
            problems.add("TARIFF_26");
        }
        if (rule27Attempts(tariff)) {
            problems.add("TARIFF_27");
        }
        if (rule28Score(tariff)) {
            problems.add("TARIFF_28");
        }
        if (rule29FeeAmount(tariff)) {
            problems.add("TARIFF_29");
        }
        if (rule30RatePercent(tariff)) {
            problems.add("TARIFF_30");
        }
        if (rule31Priority(tariff)) {
            problems.add("TARIFF_31");
        }
        if (rule32Term(tariff)) {
            problems.add("TARIFF_32");
        }
        if (rule33LimitAmount(tariff)) {
            problems.add("TARIFF_33");
        }
        if (rule34Amount(tariff)) {
            problems.add("TARIFF_34");
        }
        if (rule35Attempts(tariff)) {
            problems.add("TARIFF_35");
        }
        if (rule36Score(tariff)) {
            problems.add("TARIFF_36");
        }
        if (rule37FeeAmount(tariff)) {
            problems.add("TARIFF_37");
        }
        if (rule38RatePercent(tariff)) {
            problems.add("TARIFF_38");
        }
        if (rule39Priority(tariff)) {
            problems.add("TARIFF_39");
        }
        if (rule40Term(tariff)) {
            problems.add("TARIFF_40");
        }
        if (rule41LimitAmount(tariff)) {
            problems.add("TARIFF_41");
        }
        if (rule42Amount(tariff)) {
            problems.add("TARIFF_42");
        }
        if (rule43Attempts(tariff)) {
            problems.add("TARIFF_43");
        }
        if (rule44Score(tariff)) {
            problems.add("TARIFF_44");
        }
        if (rule45FeeAmount(tariff)) {
            problems.add("TARIFF_45");
        }
        if (rule46RatePercent(tariff)) {
            problems.add("TARIFF_46");
        }
        if (rule47Priority(tariff)) {
            problems.add("TARIFF_47");
        }
        if (rule48Term(tariff)) {
            problems.add("TARIFF_48");
        }
        if (rule49LimitAmount(tariff)) {
            problems.add("TARIFF_49");
        }
        if (rule50Amount(tariff)) {
            problems.add("TARIFF_50");
        }
        if (rule51Attempts(tariff)) {
            problems.add("TARIFF_51");
        }
        if (rule52Score(tariff)) {
            problems.add("TARIFF_52");
        }
        if (rule53FeeAmount(tariff)) {
            problems.add("TARIFF_53");
        }
        if (rule54RatePercent(tariff)) {
            problems.add("TARIFF_54");
        }
        if (rule55Priority(tariff)) {
            problems.add("TARIFF_55");
        }
        if (rule56Term(tariff)) {
            problems.add("TARIFF_56");
        }
        if (rule57LimitAmount(tariff)) {
            problems.add("TARIFF_57");
        }
        if (rule58Amount(tariff)) {
            problems.add("TARIFF_58");
        }
        if (rule59Attempts(tariff)) {
            problems.add("TARIFF_59");
        }
        if (rule60Score(tariff)) {
            problems.add("TARIFF_60");
        }
        if (rule61FeeAmount(tariff)) {
            problems.add("TARIFF_61");
        }
        if (rule62RatePercent(tariff)) {
            problems.add("TARIFF_62");
        }
        if (rule63Priority(tariff)) {
            problems.add("TARIFF_63");
        }
        if (rule64Term(tariff)) {
            problems.add("TARIFF_64");
        }
        if (rule65LimitAmount(tariff)) {
            problems.add("TARIFF_65");
        }
        if (rule66Amount(tariff)) {
            problems.add("TARIFF_66");
        }
        if (rule67Attempts(tariff)) {
            problems.add("TARIFF_67");
        }
        if (rule68Score(tariff)) {
            problems.add("TARIFF_68");
        }
        if (rule69FeeAmount(tariff)) {
            problems.add("TARIFF_69");
        }
        if (rule70RatePercent(tariff)) {
            problems.add("TARIFF_70");
        }
        if (rule71Priority(tariff)) {
            problems.add("TARIFF_71");
        }
        if (rule72Term(tariff)) {
            problems.add("TARIFF_72");
        }
        if (rule73LimitAmount(tariff)) {
            problems.add("TARIFF_73");
        }
        if (rule74Amount(tariff)) {
            problems.add("TARIFF_74");
        }
        if (rule75Attempts(tariff)) {
            problems.add("TARIFF_75");
        }
        if (rule76Score(tariff)) {
            problems.add("TARIFF_76");
        }
        if (rule77FeeAmount(tariff)) {
            problems.add("TARIFF_77");
        }
        if (rule78RatePercent(tariff)) {
            problems.add("TARIFF_78");
        }
        if (rule79Priority(tariff)) {
            problems.add("TARIFF_79");
        }
        if (rule80Term(tariff)) {
            problems.add("TARIFF_80");
        }
        if (rule81LimitAmount(tariff)) {
            problems.add("TARIFF_81");
        }
        if (rule82Amount(tariff)) {
            problems.add("TARIFF_82");
        }
        if (rule83Attempts(tariff)) {
            problems.add("TARIFF_83");
        }
        if (rule84Score(tariff)) {
            problems.add("TARIFF_84");
        }
        if (rule85FeeAmount(tariff)) {
            problems.add("TARIFF_85");
        }
        if (rule86RatePercent(tariff)) {
            problems.add("TARIFF_86");
        }
        if (rule87Priority(tariff)) {
            problems.add("TARIFF_87");
        }
        if (rule88Term(tariff)) {
            problems.add("TARIFF_88");
        }
        if (rule89LimitAmount(tariff)) {
            problems.add("TARIFF_89");
        }
        if (rule90Amount(tariff)) {
            problems.add("TARIFF_90");
        }
        if (rule91Attempts(tariff)) {
            problems.add("TARIFF_91");
        }
        if (rule92Score(tariff)) {
            problems.add("TARIFF_92");
        }
        if (rule93FeeAmount(tariff)) {
            problems.add("TARIFF_93");
        }
        if (rule94RatePercent(tariff)) {
            problems.add("TARIFF_94");
        }
        if (rule95Priority(tariff)) {
            problems.add("TARIFF_95");
        }
        if (rule96Term(tariff)) {
            problems.add("TARIFF_96");
        }
        if (rule97LimitAmount(tariff)) {
            problems.add("TARIFF_97");
        }
        if (rule98Amount(tariff)) {
            problems.add("TARIFF_98");
        }
        return problems;
    }

    /** TARIFF_01: limitAmount < 1000. */
    boolean rule1LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_02: amount >= 2500. */
    boolean rule2Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_03: attempts >= 28. */
    boolean rule3Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 28;
    }

    /** TARIFF_04: score < 33. */
    boolean rule4Score(Tariff tariff) {
        return tariff.getScore() < 33;
    }

    /** TARIFF_05: feeAmount > 1000. */
    boolean rule5FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_06: ratePercent > 22.91. */
    boolean rule6RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("22.91")) > 0;
    }

    /** TARIFF_07: priority >= 39. */
    boolean rule7Priority(Tariff tariff) {
        return tariff.getPriority() >= 39;
    }

    /** TARIFF_08: term >= 11. */
    boolean rule8Term(Tariff tariff) {
        return tariff.getTerm() >= 11;
    }

    /** TARIFF_09: limitAmount < 500. */
    boolean rule9LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_10: amount < 1000. */
    boolean rule10Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_11: attempts >= 25. */
    boolean rule11Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 25;
    }

    /** TARIFF_12: score >= 35. */
    boolean rule12Score(Tariff tariff) {
        return tariff.getScore() >= 35;
    }

    /** TARIFF_13: feeAmount < 500. */
    boolean rule13FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_14: ratePercent >= 12.43. */
    boolean rule14RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("12.43")) >= 0;
    }

    /** TARIFF_15: priority >= 10. */
    boolean rule15Priority(Tariff tariff) {
        return tariff.getPriority() >= 10;
    }

    /** TARIFF_16: term >= 34. */
    boolean rule16Term(Tariff tariff) {
        return tariff.getTerm() >= 34;
    }

    /** TARIFF_17: limitAmount < 1000. */
    boolean rule17LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_18: amount < 500. */
    boolean rule18Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_19: attempts >= 19. */
    boolean rule19Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 19;
    }

    /** TARIFF_20: score >= 22. */
    boolean rule20Score(Tariff tariff) {
        return tariff.getScore() >= 22;
    }

    /** TARIFF_21: feeAmount > 10000. */
    boolean rule21FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_22: ratePercent > 20.38. */
    boolean rule22RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("20.38")) > 0;
    }

    /** TARIFF_23: priority < 13. */
    boolean rule23Priority(Tariff tariff) {
        return tariff.getPriority() < 13;
    }

    /** TARIFF_24: term >= 35. */
    boolean rule24Term(Tariff tariff) {
        return tariff.getTerm() >= 35;
    }

    /** TARIFF_25: limitAmount > 250. */
    boolean rule25LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_26: amount < 10000. */
    boolean rule26Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_27: attempts < 40. */
    boolean rule27Attempts(Tariff tariff) {
        return tariff.getAttempts() < 40;
    }

    /** TARIFF_28: score > 18. */
    boolean rule28Score(Tariff tariff) {
        return tariff.getScore() > 18;
    }

    /** TARIFF_29: feeAmount < 1000. */
    boolean rule29FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_30: ratePercent < 12.52. */
    boolean rule30RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("12.52")) < 0;
    }

    /** TARIFF_31: priority >= 38. */
    boolean rule31Priority(Tariff tariff) {
        return tariff.getPriority() >= 38;
    }

    /** TARIFF_32: term >= 5. */
    boolean rule32Term(Tariff tariff) {
        return tariff.getTerm() >= 5;
    }

    /** TARIFF_33: limitAmount > 5000. */
    boolean rule33LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TARIFF_34: amount >= 250. */
    boolean rule34Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_35: attempts >= 3. */
    boolean rule35Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 3;
    }

    /** TARIFF_36: score >= 22. */
    boolean rule36Score(Tariff tariff) {
        return tariff.getScore() >= 22;
    }

    /** TARIFF_37: feeAmount >= 500. */
    boolean rule37FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_38: ratePercent >= 4.89. */
    boolean rule38RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("4.89")) >= 0;
    }

    /** TARIFF_39: priority >= 23. */
    boolean rule39Priority(Tariff tariff) {
        return tariff.getPriority() >= 23;
    }

    /** TARIFF_40: term >= 14. */
    boolean rule40Term(Tariff tariff) {
        return tariff.getTerm() >= 14;
    }

    /** TARIFF_41: limitAmount > 25000. */
    boolean rule41LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_42: amount < 10000. */
    boolean rule42Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_43: attempts < 20. */
    boolean rule43Attempts(Tariff tariff) {
        return tariff.getAttempts() < 20;
    }

    /** TARIFF_44: score < 33. */
    boolean rule44Score(Tariff tariff) {
        return tariff.getScore() < 33;
    }

    /** TARIFF_45: feeAmount > 10000. */
    boolean rule45FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_46: ratePercent >= 16.3. */
    boolean rule46RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("16.3")) >= 0;
    }

    /** TARIFF_47: priority >= 35. */
    boolean rule47Priority(Tariff tariff) {
        return tariff.getPriority() >= 35;
    }

    /** TARIFF_48: term >= 20. */
    boolean rule48Term(Tariff tariff) {
        return tariff.getTerm() >= 20;
    }

    /** TARIFF_49: limitAmount > 2500. */
    boolean rule49LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_50: amount >= 1000. */
    boolean rule50Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_51: attempts > 17. */
    boolean rule51Attempts(Tariff tariff) {
        return tariff.getAttempts() > 17;
    }

    /** TARIFF_52: score >= 36. */
    boolean rule52Score(Tariff tariff) {
        return tariff.getScore() >= 36;
    }

    /** TARIFF_53: feeAmount < 500. */
    boolean rule53FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_54: ratePercent >= 9.46. */
    boolean rule54RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("9.46")) >= 0;
    }

    /** TARIFF_55: priority < 39. */
    boolean rule55Priority(Tariff tariff) {
        return tariff.getPriority() < 39;
    }

    /** TARIFF_56: term > 28. */
    boolean rule56Term(Tariff tariff) {
        return tariff.getTerm() > 28;
    }

    /** TARIFF_57: limitAmount > 10000. */
    boolean rule57LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_58: amount < 25000. */
    boolean rule58Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_59: attempts >= 17. */
    boolean rule59Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 17;
    }

    /** TARIFF_60: score < 32. */
    boolean rule60Score(Tariff tariff) {
        return tariff.getScore() < 32;
    }

    /** TARIFF_61: feeAmount > 10000. */
    boolean rule61FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_62: ratePercent < 5.4. */
    boolean rule62RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("5.4")) < 0;
    }

    /** TARIFF_63: priority < 32. */
    boolean rule63Priority(Tariff tariff) {
        return tariff.getPriority() < 32;
    }

    /** TARIFF_64: term > 12. */
    boolean rule64Term(Tariff tariff) {
        return tariff.getTerm() > 12;
    }

    /** TARIFF_65: limitAmount >= 25000. */
    boolean rule65LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_66: amount < 250. */
    boolean rule66Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_67: attempts > 27. */
    boolean rule67Attempts(Tariff tariff) {
        return tariff.getAttempts() > 27;
    }

    /** TARIFF_68: score > 18. */
    boolean rule68Score(Tariff tariff) {
        return tariff.getScore() > 18;
    }

    /** TARIFF_69: feeAmount >= 1000. */
    boolean rule69FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_70: ratePercent < 11.65. */
    boolean rule70RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("11.65")) < 0;
    }

    /** TARIFF_71: priority >= 33. */
    boolean rule71Priority(Tariff tariff) {
        return tariff.getPriority() >= 33;
    }

    /** TARIFF_72: term >= 12. */
    boolean rule72Term(Tariff tariff) {
        return tariff.getTerm() >= 12;
    }

    /** TARIFF_73: limitAmount < 1000. */
    boolean rule73LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_74: amount > 500. */
    boolean rule74Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_75: attempts > 29. */
    boolean rule75Attempts(Tariff tariff) {
        return tariff.getAttempts() > 29;
    }

    /** TARIFF_76: score >= 9. */
    boolean rule76Score(Tariff tariff) {
        return tariff.getScore() >= 9;
    }

    /** TARIFF_77: feeAmount > 25000. */
    boolean rule77FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_78: ratePercent >= 24.46. */
    boolean rule78RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("24.46")) >= 0;
    }

    /** TARIFF_79: priority > 39. */
    boolean rule79Priority(Tariff tariff) {
        return tariff.getPriority() > 39;
    }

    /** TARIFF_80: term < 38. */
    boolean rule80Term(Tariff tariff) {
        return tariff.getTerm() < 38;
    }

    /** TARIFF_81: limitAmount >= 2500. */
    boolean rule81LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_82: amount < 1000. */
    boolean rule82Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_83: attempts >= 21. */
    boolean rule83Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 21;
    }

    /** TARIFF_84: score > 29. */
    boolean rule84Score(Tariff tariff) {
        return tariff.getScore() > 29;
    }

    /** TARIFF_85: feeAmount > 1000. */
    boolean rule85FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_86: ratePercent > 7.65. */
    boolean rule86RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("7.65")) > 0;
    }

    /** TARIFF_87: priority < 32. */
    boolean rule87Priority(Tariff tariff) {
        return tariff.getPriority() < 32;
    }

    /** TARIFF_88: term > 31. */
    boolean rule88Term(Tariff tariff) {
        return tariff.getTerm() > 31;
    }

    /** TARIFF_89: limitAmount > 25000. */
    boolean rule89LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_90: amount > 10000. */
    boolean rule90Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_91: attempts > 18. */
    boolean rule91Attempts(Tariff tariff) {
        return tariff.getAttempts() > 18;
    }

    /** TARIFF_92: score < 9. */
    boolean rule92Score(Tariff tariff) {
        return tariff.getScore() < 9;
    }

    /** TARIFF_93: feeAmount < 250. */
    boolean rule93FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_94: ratePercent >= 19.61. */
    boolean rule94RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("19.61")) >= 0;
    }

    /** TARIFF_95: priority > 14. */
    boolean rule95Priority(Tariff tariff) {
        return tariff.getPriority() > 14;
    }

    /** TARIFF_96: term > 15. */
    boolean rule96Term(Tariff tariff) {
        return tariff.getTerm() > 15;
    }

    /** TARIFF_97: limitAmount > 10000. */
    boolean rule97LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_98: amount < 5000. */
    boolean rule98Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}

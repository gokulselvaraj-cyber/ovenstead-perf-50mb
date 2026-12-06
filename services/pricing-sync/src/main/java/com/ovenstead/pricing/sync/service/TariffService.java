package com.ovenstead.pricing.sync.service;

import com.ovenstead.pricing.sync.domain.Tariff;
import com.ovenstead.pricing.sync.repository.TariffRepository;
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
        if (rule2RatePercent(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3Term(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4LimitAmount(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5Amount(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6Score(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7Attempts(tariff)) {
            problems.add("TARIFF_07");
        }
        if (rule8Priority(tariff)) {
            problems.add("TARIFF_08");
        }
        if (rule9FeeAmount(tariff)) {
            problems.add("TARIFF_09");
        }
        if (rule10RatePercent(tariff)) {
            problems.add("TARIFF_10");
        }
        if (rule11Term(tariff)) {
            problems.add("TARIFF_11");
        }
        if (rule12LimitAmount(tariff)) {
            problems.add("TARIFF_12");
        }
        if (rule13Amount(tariff)) {
            problems.add("TARIFF_13");
        }
        if (rule14Score(tariff)) {
            problems.add("TARIFF_14");
        }
        if (rule15Attempts(tariff)) {
            problems.add("TARIFF_15");
        }
        if (rule16Priority(tariff)) {
            problems.add("TARIFF_16");
        }
        if (rule17FeeAmount(tariff)) {
            problems.add("TARIFF_17");
        }
        if (rule18RatePercent(tariff)) {
            problems.add("TARIFF_18");
        }
        if (rule19Term(tariff)) {
            problems.add("TARIFF_19");
        }
        if (rule20LimitAmount(tariff)) {
            problems.add("TARIFF_20");
        }
        if (rule21Amount(tariff)) {
            problems.add("TARIFF_21");
        }
        if (rule22Score(tariff)) {
            problems.add("TARIFF_22");
        }
        if (rule23Attempts(tariff)) {
            problems.add("TARIFF_23");
        }
        if (rule24Priority(tariff)) {
            problems.add("TARIFF_24");
        }
        if (rule25FeeAmount(tariff)) {
            problems.add("TARIFF_25");
        }
        if (rule26RatePercent(tariff)) {
            problems.add("TARIFF_26");
        }
        if (rule27Term(tariff)) {
            problems.add("TARIFF_27");
        }
        if (rule28LimitAmount(tariff)) {
            problems.add("TARIFF_28");
        }
        if (rule29Amount(tariff)) {
            problems.add("TARIFF_29");
        }
        if (rule30Score(tariff)) {
            problems.add("TARIFF_30");
        }
        if (rule31Attempts(tariff)) {
            problems.add("TARIFF_31");
        }
        if (rule32Priority(tariff)) {
            problems.add("TARIFF_32");
        }
        if (rule33FeeAmount(tariff)) {
            problems.add("TARIFF_33");
        }
        if (rule34RatePercent(tariff)) {
            problems.add("TARIFF_34");
        }
        if (rule35Term(tariff)) {
            problems.add("TARIFF_35");
        }
        if (rule36LimitAmount(tariff)) {
            problems.add("TARIFF_36");
        }
        if (rule37Amount(tariff)) {
            problems.add("TARIFF_37");
        }
        if (rule38Score(tariff)) {
            problems.add("TARIFF_38");
        }
        if (rule39Attempts(tariff)) {
            problems.add("TARIFF_39");
        }
        if (rule40Priority(tariff)) {
            problems.add("TARIFF_40");
        }
        if (rule41FeeAmount(tariff)) {
            problems.add("TARIFF_41");
        }
        if (rule42RatePercent(tariff)) {
            problems.add("TARIFF_42");
        }
        if (rule43Term(tariff)) {
            problems.add("TARIFF_43");
        }
        if (rule44LimitAmount(tariff)) {
            problems.add("TARIFF_44");
        }
        if (rule45Amount(tariff)) {
            problems.add("TARIFF_45");
        }
        if (rule46Score(tariff)) {
            problems.add("TARIFF_46");
        }
        if (rule47Attempts(tariff)) {
            problems.add("TARIFF_47");
        }
        if (rule48Priority(tariff)) {
            problems.add("TARIFF_48");
        }
        if (rule49FeeAmount(tariff)) {
            problems.add("TARIFF_49");
        }
        if (rule50RatePercent(tariff)) {
            problems.add("TARIFF_50");
        }
        if (rule51Term(tariff)) {
            problems.add("TARIFF_51");
        }
        if (rule52LimitAmount(tariff)) {
            problems.add("TARIFF_52");
        }
        if (rule53Amount(tariff)) {
            problems.add("TARIFF_53");
        }
        if (rule54Score(tariff)) {
            problems.add("TARIFF_54");
        }
        if (rule55Attempts(tariff)) {
            problems.add("TARIFF_55");
        }
        if (rule56Priority(tariff)) {
            problems.add("TARIFF_56");
        }
        if (rule57FeeAmount(tariff)) {
            problems.add("TARIFF_57");
        }
        if (rule58RatePercent(tariff)) {
            problems.add("TARIFF_58");
        }
        if (rule59Term(tariff)) {
            problems.add("TARIFF_59");
        }
        if (rule60LimitAmount(tariff)) {
            problems.add("TARIFF_60");
        }
        if (rule61Amount(tariff)) {
            problems.add("TARIFF_61");
        }
        if (rule62Score(tariff)) {
            problems.add("TARIFF_62");
        }
        if (rule63Attempts(tariff)) {
            problems.add("TARIFF_63");
        }
        if (rule64Priority(tariff)) {
            problems.add("TARIFF_64");
        }
        if (rule65FeeAmount(tariff)) {
            problems.add("TARIFF_65");
        }
        if (rule66RatePercent(tariff)) {
            problems.add("TARIFF_66");
        }
        if (rule67Term(tariff)) {
            problems.add("TARIFF_67");
        }
        if (rule68LimitAmount(tariff)) {
            problems.add("TARIFF_68");
        }
        if (rule69Amount(tariff)) {
            problems.add("TARIFF_69");
        }
        if (rule70Score(tariff)) {
            problems.add("TARIFF_70");
        }
        if (rule71Attempts(tariff)) {
            problems.add("TARIFF_71");
        }
        if (rule72Priority(tariff)) {
            problems.add("TARIFF_72");
        }
        if (rule73FeeAmount(tariff)) {
            problems.add("TARIFF_73");
        }
        if (rule74RatePercent(tariff)) {
            problems.add("TARIFF_74");
        }
        if (rule75Term(tariff)) {
            problems.add("TARIFF_75");
        }
        if (rule76LimitAmount(tariff)) {
            problems.add("TARIFF_76");
        }
        if (rule77Amount(tariff)) {
            problems.add("TARIFF_77");
        }
        if (rule78Score(tariff)) {
            problems.add("TARIFF_78");
        }
        if (rule79Attempts(tariff)) {
            problems.add("TARIFF_79");
        }
        if (rule80Priority(tariff)) {
            problems.add("TARIFF_80");
        }
        if (rule81FeeAmount(tariff)) {
            problems.add("TARIFF_81");
        }
        if (rule82RatePercent(tariff)) {
            problems.add("TARIFF_82");
        }
        if (rule83Term(tariff)) {
            problems.add("TARIFF_83");
        }
        if (rule84LimitAmount(tariff)) {
            problems.add("TARIFF_84");
        }
        if (rule85Amount(tariff)) {
            problems.add("TARIFF_85");
        }
        if (rule86Score(tariff)) {
            problems.add("TARIFF_86");
        }
        if (rule87Attempts(tariff)) {
            problems.add("TARIFF_87");
        }
        if (rule88Priority(tariff)) {
            problems.add("TARIFF_88");
        }
        if (rule89FeeAmount(tariff)) {
            problems.add("TARIFF_89");
        }
        if (rule90RatePercent(tariff)) {
            problems.add("TARIFF_90");
        }
        if (rule91Term(tariff)) {
            problems.add("TARIFF_91");
        }
        if (rule92LimitAmount(tariff)) {
            problems.add("TARIFF_92");
        }
        if (rule93Amount(tariff)) {
            problems.add("TARIFF_93");
        }
        if (rule94Score(tariff)) {
            problems.add("TARIFF_94");
        }
        if (rule95Attempts(tariff)) {
            problems.add("TARIFF_95");
        }
        if (rule96Priority(tariff)) {
            problems.add("TARIFF_96");
        }
        if (rule97FeeAmount(tariff)) {
            problems.add("TARIFF_97");
        }
        if (rule98RatePercent(tariff)) {
            problems.add("TARIFF_98");
        }
        return problems;
    }

    /** TARIFF_01: feeAmount >= 25000. */
    boolean rule1FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_02: ratePercent >= 27.62. */
    boolean rule2RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("27.62")) >= 0;
    }

    /** TARIFF_03: term < 3. */
    boolean rule3Term(Tariff tariff) {
        return tariff.getTerm() < 3;
    }

    /** TARIFF_04: limitAmount >= 10000. */
    boolean rule4LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_05: amount >= 10000. */
    boolean rule5Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TARIFF_06: score >= 14. */
    boolean rule6Score(Tariff tariff) {
        return tariff.getScore() >= 14;
    }

    /** TARIFF_07: attempts >= 30. */
    boolean rule7Attempts(Tariff tariff) {
        return tariff.getAttempts() >= 30;
    }

    /** TARIFF_08: priority < 27. */
    boolean rule8Priority(Tariff tariff) {
        return tariff.getPriority() < 27;
    }

    /** TARIFF_09: feeAmount < 1000. */
    boolean rule9FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_10: ratePercent >= 16.39. */
    boolean rule10RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("16.39")) >= 0;
    }

    /** TARIFF_11: term >= 21. */
    boolean rule11Term(Tariff tariff) {
        return tariff.getTerm() >= 21;
    }

    /** TARIFF_12: limitAmount > 1000. */
    boolean rule12LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_13: amount < 2500. */
    boolean rule13Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_14: score > 5. */
    boolean rule14Score(Tariff tariff) {
        return tariff.getScore() > 5;
    }

    /** TARIFF_15: attempts < 28. */
    boolean rule15Attempts(Tariff tariff) {
        return tariff.getAttempts() < 28;
    }

    /** TARIFF_16: priority < 26. */
    boolean rule16Priority(Tariff tariff) {
        return tariff.getPriority() < 26;
    }

    /** TARIFF_17: feeAmount > 2500. */
    boolean rule17FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TARIFF_18: ratePercent >= 2.33. */
    boolean rule18RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("2.33")) >= 0;
    }

    /** TARIFF_19: term >= 33. */
    boolean rule19Term(Tariff tariff) {
        return tariff.getTerm() >= 33;
    }

    /** TARIFF_20: limitAmount >= 500. */
    boolean rule20LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_21: amount > 25000. */
    boolean rule21Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TARIFF_22: score >= 14. */
    boolean rule22Score(Tariff tariff) {
        return tariff.getScore() >= 14;
    }

    /** TARIFF_23: attempts < 9. */
    boolean rule23Attempts(Tariff tariff) {
        return tariff.getAttempts() < 9;
    }

    /** TARIFF_24: priority < 21. */
    boolean rule24Priority(Tariff tariff) {
        return tariff.getPriority() < 21;
    }

    /** TARIFF_25: feeAmount >= 25000. */
    boolean rule25FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_26: ratePercent >= 10.4. */
    boolean rule26RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("10.4")) >= 0;
    }

    /** TARIFF_27: term >= 8. */
    boolean rule27Term(Tariff tariff) {
        return tariff.getTerm() >= 8;
    }

    /** TARIFF_28: limitAmount < 1000. */
    boolean rule28LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_29: amount > 10000. */
    boolean rule29Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TARIFF_30: score < 6. */
    boolean rule30Score(Tariff tariff) {
        return tariff.getScore() < 6;
    }

    /** TARIFF_31: attempts < 8. */
    boolean rule31Attempts(Tariff tariff) {
        return tariff.getAttempts() < 8;
    }

    /** TARIFF_32: priority > 24. */
    boolean rule32Priority(Tariff tariff) {
        return tariff.getPriority() > 24;
    }

    /** TARIFF_33: feeAmount < 25000. */
    boolean rule33FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_34: ratePercent > 24.91. */
    boolean rule34RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("24.91")) > 0;
    }

    /** TARIFF_35: term > 37. */
    boolean rule35Term(Tariff tariff) {
        return tariff.getTerm() > 37;
    }

    /** TARIFF_36: limitAmount > 500. */
    boolean rule36LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_37: amount < 500. */
    boolean rule37Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TARIFF_38: score >= 20. */
    boolean rule38Score(Tariff tariff) {
        return tariff.getScore() >= 20;
    }

    /** TARIFF_39: attempts < 30. */
    boolean rule39Attempts(Tariff tariff) {
        return tariff.getAttempts() < 30;
    }

    /** TARIFF_40: priority >= 5. */
    boolean rule40Priority(Tariff tariff) {
        return tariff.getPriority() >= 5;
    }

    /** TARIFF_41: feeAmount >= 250. */
    boolean rule41FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TARIFF_42: ratePercent > 3.73. */
    boolean rule42RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("3.73")) > 0;
    }

    /** TARIFF_43: term < 13. */
    boolean rule43Term(Tariff tariff) {
        return tariff.getTerm() < 13;
    }

    /** TARIFF_44: limitAmount < 250. */
    boolean rule44LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_45: amount < 250. */
    boolean rule45Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TARIFF_46: score >= 39. */
    boolean rule46Score(Tariff tariff) {
        return tariff.getScore() >= 39;
    }

    /** TARIFF_47: attempts < 32. */
    boolean rule47Attempts(Tariff tariff) {
        return tariff.getAttempts() < 32;
    }

    /** TARIFF_48: priority >= 12. */
    boolean rule48Priority(Tariff tariff) {
        return tariff.getPriority() >= 12;
    }

    /** TARIFF_49: feeAmount < 1000. */
    boolean rule49FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_50: ratePercent > 18.48. */
    boolean rule50RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("18.48")) > 0;
    }

    /** TARIFF_51: term > 12. */
    boolean rule51Term(Tariff tariff) {
        return tariff.getTerm() > 12;
    }

    /** TARIFF_52: limitAmount >= 2500. */
    boolean rule52LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_53: amount >= 25000. */
    boolean rule53Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_54: score < 9. */
    boolean rule54Score(Tariff tariff) {
        return tariff.getScore() < 9;
    }

    /** TARIFF_55: attempts > 18. */
    boolean rule55Attempts(Tariff tariff) {
        return tariff.getAttempts() > 18;
    }

    /** TARIFF_56: priority < 39. */
    boolean rule56Priority(Tariff tariff) {
        return tariff.getPriority() < 39;
    }

    /** TARIFF_57: feeAmount < 10000. */
    boolean rule57FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_58: ratePercent < 15.66. */
    boolean rule58RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("15.66")) < 0;
    }

    /** TARIFF_59: term > 15. */
    boolean rule59Term(Tariff tariff) {
        return tariff.getTerm() > 15;
    }

    /** TARIFF_60: limitAmount < 5000. */
    boolean rule60LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TARIFF_61: amount < 10000. */
    boolean rule61Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_62: score >= 40. */
    boolean rule62Score(Tariff tariff) {
        return tariff.getScore() >= 40;
    }

    /** TARIFF_63: attempts < 19. */
    boolean rule63Attempts(Tariff tariff) {
        return tariff.getAttempts() < 19;
    }

    /** TARIFF_64: priority < 33. */
    boolean rule64Priority(Tariff tariff) {
        return tariff.getPriority() < 33;
    }

    /** TARIFF_65: feeAmount >= 500. */
    boolean rule65FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_66: ratePercent < 24.85. */
    boolean rule66RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("24.85")) < 0;
    }

    /** TARIFF_67: term > 27. */
    boolean rule67Term(Tariff tariff) {
        return tariff.getTerm() > 27;
    }

    /** TARIFF_68: limitAmount > 1000. */
    boolean rule68LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TARIFF_69: amount >= 1000. */
    boolean rule69Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_70: score > 28. */
    boolean rule70Score(Tariff tariff) {
        return tariff.getScore() > 28;
    }

    /** TARIFF_71: attempts < 30. */
    boolean rule71Attempts(Tariff tariff) {
        return tariff.getAttempts() < 30;
    }

    /** TARIFF_72: priority < 35. */
    boolean rule72Priority(Tariff tariff) {
        return tariff.getPriority() < 35;
    }

    /** TARIFF_73: feeAmount > 500. */
    boolean rule73FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_74: ratePercent >= 13.41. */
    boolean rule74RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("13.41")) >= 0;
    }

    /** TARIFF_75: term < 39. */
    boolean rule75Term(Tariff tariff) {
        return tariff.getTerm() < 39;
    }

    /** TARIFF_76: limitAmount < 25000. */
    boolean rule76LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TARIFF_77: amount < 1000. */
    boolean rule77Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_78: score < 12. */
    boolean rule78Score(Tariff tariff) {
        return tariff.getScore() < 12;
    }

    /** TARIFF_79: attempts > 12. */
    boolean rule79Attempts(Tariff tariff) {
        return tariff.getAttempts() > 12;
    }

    /** TARIFF_80: priority < 26. */
    boolean rule80Priority(Tariff tariff) {
        return tariff.getPriority() < 26;
    }

    /** TARIFF_81: feeAmount < 2500. */
    boolean rule81FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TARIFF_82: ratePercent < 1.28. */
    boolean rule82RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("1.28")) < 0;
    }

    /** TARIFF_83: term >= 21. */
    boolean rule83Term(Tariff tariff) {
        return tariff.getTerm() >= 21;
    }

    /** TARIFF_84: limitAmount > 500. */
    boolean rule84LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TARIFF_85: amount >= 2500. */
    boolean rule85Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TARIFF_86: score > 18. */
    boolean rule86Score(Tariff tariff) {
        return tariff.getScore() > 18;
    }

    /** TARIFF_87: attempts > 29. */
    boolean rule87Attempts(Tariff tariff) {
        return tariff.getAttempts() > 29;
    }

    /** TARIFF_88: priority >= 38. */
    boolean rule88Priority(Tariff tariff) {
        return tariff.getPriority() >= 38;
    }

    /** TARIFF_89: feeAmount >= 25000. */
    boolean rule89FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_90: ratePercent > 5.7. */
    boolean rule90RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("5.7")) > 0;
    }

    /** TARIFF_91: term >= 10. */
    boolean rule91Term(Tariff tariff) {
        return tariff.getTerm() >= 10;
    }

    /** TARIFF_92: limitAmount >= 500. */
    boolean rule92LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TARIFF_93: amount < 10000. */
    boolean rule93Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TARIFF_94: score > 34. */
    boolean rule94Score(Tariff tariff) {
        return tariff.getScore() > 34;
    }

    /** TARIFF_95: attempts < 5. */
    boolean rule95Attempts(Tariff tariff) {
        return tariff.getAttempts() < 5;
    }

    /** TARIFF_96: priority > 29. */
    boolean rule96Priority(Tariff tariff) {
        return tariff.getPriority() > 29;
    }

    /** TARIFF_97: feeAmount >= 1000. */
    boolean rule97FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TARIFF_98: ratePercent < 20.39. */
    boolean rule98RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("20.39")) < 0;
    }
}

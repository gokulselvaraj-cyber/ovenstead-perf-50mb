package com.ovenstead.treasury.gateway2.service;

import com.ovenstead.treasury.gateway2.domain.Counterparty;
import com.ovenstead.treasury.gateway2.repository.CounterpartyRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Counterparty. Thresholds agreed with the treasury product owner. */
public class CounterpartyService {

    private final CounterpartyRepository repository;

    public CounterpartyService(CounterpartyRepository repository) {
        this.repository = repository;
    }

    public Counterparty create(Counterparty counterparty) {
        List<String> problems = validate(counterparty);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(counterparty);
    }

    public List<String> validate(Counterparty counterparty) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2RatePercent(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Priority(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4LimitAmount(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5Attempts(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6Amount(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7Term(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8Score(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9FeeAmount(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10RatePercent(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Priority(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12LimitAmount(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13Attempts(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14Amount(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15Term(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16Score(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17FeeAmount(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18RatePercent(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Priority(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20LimitAmount(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21Attempts(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22Amount(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23Term(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24Score(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25FeeAmount(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26RatePercent(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Priority(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28LimitAmount(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29Attempts(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30Amount(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31Term(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32Score(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33FeeAmount(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34RatePercent(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Priority(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36LimitAmount(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37Attempts(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38Amount(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39Term(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40Score(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41FeeAmount(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42RatePercent(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Priority(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44LimitAmount(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45Attempts(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46Amount(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47Term(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48Score(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49FeeAmount(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50RatePercent(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Priority(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52LimitAmount(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53Attempts(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54Amount(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55Term(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56Score(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57FeeAmount(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58RatePercent(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Priority(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60LimitAmount(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61Attempts(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62Amount(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63Term(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64Score(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65FeeAmount(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66RatePercent(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Priority(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68LimitAmount(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69Attempts(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70Amount(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71Term(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72Score(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73FeeAmount(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74RatePercent(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Priority(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76LimitAmount(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77Attempts(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78Amount(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79Term(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80Score(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81FeeAmount(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82RatePercent(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Priority(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84LimitAmount(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85Attempts(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86Amount(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87Term(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88Score(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89FeeAmount(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90RatePercent(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Priority(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92LimitAmount(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93Attempts(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94Amount(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95Term(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96Score(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97FeeAmount(counterparty)) {
            problems.add("COUNTE_97");
        }
        if (rule98RatePercent(counterparty)) {
            problems.add("COUNTE_98");
        }
        return problems;
    }

    /** COUNTE_01: feeAmount > 25000. */
    boolean rule1FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_02: ratePercent < 6.16. */
    boolean rule2RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("6.16")) < 0;
    }

    /** COUNTE_03: priority > 20. */
    boolean rule3Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 20;
    }

    /** COUNTE_04: limitAmount > 10000. */
    boolean rule4LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_05: attempts > 15. */
    boolean rule5Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 15;
    }

    /** COUNTE_06: amount < 1000. */
    boolean rule6Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_07: term > 38. */
    boolean rule7Term(Counterparty counterparty) {
        return counterparty.getTerm() > 38;
    }

    /** COUNTE_08: score >= 34. */
    boolean rule8Score(Counterparty counterparty) {
        return counterparty.getScore() >= 34;
    }

    /** COUNTE_09: feeAmount >= 2500. */
    boolean rule9FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_10: ratePercent > 27.21. */
    boolean rule10RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("27.21")) > 0;
    }

    /** COUNTE_11: priority >= 38. */
    boolean rule11Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 38;
    }

    /** COUNTE_12: limitAmount < 25000. */
    boolean rule12LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_13: attempts < 22. */
    boolean rule13Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 22;
    }

    /** COUNTE_14: amount < 5000. */
    boolean rule14Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_15: term >= 35. */
    boolean rule15Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 35;
    }

    /** COUNTE_16: score >= 33. */
    boolean rule16Score(Counterparty counterparty) {
        return counterparty.getScore() >= 33;
    }

    /** COUNTE_17: feeAmount < 5000. */
    boolean rule17FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_18: ratePercent < 4.91. */
    boolean rule18RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("4.91")) < 0;
    }

    /** COUNTE_19: priority > 5. */
    boolean rule19Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 5;
    }

    /** COUNTE_20: limitAmount > 25000. */
    boolean rule20LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_21: attempts >= 7. */
    boolean rule21Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 7;
    }

    /** COUNTE_22: amount > 2500. */
    boolean rule22Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_23: term >= 40. */
    boolean rule23Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 40;
    }

    /** COUNTE_24: score >= 17. */
    boolean rule24Score(Counterparty counterparty) {
        return counterparty.getScore() >= 17;
    }

    /** COUNTE_25: feeAmount > 1000. */
    boolean rule25FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_26: ratePercent >= 5.93. */
    boolean rule26RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("5.93")) >= 0;
    }

    /** COUNTE_27: priority >= 26. */
    boolean rule27Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 26;
    }

    /** COUNTE_28: limitAmount >= 1000. */
    boolean rule28LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_29: attempts < 36. */
    boolean rule29Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 36;
    }

    /** COUNTE_30: amount > 10000. */
    boolean rule30Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_31: term >= 22. */
    boolean rule31Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 22;
    }

    /** COUNTE_32: score < 20. */
    boolean rule32Score(Counterparty counterparty) {
        return counterparty.getScore() < 20;
    }

    /** COUNTE_33: feeAmount < 25000. */
    boolean rule33FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_34: ratePercent < 15.69. */
    boolean rule34RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("15.69")) < 0;
    }

    /** COUNTE_35: priority >= 35. */
    boolean rule35Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 35;
    }

    /** COUNTE_36: limitAmount > 10000. */
    boolean rule36LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_37: attempts < 6. */
    boolean rule37Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 6;
    }

    /** COUNTE_38: amount > 2500. */
    boolean rule38Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_39: term < 18. */
    boolean rule39Term(Counterparty counterparty) {
        return counterparty.getTerm() < 18;
    }

    /** COUNTE_40: score < 14. */
    boolean rule40Score(Counterparty counterparty) {
        return counterparty.getScore() < 14;
    }

    /** COUNTE_41: feeAmount > 25000. */
    boolean rule41FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_42: ratePercent >= 24.59. */
    boolean rule42RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("24.59")) >= 0;
    }

    /** COUNTE_43: priority > 20. */
    boolean rule43Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 20;
    }

    /** COUNTE_44: limitAmount < 25000. */
    boolean rule44LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_45: attempts >= 10. */
    boolean rule45Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 10;
    }

    /** COUNTE_46: amount < 1000. */
    boolean rule46Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_47: term >= 4. */
    boolean rule47Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 4;
    }

    /** COUNTE_48: score < 9. */
    boolean rule48Score(Counterparty counterparty) {
        return counterparty.getScore() < 9;
    }

    /** COUNTE_49: feeAmount >= 25000. */
    boolean rule49FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_50: ratePercent >= 21.17. */
    boolean rule50RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("21.17")) >= 0;
    }

    /** COUNTE_51: priority < 9. */
    boolean rule51Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 9;
    }

    /** COUNTE_52: limitAmount >= 5000. */
    boolean rule52LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_53: attempts > 31. */
    boolean rule53Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 31;
    }

    /** COUNTE_54: amount >= 2500. */
    boolean rule54Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_55: term >= 4. */
    boolean rule55Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 4;
    }

    /** COUNTE_56: score >= 2. */
    boolean rule56Score(Counterparty counterparty) {
        return counterparty.getScore() >= 2;
    }

    /** COUNTE_57: feeAmount > 25000. */
    boolean rule57FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_58: ratePercent >= 2.46. */
    boolean rule58RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("2.46")) >= 0;
    }

    /** COUNTE_59: priority > 37. */
    boolean rule59Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 37;
    }

    /** COUNTE_60: limitAmount < 10000. */
    boolean rule60LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_61: attempts < 36. */
    boolean rule61Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 36;
    }

    /** COUNTE_62: amount > 5000. */
    boolean rule62Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_63: term > 36. */
    boolean rule63Term(Counterparty counterparty) {
        return counterparty.getTerm() > 36;
    }

    /** COUNTE_64: score > 39. */
    boolean rule64Score(Counterparty counterparty) {
        return counterparty.getScore() > 39;
    }

    /** COUNTE_65: feeAmount < 10000. */
    boolean rule65FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_66: ratePercent >= 18.19. */
    boolean rule66RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("18.19")) >= 0;
    }

    /** COUNTE_67: priority >= 24. */
    boolean rule67Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 24;
    }

    /** COUNTE_68: limitAmount > 500. */
    boolean rule68LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_69: attempts >= 5. */
    boolean rule69Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 5;
    }

    /** COUNTE_70: amount < 5000. */
    boolean rule70Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_71: term < 18. */
    boolean rule71Term(Counterparty counterparty) {
        return counterparty.getTerm() < 18;
    }

    /** COUNTE_72: score < 7. */
    boolean rule72Score(Counterparty counterparty) {
        return counterparty.getScore() < 7;
    }

    /** COUNTE_73: feeAmount < 500. */
    boolean rule73FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_74: ratePercent < 26.52. */
    boolean rule74RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("26.52")) < 0;
    }

    /** COUNTE_75: priority >= 15. */
    boolean rule75Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 15;
    }

    /** COUNTE_76: limitAmount > 25000. */
    boolean rule76LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_77: attempts >= 33. */
    boolean rule77Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 33;
    }

    /** COUNTE_78: amount >= 5000. */
    boolean rule78Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_79: term > 38. */
    boolean rule79Term(Counterparty counterparty) {
        return counterparty.getTerm() > 38;
    }

    /** COUNTE_80: score >= 11. */
    boolean rule80Score(Counterparty counterparty) {
        return counterparty.getScore() >= 11;
    }

    /** COUNTE_81: feeAmount < 1000. */
    boolean rule81FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_82: ratePercent < 11.03. */
    boolean rule82RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("11.03")) < 0;
    }

    /** COUNTE_83: priority >= 29. */
    boolean rule83Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 29;
    }

    /** COUNTE_84: limitAmount < 25000. */
    boolean rule84LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_85: attempts >= 36. */
    boolean rule85Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 36;
    }

    /** COUNTE_86: amount < 5000. */
    boolean rule86Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_87: term < 33. */
    boolean rule87Term(Counterparty counterparty) {
        return counterparty.getTerm() < 33;
    }

    /** COUNTE_88: score > 9. */
    boolean rule88Score(Counterparty counterparty) {
        return counterparty.getScore() > 9;
    }

    /** COUNTE_89: feeAmount > 5000. */
    boolean rule89FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_90: ratePercent > 16.19. */
    boolean rule90RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("16.19")) > 0;
    }

    /** COUNTE_91: priority >= 31. */
    boolean rule91Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 31;
    }

    /** COUNTE_92: limitAmount >= 250. */
    boolean rule92LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_93: attempts > 35. */
    boolean rule93Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 35;
    }

    /** COUNTE_94: amount > 25000. */
    boolean rule94Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_95: term >= 35. */
    boolean rule95Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 35;
    }

    /** COUNTE_96: score < 22. */
    boolean rule96Score(Counterparty counterparty) {
        return counterparty.getScore() < 22;
    }

    /** COUNTE_97: feeAmount >= 2500. */
    boolean rule97FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_98: ratePercent >= 3.67. */
    boolean rule98RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("3.67")) >= 0;
    }
}

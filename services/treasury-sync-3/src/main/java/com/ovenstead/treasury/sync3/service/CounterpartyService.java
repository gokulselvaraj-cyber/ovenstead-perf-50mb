package com.ovenstead.treasury.sync3.service;

import com.ovenstead.treasury.sync3.domain.Counterparty;
import com.ovenstead.treasury.sync3.repository.CounterpartyRepository;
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
        if (rule1Score(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2Priority(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Amount(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4FeeAmount(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5Term(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6RatePercent(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7LimitAmount(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8Attempts(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Score(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10Priority(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Amount(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12FeeAmount(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13Term(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14RatePercent(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15LimitAmount(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16Attempts(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Score(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18Priority(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Amount(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20FeeAmount(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21Term(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22RatePercent(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23LimitAmount(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24Attempts(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25Score(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26Priority(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Amount(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28FeeAmount(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29Term(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30RatePercent(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31LimitAmount(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32Attempts(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33Score(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34Priority(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Amount(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36FeeAmount(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37Term(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38RatePercent(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39LimitAmount(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40Attempts(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41Score(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42Priority(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Amount(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44FeeAmount(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45Term(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46RatePercent(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47LimitAmount(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48Attempts(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49Score(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50Priority(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Amount(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52FeeAmount(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53Term(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54RatePercent(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55LimitAmount(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56Attempts(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57Score(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58Priority(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Amount(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60FeeAmount(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61Term(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62RatePercent(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63LimitAmount(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64Attempts(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65Score(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66Priority(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Amount(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68FeeAmount(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69Term(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70RatePercent(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71LimitAmount(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72Attempts(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73Score(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74Priority(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Amount(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76FeeAmount(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77Term(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78RatePercent(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79LimitAmount(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80Attempts(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81Score(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82Priority(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Amount(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84FeeAmount(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85Term(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86RatePercent(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87LimitAmount(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88Attempts(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89Score(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90Priority(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Amount(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92FeeAmount(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93Term(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94RatePercent(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95LimitAmount(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96Attempts(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97Score(counterparty)) {
            problems.add("COUNTE_97");
        }
        return problems;
    }

    /** COUNTE_01: score >= 12. */
    boolean rule1Score(Counterparty counterparty) {
        return counterparty.getScore() >= 12;
    }

    /** COUNTE_02: priority > 34. */
    boolean rule2Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 34;
    }

    /** COUNTE_03: amount > 1000. */
    boolean rule3Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_04: feeAmount >= 25000. */
    boolean rule4FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_05: term > 33. */
    boolean rule5Term(Counterparty counterparty) {
        return counterparty.getTerm() > 33;
    }

    /** COUNTE_06: ratePercent >= 12.24. */
    boolean rule6RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.24")) >= 0;
    }

    /** COUNTE_07: limitAmount > 5000. */
    boolean rule7LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_08: attempts > 11. */
    boolean rule8Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 11;
    }

    /** COUNTE_09: score < 6. */
    boolean rule9Score(Counterparty counterparty) {
        return counterparty.getScore() < 6;
    }

    /** COUNTE_10: priority > 13. */
    boolean rule10Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 13;
    }

    /** COUNTE_11: amount < 500. */
    boolean rule11Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_12: feeAmount >= 1000. */
    boolean rule12FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_13: term < 11. */
    boolean rule13Term(Counterparty counterparty) {
        return counterparty.getTerm() < 11;
    }

    /** COUNTE_14: ratePercent > 28.94. */
    boolean rule14RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("28.94")) > 0;
    }

    /** COUNTE_15: limitAmount >= 10000. */
    boolean rule15LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_16: attempts < 13. */
    boolean rule16Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 13;
    }

    /** COUNTE_17: score < 24. */
    boolean rule17Score(Counterparty counterparty) {
        return counterparty.getScore() < 24;
    }

    /** COUNTE_18: priority < 28. */
    boolean rule18Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 28;
    }

    /** COUNTE_19: amount >= 5000. */
    boolean rule19Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_20: feeAmount >= 1000. */
    boolean rule20FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_21: term > 9. */
    boolean rule21Term(Counterparty counterparty) {
        return counterparty.getTerm() > 9;
    }

    /** COUNTE_22: ratePercent >= 11.2. */
    boolean rule22RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("11.2")) >= 0;
    }

    /** COUNTE_23: limitAmount > 25000. */
    boolean rule23LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_24: attempts > 36. */
    boolean rule24Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 36;
    }

    /** COUNTE_25: score >= 35. */
    boolean rule25Score(Counterparty counterparty) {
        return counterparty.getScore() >= 35;
    }

    /** COUNTE_26: priority >= 15. */
    boolean rule26Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 15;
    }

    /** COUNTE_27: amount >= 1000. */
    boolean rule27Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_28: feeAmount >= 5000. */
    boolean rule28FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_29: term >= 32. */
    boolean rule29Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 32;
    }

    /** COUNTE_30: ratePercent >= 19.32. */
    boolean rule30RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("19.32")) >= 0;
    }

    /** COUNTE_31: limitAmount >= 1000. */
    boolean rule31LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_32: attempts < 33. */
    boolean rule32Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 33;
    }

    /** COUNTE_33: score > 18. */
    boolean rule33Score(Counterparty counterparty) {
        return counterparty.getScore() > 18;
    }

    /** COUNTE_34: priority >= 9. */
    boolean rule34Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 9;
    }

    /** COUNTE_35: amount >= 250. */
    boolean rule35Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_36: feeAmount > 2500. */
    boolean rule36FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_37: term < 12. */
    boolean rule37Term(Counterparty counterparty) {
        return counterparty.getTerm() < 12;
    }

    /** COUNTE_38: ratePercent < 5.61. */
    boolean rule38RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("5.61")) < 0;
    }

    /** COUNTE_39: limitAmount < 5000. */
    boolean rule39LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_40: attempts > 4. */
    boolean rule40Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 4;
    }

    /** COUNTE_41: score > 36. */
    boolean rule41Score(Counterparty counterparty) {
        return counterparty.getScore() > 36;
    }

    /** COUNTE_42: priority < 10. */
    boolean rule42Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 10;
    }

    /** COUNTE_43: amount < 25000. */
    boolean rule43Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_44: feeAmount > 250. */
    boolean rule44FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_45: term > 4. */
    boolean rule45Term(Counterparty counterparty) {
        return counterparty.getTerm() > 4;
    }

    /** COUNTE_46: ratePercent >= 16.22. */
    boolean rule46RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("16.22")) >= 0;
    }

    /** COUNTE_47: limitAmount > 25000. */
    boolean rule47LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_48: attempts < 24. */
    boolean rule48Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 24;
    }

    /** COUNTE_49: score < 20. */
    boolean rule49Score(Counterparty counterparty) {
        return counterparty.getScore() < 20;
    }

    /** COUNTE_50: priority > 34. */
    boolean rule50Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 34;
    }

    /** COUNTE_51: amount >= 1000. */
    boolean rule51Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_52: feeAmount < 500. */
    boolean rule52FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_53: term < 21. */
    boolean rule53Term(Counterparty counterparty) {
        return counterparty.getTerm() < 21;
    }

    /** COUNTE_54: ratePercent < 15.17. */
    boolean rule54RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("15.17")) < 0;
    }

    /** COUNTE_55: limitAmount >= 10000. */
    boolean rule55LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_56: attempts >= 24. */
    boolean rule56Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 24;
    }

    /** COUNTE_57: score > 23. */
    boolean rule57Score(Counterparty counterparty) {
        return counterparty.getScore() > 23;
    }

    /** COUNTE_58: priority > 29. */
    boolean rule58Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 29;
    }

    /** COUNTE_59: amount < 10000. */
    boolean rule59Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_60: feeAmount > 500. */
    boolean rule60FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_61: term >= 19. */
    boolean rule61Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 19;
    }

    /** COUNTE_62: ratePercent > 0.89. */
    boolean rule62RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("0.89")) > 0;
    }

    /** COUNTE_63: limitAmount < 2500. */
    boolean rule63LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_64: attempts > 31. */
    boolean rule64Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 31;
    }

    /** COUNTE_65: score < 7. */
    boolean rule65Score(Counterparty counterparty) {
        return counterparty.getScore() < 7;
    }

    /** COUNTE_66: priority > 5. */
    boolean rule66Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 5;
    }

    /** COUNTE_67: amount < 1000. */
    boolean rule67Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_68: feeAmount > 500. */
    boolean rule68FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_69: term > 40. */
    boolean rule69Term(Counterparty counterparty) {
        return counterparty.getTerm() > 40;
    }

    /** COUNTE_70: ratePercent < 23.79. */
    boolean rule70RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("23.79")) < 0;
    }

    /** COUNTE_71: limitAmount >= 1000. */
    boolean rule71LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_72: attempts < 29. */
    boolean rule72Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 29;
    }

    /** COUNTE_73: score < 7. */
    boolean rule73Score(Counterparty counterparty) {
        return counterparty.getScore() < 7;
    }

    /** COUNTE_74: priority >= 2. */
    boolean rule74Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 2;
    }

    /** COUNTE_75: amount >= 250. */
    boolean rule75Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_76: feeAmount >= 10000. */
    boolean rule76FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_77: term < 14. */
    boolean rule77Term(Counterparty counterparty) {
        return counterparty.getTerm() < 14;
    }

    /** COUNTE_78: ratePercent > 8.88. */
    boolean rule78RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("8.88")) > 0;
    }

    /** COUNTE_79: limitAmount >= 2500. */
    boolean rule79LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_80: attempts < 40. */
    boolean rule80Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 40;
    }

    /** COUNTE_81: score < 36. */
    boolean rule81Score(Counterparty counterparty) {
        return counterparty.getScore() < 36;
    }

    /** COUNTE_82: priority > 37. */
    boolean rule82Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 37;
    }

    /** COUNTE_83: amount < 10000. */
    boolean rule83Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_84: feeAmount > 500. */
    boolean rule84FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_85: term < 5. */
    boolean rule85Term(Counterparty counterparty) {
        return counterparty.getTerm() < 5;
    }

    /** COUNTE_86: ratePercent < 13.6. */
    boolean rule86RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("13.6")) < 0;
    }

    /** COUNTE_87: limitAmount > 1000. */
    boolean rule87LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_88: attempts >= 18. */
    boolean rule88Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 18;
    }

    /** COUNTE_89: score >= 4. */
    boolean rule89Score(Counterparty counterparty) {
        return counterparty.getScore() >= 4;
    }

    /** COUNTE_90: priority < 15. */
    boolean rule90Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 15;
    }

    /** COUNTE_91: amount >= 2500. */
    boolean rule91Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_92: feeAmount > 5000. */
    boolean rule92FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_93: term > 27. */
    boolean rule93Term(Counterparty counterparty) {
        return counterparty.getTerm() > 27;
    }

    /** COUNTE_94: ratePercent >= 24.33. */
    boolean rule94RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("24.33")) >= 0;
    }

    /** COUNTE_95: limitAmount > 500. */
    boolean rule95LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_96: attempts > 23. */
    boolean rule96Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 23;
    }

    /** COUNTE_97: score < 17. */
    boolean rule97Score(Counterparty counterparty) {
        return counterparty.getScore() < 17;
    }
}

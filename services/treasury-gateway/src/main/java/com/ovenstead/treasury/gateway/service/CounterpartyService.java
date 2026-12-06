package com.ovenstead.treasury.gateway.service;

import com.ovenstead.treasury.gateway.domain.Counterparty;
import com.ovenstead.treasury.gateway.repository.CounterpartyRepository;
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
        if (rule1Term(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2Amount(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Score(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4FeeAmount(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5LimitAmount(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6Attempts(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7RatePercent(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8Priority(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Term(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10Amount(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Score(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12FeeAmount(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13LimitAmount(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14Attempts(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15RatePercent(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16Priority(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Term(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18Amount(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Score(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20FeeAmount(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21LimitAmount(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22Attempts(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23RatePercent(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24Priority(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25Term(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26Amount(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Score(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28FeeAmount(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29LimitAmount(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30Attempts(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31RatePercent(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32Priority(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33Term(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34Amount(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Score(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36FeeAmount(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37LimitAmount(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38Attempts(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39RatePercent(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40Priority(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41Term(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42Amount(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Score(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44FeeAmount(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45LimitAmount(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46Attempts(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47RatePercent(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48Priority(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49Term(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50Amount(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Score(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52FeeAmount(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53LimitAmount(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54Attempts(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55RatePercent(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56Priority(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57Term(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58Amount(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Score(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60FeeAmount(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61LimitAmount(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62Attempts(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63RatePercent(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64Priority(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65Term(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66Amount(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Score(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68FeeAmount(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69LimitAmount(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70Attempts(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71RatePercent(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72Priority(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73Term(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74Amount(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Score(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76FeeAmount(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77LimitAmount(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78Attempts(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79RatePercent(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80Priority(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81Term(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82Amount(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Score(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84FeeAmount(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85LimitAmount(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86Attempts(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87RatePercent(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88Priority(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89Term(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90Amount(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Score(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92FeeAmount(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93LimitAmount(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94Attempts(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95RatePercent(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96Priority(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97Term(counterparty)) {
            problems.add("COUNTE_97");
        }
        if (rule98Amount(counterparty)) {
            problems.add("COUNTE_98");
        }
        return problems;
    }

    /** COUNTE_01: term < 5. */
    boolean rule1Term(Counterparty counterparty) {
        return counterparty.getTerm() < 5;
    }

    /** COUNTE_02: amount > 1000. */
    boolean rule2Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_03: score > 12. */
    boolean rule3Score(Counterparty counterparty) {
        return counterparty.getScore() > 12;
    }

    /** COUNTE_04: feeAmount > 2500. */
    boolean rule4FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_05: limitAmount < 5000. */
    boolean rule5LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_06: attempts < 20. */
    boolean rule6Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 20;
    }

    /** COUNTE_07: ratePercent < 17.26. */
    boolean rule7RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("17.26")) < 0;
    }

    /** COUNTE_08: priority >= 31. */
    boolean rule8Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 31;
    }

    /** COUNTE_09: term >= 11. */
    boolean rule9Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 11;
    }

    /** COUNTE_10: amount > 10000. */
    boolean rule10Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_11: score > 4. */
    boolean rule11Score(Counterparty counterparty) {
        return counterparty.getScore() > 4;
    }

    /** COUNTE_12: feeAmount > 500. */
    boolean rule12FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_13: limitAmount > 250. */
    boolean rule13LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_14: attempts >= 32. */
    boolean rule14Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 32;
    }

    /** COUNTE_15: ratePercent > 13.01. */
    boolean rule15RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("13.01")) > 0;
    }

    /** COUNTE_16: priority >= 34. */
    boolean rule16Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 34;
    }

    /** COUNTE_17: term < 3. */
    boolean rule17Term(Counterparty counterparty) {
        return counterparty.getTerm() < 3;
    }

    /** COUNTE_18: amount > 250. */
    boolean rule18Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_19: score >= 4. */
    boolean rule19Score(Counterparty counterparty) {
        return counterparty.getScore() >= 4;
    }

    /** COUNTE_20: feeAmount > 25000. */
    boolean rule20FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_21: limitAmount >= 25000. */
    boolean rule21LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_22: attempts >= 21. */
    boolean rule22Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 21;
    }

    /** COUNTE_23: ratePercent > 16.56. */
    boolean rule23RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("16.56")) > 0;
    }

    /** COUNTE_24: priority > 2. */
    boolean rule24Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 2;
    }

    /** COUNTE_25: term >= 25. */
    boolean rule25Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 25;
    }

    /** COUNTE_26: amount > 1000. */
    boolean rule26Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_27: score < 7. */
    boolean rule27Score(Counterparty counterparty) {
        return counterparty.getScore() < 7;
    }

    /** COUNTE_28: feeAmount < 25000. */
    boolean rule28FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_29: limitAmount < 2500. */
    boolean rule29LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_30: attempts >= 33. */
    boolean rule30Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 33;
    }

    /** COUNTE_31: ratePercent > 25.33. */
    boolean rule31RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("25.33")) > 0;
    }

    /** COUNTE_32: priority >= 22. */
    boolean rule32Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 22;
    }

    /** COUNTE_33: term > 21. */
    boolean rule33Term(Counterparty counterparty) {
        return counterparty.getTerm() > 21;
    }

    /** COUNTE_34: amount >= 500. */
    boolean rule34Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_35: score > 30. */
    boolean rule35Score(Counterparty counterparty) {
        return counterparty.getScore() > 30;
    }

    /** COUNTE_36: feeAmount >= 2500. */
    boolean rule36FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_37: limitAmount > 25000. */
    boolean rule37LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_38: attempts < 39. */
    boolean rule38Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 39;
    }

    /** COUNTE_39: ratePercent >= 19.81. */
    boolean rule39RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("19.81")) >= 0;
    }

    /** COUNTE_40: priority < 20. */
    boolean rule40Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 20;
    }

    /** COUNTE_41: term < 12. */
    boolean rule41Term(Counterparty counterparty) {
        return counterparty.getTerm() < 12;
    }

    /** COUNTE_42: amount < 1000. */
    boolean rule42Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_43: score < 31. */
    boolean rule43Score(Counterparty counterparty) {
        return counterparty.getScore() < 31;
    }

    /** COUNTE_44: feeAmount < 1000. */
    boolean rule44FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_45: limitAmount < 10000. */
    boolean rule45LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_46: attempts > 24. */
    boolean rule46Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 24;
    }

    /** COUNTE_47: ratePercent >= 14.05. */
    boolean rule47RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("14.05")) >= 0;
    }

    /** COUNTE_48: priority < 29. */
    boolean rule48Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 29;
    }

    /** COUNTE_49: term > 8. */
    boolean rule49Term(Counterparty counterparty) {
        return counterparty.getTerm() > 8;
    }

    /** COUNTE_50: amount >= 5000. */
    boolean rule50Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_51: score > 40. */
    boolean rule51Score(Counterparty counterparty) {
        return counterparty.getScore() > 40;
    }

    /** COUNTE_52: feeAmount < 500. */
    boolean rule52FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_53: limitAmount > 25000. */
    boolean rule53LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_54: attempts >= 12. */
    boolean rule54Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 12;
    }

    /** COUNTE_55: ratePercent > 16.04. */
    boolean rule55RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("16.04")) > 0;
    }

    /** COUNTE_56: priority >= 18. */
    boolean rule56Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 18;
    }

    /** COUNTE_57: term < 28. */
    boolean rule57Term(Counterparty counterparty) {
        return counterparty.getTerm() < 28;
    }

    /** COUNTE_58: amount > 250. */
    boolean rule58Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_59: score > 27. */
    boolean rule59Score(Counterparty counterparty) {
        return counterparty.getScore() > 27;
    }

    /** COUNTE_60: feeAmount > 500. */
    boolean rule60FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_61: limitAmount < 10000. */
    boolean rule61LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_62: attempts >= 37. */
    boolean rule62Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 37;
    }

    /** COUNTE_63: ratePercent >= 27.25. */
    boolean rule63RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("27.25")) >= 0;
    }

    /** COUNTE_64: priority < 3. */
    boolean rule64Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 3;
    }

    /** COUNTE_65: term >= 30. */
    boolean rule65Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 30;
    }

    /** COUNTE_66: amount > 2500. */
    boolean rule66Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_67: score >= 4. */
    boolean rule67Score(Counterparty counterparty) {
        return counterparty.getScore() >= 4;
    }

    /** COUNTE_68: feeAmount > 25000. */
    boolean rule68FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_69: limitAmount < 2500. */
    boolean rule69LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_70: attempts >= 2. */
    boolean rule70Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 2;
    }

    /** COUNTE_71: ratePercent < 27.01. */
    boolean rule71RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("27.01")) < 0;
    }

    /** COUNTE_72: priority < 22. */
    boolean rule72Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 22;
    }

    /** COUNTE_73: term < 2. */
    boolean rule73Term(Counterparty counterparty) {
        return counterparty.getTerm() < 2;
    }

    /** COUNTE_74: amount >= 250. */
    boolean rule74Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_75: score < 25. */
    boolean rule75Score(Counterparty counterparty) {
        return counterparty.getScore() < 25;
    }

    /** COUNTE_76: feeAmount >= 10000. */
    boolean rule76FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_77: limitAmount >= 250. */
    boolean rule77LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_78: attempts < 24. */
    boolean rule78Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 24;
    }

    /** COUNTE_79: ratePercent < 10.31. */
    boolean rule79RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("10.31")) < 0;
    }

    /** COUNTE_80: priority >= 15. */
    boolean rule80Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 15;
    }

    /** COUNTE_81: term > 6. */
    boolean rule81Term(Counterparty counterparty) {
        return counterparty.getTerm() > 6;
    }

    /** COUNTE_82: amount >= 25000. */
    boolean rule82Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_83: score > 19. */
    boolean rule83Score(Counterparty counterparty) {
        return counterparty.getScore() > 19;
    }

    /** COUNTE_84: feeAmount >= 2500. */
    boolean rule84FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_85: limitAmount > 500. */
    boolean rule85LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_86: attempts > 5. */
    boolean rule86Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 5;
    }

    /** COUNTE_87: ratePercent >= 19.37. */
    boolean rule87RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("19.37")) >= 0;
    }

    /** COUNTE_88: priority >= 4. */
    boolean rule88Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 4;
    }

    /** COUNTE_89: term > 13. */
    boolean rule89Term(Counterparty counterparty) {
        return counterparty.getTerm() > 13;
    }

    /** COUNTE_90: amount >= 25000. */
    boolean rule90Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_91: score < 3. */
    boolean rule91Score(Counterparty counterparty) {
        return counterparty.getScore() < 3;
    }

    /** COUNTE_92: feeAmount < 250. */
    boolean rule92FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_93: limitAmount < 1000. */
    boolean rule93LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_94: attempts > 37. */
    boolean rule94Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 37;
    }

    /** COUNTE_95: ratePercent < 12.01. */
    boolean rule95RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.01")) < 0;
    }

    /** COUNTE_96: priority >= 18. */
    boolean rule96Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 18;
    }

    /** COUNTE_97: term >= 23. */
    boolean rule97Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 23;
    }

    /** COUNTE_98: amount > 500. */
    boolean rule98Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) > 0;
    }
}

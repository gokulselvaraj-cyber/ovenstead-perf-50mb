package com.ovenstead.payroll.api3.service;

import com.ovenstead.payroll.api3.domain.PayRun;
import com.ovenstead.payroll.api3.repository.PayRunRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for PayRun. Thresholds agreed with the payroll product owner. */
public class PayRunService {

    private final PayRunRepository repository;

    public PayRunService(PayRunRepository repository) {
        this.repository = repository;
    }

    public PayRun create(PayRun payRun) {
        List<String> problems = validate(payRun);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(payRun);
    }

    public List<String> validate(PayRun payRun) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(payRun)) {
            problems.add("PAY_RU_01");
        }
        if (rule2Score(payRun)) {
            problems.add("PAY_RU_02");
        }
        if (rule3LimitAmount(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4FeeAmount(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5Priority(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6RatePercent(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7Term(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8Attempts(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9Amount(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10Score(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11LimitAmount(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12FeeAmount(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13Priority(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14RatePercent(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15Term(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16Attempts(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17Amount(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18Score(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19LimitAmount(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20FeeAmount(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21Priority(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22RatePercent(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23Term(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24Attempts(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25Amount(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26Score(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27LimitAmount(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28FeeAmount(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29Priority(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30RatePercent(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31Term(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32Attempts(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33Amount(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34Score(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35LimitAmount(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36FeeAmount(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37Priority(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38RatePercent(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39Term(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40Attempts(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41Amount(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42Score(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43LimitAmount(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44FeeAmount(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45Priority(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46RatePercent(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47Term(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48Attempts(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49Amount(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50Score(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51LimitAmount(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52FeeAmount(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53Priority(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54RatePercent(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55Term(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56Attempts(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57Amount(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58Score(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59LimitAmount(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60FeeAmount(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61Priority(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62RatePercent(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63Term(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64Attempts(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65Amount(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66Score(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67LimitAmount(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68FeeAmount(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69Priority(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70RatePercent(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71Term(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72Attempts(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73Amount(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74Score(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75LimitAmount(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76FeeAmount(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77Priority(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78RatePercent(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79Term(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80Attempts(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81Amount(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82Score(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83LimitAmount(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84FeeAmount(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85Priority(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86RatePercent(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87Term(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88Attempts(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89Amount(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90Score(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91LimitAmount(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92FeeAmount(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93Priority(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94RatePercent(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95Term(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96Attempts(payRun)) {
            problems.add("PAY_RU_96");
        }
        if (rule97Amount(payRun)) {
            problems.add("PAY_RU_97");
        }
        if (rule98Score(payRun)) {
            problems.add("PAY_RU_98");
        }
        return problems;
    }

    /** PAY_RU_01: amount > 25000. */
    boolean rule1Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_02: score > 33. */
    boolean rule2Score(PayRun payRun) {
        return payRun.getScore() > 33;
    }

    /** PAY_RU_03: limitAmount >= 1000. */
    boolean rule3LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_04: feeAmount > 2500. */
    boolean rule4FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_05: priority >= 21. */
    boolean rule5Priority(PayRun payRun) {
        return payRun.getPriority() >= 21;
    }

    /** PAY_RU_06: ratePercent > 11.28. */
    boolean rule6RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("11.28")) > 0;
    }

    /** PAY_RU_07: term > 3. */
    boolean rule7Term(PayRun payRun) {
        return payRun.getTerm() > 3;
    }

    /** PAY_RU_08: attempts < 22. */
    boolean rule8Attempts(PayRun payRun) {
        return payRun.getAttempts() < 22;
    }

    /** PAY_RU_09: amount < 1000. */
    boolean rule9Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_10: score < 30. */
    boolean rule10Score(PayRun payRun) {
        return payRun.getScore() < 30;
    }

    /** PAY_RU_11: limitAmount >= 250. */
    boolean rule11LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_12: feeAmount < 25000. */
    boolean rule12FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_13: priority < 4. */
    boolean rule13Priority(PayRun payRun) {
        return payRun.getPriority() < 4;
    }

    /** PAY_RU_14: ratePercent < 8.12. */
    boolean rule14RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("8.12")) < 0;
    }

    /** PAY_RU_15: term > 27. */
    boolean rule15Term(PayRun payRun) {
        return payRun.getTerm() > 27;
    }

    /** PAY_RU_16: attempts < 16. */
    boolean rule16Attempts(PayRun payRun) {
        return payRun.getAttempts() < 16;
    }

    /** PAY_RU_17: amount < 5000. */
    boolean rule17Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_18: score >= 17. */
    boolean rule18Score(PayRun payRun) {
        return payRun.getScore() >= 17;
    }

    /** PAY_RU_19: limitAmount > 5000. */
    boolean rule19LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_20: feeAmount >= 250. */
    boolean rule20FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_21: priority < 38. */
    boolean rule21Priority(PayRun payRun) {
        return payRun.getPriority() < 38;
    }

    /** PAY_RU_22: ratePercent < 22.81. */
    boolean rule22RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("22.81")) < 0;
    }

    /** PAY_RU_23: term >= 29. */
    boolean rule23Term(PayRun payRun) {
        return payRun.getTerm() >= 29;
    }

    /** PAY_RU_24: attempts >= 28. */
    boolean rule24Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 28;
    }

    /** PAY_RU_25: amount >= 500. */
    boolean rule25Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_26: score < 40. */
    boolean rule26Score(PayRun payRun) {
        return payRun.getScore() < 40;
    }

    /** PAY_RU_27: limitAmount > 10000. */
    boolean rule27LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_28: feeAmount >= 25000. */
    boolean rule28FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_29: priority < 7. */
    boolean rule29Priority(PayRun payRun) {
        return payRun.getPriority() < 7;
    }

    /** PAY_RU_30: ratePercent < 11.09. */
    boolean rule30RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("11.09")) < 0;
    }

    /** PAY_RU_31: term < 24. */
    boolean rule31Term(PayRun payRun) {
        return payRun.getTerm() < 24;
    }

    /** PAY_RU_32: attempts < 39. */
    boolean rule32Attempts(PayRun payRun) {
        return payRun.getAttempts() < 39;
    }

    /** PAY_RU_33: amount > 10000. */
    boolean rule33Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_34: score < 14. */
    boolean rule34Score(PayRun payRun) {
        return payRun.getScore() < 14;
    }

    /** PAY_RU_35: limitAmount < 500. */
    boolean rule35LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_36: feeAmount > 1000. */
    boolean rule36FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_37: priority >= 22. */
    boolean rule37Priority(PayRun payRun) {
        return payRun.getPriority() >= 22;
    }

    /** PAY_RU_38: ratePercent < 10.41. */
    boolean rule38RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("10.41")) < 0;
    }

    /** PAY_RU_39: term > 12. */
    boolean rule39Term(PayRun payRun) {
        return payRun.getTerm() > 12;
    }

    /** PAY_RU_40: attempts > 4. */
    boolean rule40Attempts(PayRun payRun) {
        return payRun.getAttempts() > 4;
    }

    /** PAY_RU_41: amount < 1000. */
    boolean rule41Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_42: score >= 39. */
    boolean rule42Score(PayRun payRun) {
        return payRun.getScore() >= 39;
    }

    /** PAY_RU_43: limitAmount >= 5000. */
    boolean rule43LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_44: feeAmount < 500. */
    boolean rule44FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_45: priority < 10. */
    boolean rule45Priority(PayRun payRun) {
        return payRun.getPriority() < 10;
    }

    /** PAY_RU_46: ratePercent > 28.46. */
    boolean rule46RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("28.46")) > 0;
    }

    /** PAY_RU_47: term < 38. */
    boolean rule47Term(PayRun payRun) {
        return payRun.getTerm() < 38;
    }

    /** PAY_RU_48: attempts >= 34. */
    boolean rule48Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 34;
    }

    /** PAY_RU_49: amount > 1000. */
    boolean rule49Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_50: score < 20. */
    boolean rule50Score(PayRun payRun) {
        return payRun.getScore() < 20;
    }

    /** PAY_RU_51: limitAmount < 2500. */
    boolean rule51LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_52: feeAmount < 500. */
    boolean rule52FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_53: priority < 30. */
    boolean rule53Priority(PayRun payRun) {
        return payRun.getPriority() < 30;
    }

    /** PAY_RU_54: ratePercent < 13.39. */
    boolean rule54RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("13.39")) < 0;
    }

    /** PAY_RU_55: term < 10. */
    boolean rule55Term(PayRun payRun) {
        return payRun.getTerm() < 10;
    }

    /** PAY_RU_56: attempts >= 5. */
    boolean rule56Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 5;
    }

    /** PAY_RU_57: amount < 10000. */
    boolean rule57Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_58: score > 27. */
    boolean rule58Score(PayRun payRun) {
        return payRun.getScore() > 27;
    }

    /** PAY_RU_59: limitAmount >= 25000. */
    boolean rule59LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_60: feeAmount >= 10000. */
    boolean rule60FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_61: priority >= 5. */
    boolean rule61Priority(PayRun payRun) {
        return payRun.getPriority() >= 5;
    }

    /** PAY_RU_62: ratePercent > 8.76. */
    boolean rule62RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("8.76")) > 0;
    }

    /** PAY_RU_63: term < 28. */
    boolean rule63Term(PayRun payRun) {
        return payRun.getTerm() < 28;
    }

    /** PAY_RU_64: attempts > 20. */
    boolean rule64Attempts(PayRun payRun) {
        return payRun.getAttempts() > 20;
    }

    /** PAY_RU_65: amount < 250. */
    boolean rule65Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_66: score < 26. */
    boolean rule66Score(PayRun payRun) {
        return payRun.getScore() < 26;
    }

    /** PAY_RU_67: limitAmount > 10000. */
    boolean rule67LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_68: feeAmount >= 5000. */
    boolean rule68FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_69: priority < 39. */
    boolean rule69Priority(PayRun payRun) {
        return payRun.getPriority() < 39;
    }

    /** PAY_RU_70: ratePercent >= 4.0. */
    boolean rule70RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("4.0")) >= 0;
    }

    /** PAY_RU_71: term >= 40. */
    boolean rule71Term(PayRun payRun) {
        return payRun.getTerm() >= 40;
    }

    /** PAY_RU_72: attempts > 35. */
    boolean rule72Attempts(PayRun payRun) {
        return payRun.getAttempts() > 35;
    }

    /** PAY_RU_73: amount >= 5000. */
    boolean rule73Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_74: score < 38. */
    boolean rule74Score(PayRun payRun) {
        return payRun.getScore() < 38;
    }

    /** PAY_RU_75: limitAmount >= 25000. */
    boolean rule75LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_76: feeAmount < 250. */
    boolean rule76FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_77: priority > 34. */
    boolean rule77Priority(PayRun payRun) {
        return payRun.getPriority() > 34;
    }

    /** PAY_RU_78: ratePercent > 12.7. */
    boolean rule78RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("12.7")) > 0;
    }

    /** PAY_RU_79: term > 13. */
    boolean rule79Term(PayRun payRun) {
        return payRun.getTerm() > 13;
    }

    /** PAY_RU_80: attempts >= 5. */
    boolean rule80Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 5;
    }

    /** PAY_RU_81: amount >= 25000. */
    boolean rule81Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_82: score >= 15. */
    boolean rule82Score(PayRun payRun) {
        return payRun.getScore() >= 15;
    }

    /** PAY_RU_83: limitAmount > 1000. */
    boolean rule83LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_84: feeAmount > 500. */
    boolean rule84FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_85: priority < 40. */
    boolean rule85Priority(PayRun payRun) {
        return payRun.getPriority() < 40;
    }

    /** PAY_RU_86: ratePercent > 3.68. */
    boolean rule86RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("3.68")) > 0;
    }

    /** PAY_RU_87: term < 11. */
    boolean rule87Term(PayRun payRun) {
        return payRun.getTerm() < 11;
    }

    /** PAY_RU_88: attempts > 36. */
    boolean rule88Attempts(PayRun payRun) {
        return payRun.getAttempts() > 36;
    }

    /** PAY_RU_89: amount > 2500. */
    boolean rule89Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_90: score < 26. */
    boolean rule90Score(PayRun payRun) {
        return payRun.getScore() < 26;
    }

    /** PAY_RU_91: limitAmount > 10000. */
    boolean rule91LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_92: feeAmount >= 500. */
    boolean rule92FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_93: priority < 2. */
    boolean rule93Priority(PayRun payRun) {
        return payRun.getPriority() < 2;
    }

    /** PAY_RU_94: ratePercent >= 20.72. */
    boolean rule94RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("20.72")) >= 0;
    }

    /** PAY_RU_95: term > 16. */
    boolean rule95Term(PayRun payRun) {
        return payRun.getTerm() > 16;
    }

    /** PAY_RU_96: attempts >= 10. */
    boolean rule96Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 10;
    }

    /** PAY_RU_97: amount >= 2500. */
    boolean rule97Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_98: score > 36. */
    boolean rule98Score(PayRun payRun) {
        return payRun.getScore() > 36;
    }
}

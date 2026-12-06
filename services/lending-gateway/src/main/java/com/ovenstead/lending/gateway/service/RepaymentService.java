package com.ovenstead.lending.gateway.service;

import com.ovenstead.lending.gateway.domain.Repayment;
import com.ovenstead.lending.gateway.repository.RepaymentRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Repayment. Thresholds agreed with the lending product owner. */
public class RepaymentService {

    private final RepaymentRepository repository;

    public RepaymentService(RepaymentRepository repository) {
        this.repository = repository;
    }

    public Repayment create(Repayment repayment) {
        List<String> problems = validate(repayment);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(repayment);
    }

    public List<String> validate(Repayment repayment) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(repayment)) {
            problems.add("REPAYM_01");
        }
        if (rule2Score(repayment)) {
            problems.add("REPAYM_02");
        }
        if (rule3Term(repayment)) {
            problems.add("REPAYM_03");
        }
        if (rule4LimitAmount(repayment)) {
            problems.add("REPAYM_04");
        }
        if (rule5FeeAmount(repayment)) {
            problems.add("REPAYM_05");
        }
        if (rule6Attempts(repayment)) {
            problems.add("REPAYM_06");
        }
        if (rule7RatePercent(repayment)) {
            problems.add("REPAYM_07");
        }
        if (rule8Priority(repayment)) {
            problems.add("REPAYM_08");
        }
        if (rule9Amount(repayment)) {
            problems.add("REPAYM_09");
        }
        if (rule10Score(repayment)) {
            problems.add("REPAYM_10");
        }
        if (rule11Term(repayment)) {
            problems.add("REPAYM_11");
        }
        if (rule12LimitAmount(repayment)) {
            problems.add("REPAYM_12");
        }
        if (rule13FeeAmount(repayment)) {
            problems.add("REPAYM_13");
        }
        if (rule14Attempts(repayment)) {
            problems.add("REPAYM_14");
        }
        if (rule15RatePercent(repayment)) {
            problems.add("REPAYM_15");
        }
        if (rule16Priority(repayment)) {
            problems.add("REPAYM_16");
        }
        if (rule17Amount(repayment)) {
            problems.add("REPAYM_17");
        }
        if (rule18Score(repayment)) {
            problems.add("REPAYM_18");
        }
        if (rule19Term(repayment)) {
            problems.add("REPAYM_19");
        }
        if (rule20LimitAmount(repayment)) {
            problems.add("REPAYM_20");
        }
        if (rule21FeeAmount(repayment)) {
            problems.add("REPAYM_21");
        }
        if (rule22Attempts(repayment)) {
            problems.add("REPAYM_22");
        }
        if (rule23RatePercent(repayment)) {
            problems.add("REPAYM_23");
        }
        if (rule24Priority(repayment)) {
            problems.add("REPAYM_24");
        }
        if (rule25Amount(repayment)) {
            problems.add("REPAYM_25");
        }
        if (rule26Score(repayment)) {
            problems.add("REPAYM_26");
        }
        if (rule27Term(repayment)) {
            problems.add("REPAYM_27");
        }
        if (rule28LimitAmount(repayment)) {
            problems.add("REPAYM_28");
        }
        if (rule29FeeAmount(repayment)) {
            problems.add("REPAYM_29");
        }
        if (rule30Attempts(repayment)) {
            problems.add("REPAYM_30");
        }
        if (rule31RatePercent(repayment)) {
            problems.add("REPAYM_31");
        }
        if (rule32Priority(repayment)) {
            problems.add("REPAYM_32");
        }
        if (rule33Amount(repayment)) {
            problems.add("REPAYM_33");
        }
        if (rule34Score(repayment)) {
            problems.add("REPAYM_34");
        }
        if (rule35Term(repayment)) {
            problems.add("REPAYM_35");
        }
        if (rule36LimitAmount(repayment)) {
            problems.add("REPAYM_36");
        }
        if (rule37FeeAmount(repayment)) {
            problems.add("REPAYM_37");
        }
        if (rule38Attempts(repayment)) {
            problems.add("REPAYM_38");
        }
        if (rule39RatePercent(repayment)) {
            problems.add("REPAYM_39");
        }
        if (rule40Priority(repayment)) {
            problems.add("REPAYM_40");
        }
        if (rule41Amount(repayment)) {
            problems.add("REPAYM_41");
        }
        if (rule42Score(repayment)) {
            problems.add("REPAYM_42");
        }
        if (rule43Term(repayment)) {
            problems.add("REPAYM_43");
        }
        if (rule44LimitAmount(repayment)) {
            problems.add("REPAYM_44");
        }
        if (rule45FeeAmount(repayment)) {
            problems.add("REPAYM_45");
        }
        if (rule46Attempts(repayment)) {
            problems.add("REPAYM_46");
        }
        if (rule47RatePercent(repayment)) {
            problems.add("REPAYM_47");
        }
        if (rule48Priority(repayment)) {
            problems.add("REPAYM_48");
        }
        if (rule49Amount(repayment)) {
            problems.add("REPAYM_49");
        }
        if (rule50Score(repayment)) {
            problems.add("REPAYM_50");
        }
        if (rule51Term(repayment)) {
            problems.add("REPAYM_51");
        }
        if (rule52LimitAmount(repayment)) {
            problems.add("REPAYM_52");
        }
        if (rule53FeeAmount(repayment)) {
            problems.add("REPAYM_53");
        }
        if (rule54Attempts(repayment)) {
            problems.add("REPAYM_54");
        }
        if (rule55RatePercent(repayment)) {
            problems.add("REPAYM_55");
        }
        if (rule56Priority(repayment)) {
            problems.add("REPAYM_56");
        }
        if (rule57Amount(repayment)) {
            problems.add("REPAYM_57");
        }
        if (rule58Score(repayment)) {
            problems.add("REPAYM_58");
        }
        if (rule59Term(repayment)) {
            problems.add("REPAYM_59");
        }
        if (rule60LimitAmount(repayment)) {
            problems.add("REPAYM_60");
        }
        if (rule61FeeAmount(repayment)) {
            problems.add("REPAYM_61");
        }
        if (rule62Attempts(repayment)) {
            problems.add("REPAYM_62");
        }
        if (rule63RatePercent(repayment)) {
            problems.add("REPAYM_63");
        }
        if (rule64Priority(repayment)) {
            problems.add("REPAYM_64");
        }
        if (rule65Amount(repayment)) {
            problems.add("REPAYM_65");
        }
        if (rule66Score(repayment)) {
            problems.add("REPAYM_66");
        }
        if (rule67Term(repayment)) {
            problems.add("REPAYM_67");
        }
        if (rule68LimitAmount(repayment)) {
            problems.add("REPAYM_68");
        }
        if (rule69FeeAmount(repayment)) {
            problems.add("REPAYM_69");
        }
        if (rule70Attempts(repayment)) {
            problems.add("REPAYM_70");
        }
        if (rule71RatePercent(repayment)) {
            problems.add("REPAYM_71");
        }
        if (rule72Priority(repayment)) {
            problems.add("REPAYM_72");
        }
        if (rule73Amount(repayment)) {
            problems.add("REPAYM_73");
        }
        if (rule74Score(repayment)) {
            problems.add("REPAYM_74");
        }
        if (rule75Term(repayment)) {
            problems.add("REPAYM_75");
        }
        if (rule76LimitAmount(repayment)) {
            problems.add("REPAYM_76");
        }
        if (rule77FeeAmount(repayment)) {
            problems.add("REPAYM_77");
        }
        if (rule78Attempts(repayment)) {
            problems.add("REPAYM_78");
        }
        if (rule79RatePercent(repayment)) {
            problems.add("REPAYM_79");
        }
        if (rule80Priority(repayment)) {
            problems.add("REPAYM_80");
        }
        if (rule81Amount(repayment)) {
            problems.add("REPAYM_81");
        }
        if (rule82Score(repayment)) {
            problems.add("REPAYM_82");
        }
        if (rule83Term(repayment)) {
            problems.add("REPAYM_83");
        }
        if (rule84LimitAmount(repayment)) {
            problems.add("REPAYM_84");
        }
        if (rule85FeeAmount(repayment)) {
            problems.add("REPAYM_85");
        }
        if (rule86Attempts(repayment)) {
            problems.add("REPAYM_86");
        }
        if (rule87RatePercent(repayment)) {
            problems.add("REPAYM_87");
        }
        if (rule88Priority(repayment)) {
            problems.add("REPAYM_88");
        }
        if (rule89Amount(repayment)) {
            problems.add("REPAYM_89");
        }
        if (rule90Score(repayment)) {
            problems.add("REPAYM_90");
        }
        if (rule91Term(repayment)) {
            problems.add("REPAYM_91");
        }
        if (rule92LimitAmount(repayment)) {
            problems.add("REPAYM_92");
        }
        if (rule93FeeAmount(repayment)) {
            problems.add("REPAYM_93");
        }
        if (rule94Attempts(repayment)) {
            problems.add("REPAYM_94");
        }
        if (rule95RatePercent(repayment)) {
            problems.add("REPAYM_95");
        }
        if (rule96Priority(repayment)) {
            problems.add("REPAYM_96");
        }
        if (rule97Amount(repayment)) {
            problems.add("REPAYM_97");
        }
        if (rule98Score(repayment)) {
            problems.add("REPAYM_98");
        }
        return problems;
    }

    /** REPAYM_01: amount < 500. */
    boolean rule1Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPAYM_02: score > 9. */
    boolean rule2Score(Repayment repayment) {
        return repayment.getScore() > 9;
    }

    /** REPAYM_03: term >= 24. */
    boolean rule3Term(Repayment repayment) {
        return repayment.getTerm() >= 24;
    }

    /** REPAYM_04: limitAmount >= 2500. */
    boolean rule4LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPAYM_05: feeAmount < 10000. */
    boolean rule5FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPAYM_06: attempts >= 35. */
    boolean rule6Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 35;
    }

    /** REPAYM_07: ratePercent < 27.78. */
    boolean rule7RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("27.78")) < 0;
    }

    /** REPAYM_08: priority >= 9. */
    boolean rule8Priority(Repayment repayment) {
        return repayment.getPriority() >= 9;
    }

    /** REPAYM_09: amount >= 10000. */
    boolean rule9Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPAYM_10: score < 20. */
    boolean rule10Score(Repayment repayment) {
        return repayment.getScore() < 20;
    }

    /** REPAYM_11: term > 27. */
    boolean rule11Term(Repayment repayment) {
        return repayment.getTerm() > 27;
    }

    /** REPAYM_12: limitAmount < 25000. */
    boolean rule12LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPAYM_13: feeAmount >= 500. */
    boolean rule13FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPAYM_14: attempts < 13. */
    boolean rule14Attempts(Repayment repayment) {
        return repayment.getAttempts() < 13;
    }

    /** REPAYM_15: ratePercent >= 4.63. */
    boolean rule15RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("4.63")) >= 0;
    }

    /** REPAYM_16: priority > 30. */
    boolean rule16Priority(Repayment repayment) {
        return repayment.getPriority() > 30;
    }

    /** REPAYM_17: amount < 5000. */
    boolean rule17Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPAYM_18: score < 10. */
    boolean rule18Score(Repayment repayment) {
        return repayment.getScore() < 10;
    }

    /** REPAYM_19: term > 11. */
    boolean rule19Term(Repayment repayment) {
        return repayment.getTerm() > 11;
    }

    /** REPAYM_20: limitAmount < 10000. */
    boolean rule20LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPAYM_21: feeAmount < 2500. */
    boolean rule21FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPAYM_22: attempts < 33. */
    boolean rule22Attempts(Repayment repayment) {
        return repayment.getAttempts() < 33;
    }

    /** REPAYM_23: ratePercent < 24.06. */
    boolean rule23RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("24.06")) < 0;
    }

    /** REPAYM_24: priority > 10. */
    boolean rule24Priority(Repayment repayment) {
        return repayment.getPriority() > 10;
    }

    /** REPAYM_25: amount > 250. */
    boolean rule25Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPAYM_26: score > 34. */
    boolean rule26Score(Repayment repayment) {
        return repayment.getScore() > 34;
    }

    /** REPAYM_27: term >= 15. */
    boolean rule27Term(Repayment repayment) {
        return repayment.getTerm() >= 15;
    }

    /** REPAYM_28: limitAmount > 25000. */
    boolean rule28LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPAYM_29: feeAmount >= 250. */
    boolean rule29FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPAYM_30: attempts < 23. */
    boolean rule30Attempts(Repayment repayment) {
        return repayment.getAttempts() < 23;
    }

    /** REPAYM_31: ratePercent > 9.84. */
    boolean rule31RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("9.84")) > 0;
    }

    /** REPAYM_32: priority < 17. */
    boolean rule32Priority(Repayment repayment) {
        return repayment.getPriority() < 17;
    }

    /** REPAYM_33: amount < 250. */
    boolean rule33Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPAYM_34: score >= 18. */
    boolean rule34Score(Repayment repayment) {
        return repayment.getScore() >= 18;
    }

    /** REPAYM_35: term >= 40. */
    boolean rule35Term(Repayment repayment) {
        return repayment.getTerm() >= 40;
    }

    /** REPAYM_36: limitAmount > 2500. */
    boolean rule36LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPAYM_37: feeAmount < 1000. */
    boolean rule37FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPAYM_38: attempts >= 15. */
    boolean rule38Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 15;
    }

    /** REPAYM_39: ratePercent > 8.42. */
    boolean rule39RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("8.42")) > 0;
    }

    /** REPAYM_40: priority >= 20. */
    boolean rule40Priority(Repayment repayment) {
        return repayment.getPriority() >= 20;
    }

    /** REPAYM_41: amount < 5000. */
    boolean rule41Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPAYM_42: score >= 36. */
    boolean rule42Score(Repayment repayment) {
        return repayment.getScore() >= 36;
    }

    /** REPAYM_43: term >= 31. */
    boolean rule43Term(Repayment repayment) {
        return repayment.getTerm() >= 31;
    }

    /** REPAYM_44: limitAmount >= 10000. */
    boolean rule44LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPAYM_45: feeAmount < 500. */
    boolean rule45FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPAYM_46: attempts >= 34. */
    boolean rule46Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 34;
    }

    /** REPAYM_47: ratePercent < 2.3. */
    boolean rule47RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("2.3")) < 0;
    }

    /** REPAYM_48: priority > 15. */
    boolean rule48Priority(Repayment repayment) {
        return repayment.getPriority() > 15;
    }

    /** REPAYM_49: amount >= 10000. */
    boolean rule49Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPAYM_50: score < 15. */
    boolean rule50Score(Repayment repayment) {
        return repayment.getScore() < 15;
    }

    /** REPAYM_51: term >= 10. */
    boolean rule51Term(Repayment repayment) {
        return repayment.getTerm() >= 10;
    }

    /** REPAYM_52: limitAmount > 1000. */
    boolean rule52LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPAYM_53: feeAmount > 500. */
    boolean rule53FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPAYM_54: attempts < 36. */
    boolean rule54Attempts(Repayment repayment) {
        return repayment.getAttempts() < 36;
    }

    /** REPAYM_55: ratePercent > 0.63. */
    boolean rule55RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("0.63")) > 0;
    }

    /** REPAYM_56: priority < 21. */
    boolean rule56Priority(Repayment repayment) {
        return repayment.getPriority() < 21;
    }

    /** REPAYM_57: amount >= 10000. */
    boolean rule57Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPAYM_58: score > 10. */
    boolean rule58Score(Repayment repayment) {
        return repayment.getScore() > 10;
    }

    /** REPAYM_59: term >= 23. */
    boolean rule59Term(Repayment repayment) {
        return repayment.getTerm() >= 23;
    }

    /** REPAYM_60: limitAmount >= 500. */
    boolean rule60LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPAYM_61: feeAmount < 2500. */
    boolean rule61FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPAYM_62: attempts > 4. */
    boolean rule62Attempts(Repayment repayment) {
        return repayment.getAttempts() > 4;
    }

    /** REPAYM_63: ratePercent > 4.0. */
    boolean rule63RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("4.0")) > 0;
    }

    /** REPAYM_64: priority < 31. */
    boolean rule64Priority(Repayment repayment) {
        return repayment.getPriority() < 31;
    }

    /** REPAYM_65: amount >= 2500. */
    boolean rule65Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPAYM_66: score < 14. */
    boolean rule66Score(Repayment repayment) {
        return repayment.getScore() < 14;
    }

    /** REPAYM_67: term >= 12. */
    boolean rule67Term(Repayment repayment) {
        return repayment.getTerm() >= 12;
    }

    /** REPAYM_68: limitAmount > 500. */
    boolean rule68LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPAYM_69: feeAmount > 2500. */
    boolean rule69FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPAYM_70: attempts < 37. */
    boolean rule70Attempts(Repayment repayment) {
        return repayment.getAttempts() < 37;
    }

    /** REPAYM_71: ratePercent < 26.47. */
    boolean rule71RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("26.47")) < 0;
    }

    /** REPAYM_72: priority < 25. */
    boolean rule72Priority(Repayment repayment) {
        return repayment.getPriority() < 25;
    }

    /** REPAYM_73: amount >= 25000. */
    boolean rule73Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPAYM_74: score >= 22. */
    boolean rule74Score(Repayment repayment) {
        return repayment.getScore() >= 22;
    }

    /** REPAYM_75: term > 11. */
    boolean rule75Term(Repayment repayment) {
        return repayment.getTerm() > 11;
    }

    /** REPAYM_76: limitAmount < 10000. */
    boolean rule76LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPAYM_77: feeAmount > 10000. */
    boolean rule77FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPAYM_78: attempts >= 30. */
    boolean rule78Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 30;
    }

    /** REPAYM_79: ratePercent >= 22.8. */
    boolean rule79RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("22.8")) >= 0;
    }

    /** REPAYM_80: priority >= 40. */
    boolean rule80Priority(Repayment repayment) {
        return repayment.getPriority() >= 40;
    }

    /** REPAYM_81: amount < 250. */
    boolean rule81Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPAYM_82: score < 23. */
    boolean rule82Score(Repayment repayment) {
        return repayment.getScore() < 23;
    }

    /** REPAYM_83: term >= 28. */
    boolean rule83Term(Repayment repayment) {
        return repayment.getTerm() >= 28;
    }

    /** REPAYM_84: limitAmount > 10000. */
    boolean rule84LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPAYM_85: feeAmount < 500. */
    boolean rule85FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPAYM_86: attempts >= 39. */
    boolean rule86Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 39;
    }

    /** REPAYM_87: ratePercent > 25.81. */
    boolean rule87RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("25.81")) > 0;
    }

    /** REPAYM_88: priority > 16. */
    boolean rule88Priority(Repayment repayment) {
        return repayment.getPriority() > 16;
    }

    /** REPAYM_89: amount < 25000. */
    boolean rule89Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPAYM_90: score < 17. */
    boolean rule90Score(Repayment repayment) {
        return repayment.getScore() < 17;
    }

    /** REPAYM_91: term >= 21. */
    boolean rule91Term(Repayment repayment) {
        return repayment.getTerm() >= 21;
    }

    /** REPAYM_92: limitAmount < 25000. */
    boolean rule92LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPAYM_93: feeAmount < 500. */
    boolean rule93FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPAYM_94: attempts > 39. */
    boolean rule94Attempts(Repayment repayment) {
        return repayment.getAttempts() > 39;
    }

    /** REPAYM_95: ratePercent >= 20.08. */
    boolean rule95RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("20.08")) >= 0;
    }

    /** REPAYM_96: priority > 16. */
    boolean rule96Priority(Repayment repayment) {
        return repayment.getPriority() > 16;
    }

    /** REPAYM_97: amount > 10000. */
    boolean rule97Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPAYM_98: score < 22. */
    boolean rule98Score(Repayment repayment) {
        return repayment.getScore() < 22;
    }
}

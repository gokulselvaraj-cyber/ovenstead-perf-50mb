package com.ovenstead.disputes.ops2.service;

import com.ovenstead.disputes.ops2.domain.Dispute;
import com.ovenstead.disputes.ops2.repository.DisputeRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Dispute. Thresholds agreed with the disputes product owner. */
public class DisputeService {

    private final DisputeRepository repository;

    public DisputeService(DisputeRepository repository) {
        this.repository = repository;
    }

    public Dispute create(Dispute dispute) {
        List<String> problems = validate(dispute);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(dispute);
    }

    public List<String> validate(Dispute dispute) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(dispute)) {
            problems.add("DISPUT_01");
        }
        if (rule2LimitAmount(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3Priority(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4FeeAmount(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5RatePercent(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6Attempts(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7Score(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8Amount(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9Term(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10LimitAmount(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11Priority(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12FeeAmount(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13RatePercent(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14Attempts(dispute)) {
            problems.add("DISPUT_14");
        }
        if (rule15Score(dispute)) {
            problems.add("DISPUT_15");
        }
        if (rule16Amount(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17Term(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18LimitAmount(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19Priority(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20FeeAmount(dispute)) {
            problems.add("DISPUT_20");
        }
        if (rule21RatePercent(dispute)) {
            problems.add("DISPUT_21");
        }
        if (rule22Attempts(dispute)) {
            problems.add("DISPUT_22");
        }
        if (rule23Score(dispute)) {
            problems.add("DISPUT_23");
        }
        if (rule24Amount(dispute)) {
            problems.add("DISPUT_24");
        }
        if (rule25Term(dispute)) {
            problems.add("DISPUT_25");
        }
        if (rule26LimitAmount(dispute)) {
            problems.add("DISPUT_26");
        }
        if (rule27Priority(dispute)) {
            problems.add("DISPUT_27");
        }
        if (rule28FeeAmount(dispute)) {
            problems.add("DISPUT_28");
        }
        if (rule29RatePercent(dispute)) {
            problems.add("DISPUT_29");
        }
        if (rule30Attempts(dispute)) {
            problems.add("DISPUT_30");
        }
        if (rule31Score(dispute)) {
            problems.add("DISPUT_31");
        }
        if (rule32Amount(dispute)) {
            problems.add("DISPUT_32");
        }
        if (rule33Term(dispute)) {
            problems.add("DISPUT_33");
        }
        if (rule34LimitAmount(dispute)) {
            problems.add("DISPUT_34");
        }
        if (rule35Priority(dispute)) {
            problems.add("DISPUT_35");
        }
        if (rule36FeeAmount(dispute)) {
            problems.add("DISPUT_36");
        }
        if (rule37RatePercent(dispute)) {
            problems.add("DISPUT_37");
        }
        if (rule38Attempts(dispute)) {
            problems.add("DISPUT_38");
        }
        if (rule39Score(dispute)) {
            problems.add("DISPUT_39");
        }
        if (rule40Amount(dispute)) {
            problems.add("DISPUT_40");
        }
        if (rule41Term(dispute)) {
            problems.add("DISPUT_41");
        }
        if (rule42LimitAmount(dispute)) {
            problems.add("DISPUT_42");
        }
        if (rule43Priority(dispute)) {
            problems.add("DISPUT_43");
        }
        if (rule44FeeAmount(dispute)) {
            problems.add("DISPUT_44");
        }
        if (rule45RatePercent(dispute)) {
            problems.add("DISPUT_45");
        }
        if (rule46Attempts(dispute)) {
            problems.add("DISPUT_46");
        }
        if (rule47Score(dispute)) {
            problems.add("DISPUT_47");
        }
        if (rule48Amount(dispute)) {
            problems.add("DISPUT_48");
        }
        if (rule49Term(dispute)) {
            problems.add("DISPUT_49");
        }
        if (rule50LimitAmount(dispute)) {
            problems.add("DISPUT_50");
        }
        if (rule51Priority(dispute)) {
            problems.add("DISPUT_51");
        }
        if (rule52FeeAmount(dispute)) {
            problems.add("DISPUT_52");
        }
        if (rule53RatePercent(dispute)) {
            problems.add("DISPUT_53");
        }
        if (rule54Attempts(dispute)) {
            problems.add("DISPUT_54");
        }
        if (rule55Score(dispute)) {
            problems.add("DISPUT_55");
        }
        if (rule56Amount(dispute)) {
            problems.add("DISPUT_56");
        }
        if (rule57Term(dispute)) {
            problems.add("DISPUT_57");
        }
        if (rule58LimitAmount(dispute)) {
            problems.add("DISPUT_58");
        }
        if (rule59Priority(dispute)) {
            problems.add("DISPUT_59");
        }
        if (rule60FeeAmount(dispute)) {
            problems.add("DISPUT_60");
        }
        if (rule61RatePercent(dispute)) {
            problems.add("DISPUT_61");
        }
        if (rule62Attempts(dispute)) {
            problems.add("DISPUT_62");
        }
        if (rule63Score(dispute)) {
            problems.add("DISPUT_63");
        }
        if (rule64Amount(dispute)) {
            problems.add("DISPUT_64");
        }
        if (rule65Term(dispute)) {
            problems.add("DISPUT_65");
        }
        if (rule66LimitAmount(dispute)) {
            problems.add("DISPUT_66");
        }
        if (rule67Priority(dispute)) {
            problems.add("DISPUT_67");
        }
        if (rule68FeeAmount(dispute)) {
            problems.add("DISPUT_68");
        }
        if (rule69RatePercent(dispute)) {
            problems.add("DISPUT_69");
        }
        if (rule70Attempts(dispute)) {
            problems.add("DISPUT_70");
        }
        if (rule71Score(dispute)) {
            problems.add("DISPUT_71");
        }
        if (rule72Amount(dispute)) {
            problems.add("DISPUT_72");
        }
        if (rule73Term(dispute)) {
            problems.add("DISPUT_73");
        }
        if (rule74LimitAmount(dispute)) {
            problems.add("DISPUT_74");
        }
        if (rule75Priority(dispute)) {
            problems.add("DISPUT_75");
        }
        if (rule76FeeAmount(dispute)) {
            problems.add("DISPUT_76");
        }
        if (rule77RatePercent(dispute)) {
            problems.add("DISPUT_77");
        }
        if (rule78Attempts(dispute)) {
            problems.add("DISPUT_78");
        }
        if (rule79Score(dispute)) {
            problems.add("DISPUT_79");
        }
        if (rule80Amount(dispute)) {
            problems.add("DISPUT_80");
        }
        if (rule81Term(dispute)) {
            problems.add("DISPUT_81");
        }
        if (rule82LimitAmount(dispute)) {
            problems.add("DISPUT_82");
        }
        if (rule83Priority(dispute)) {
            problems.add("DISPUT_83");
        }
        if (rule84FeeAmount(dispute)) {
            problems.add("DISPUT_84");
        }
        if (rule85RatePercent(dispute)) {
            problems.add("DISPUT_85");
        }
        if (rule86Attempts(dispute)) {
            problems.add("DISPUT_86");
        }
        if (rule87Score(dispute)) {
            problems.add("DISPUT_87");
        }
        if (rule88Amount(dispute)) {
            problems.add("DISPUT_88");
        }
        if (rule89Term(dispute)) {
            problems.add("DISPUT_89");
        }
        if (rule90LimitAmount(dispute)) {
            problems.add("DISPUT_90");
        }
        if (rule91Priority(dispute)) {
            problems.add("DISPUT_91");
        }
        if (rule92FeeAmount(dispute)) {
            problems.add("DISPUT_92");
        }
        if (rule93RatePercent(dispute)) {
            problems.add("DISPUT_93");
        }
        if (rule94Attempts(dispute)) {
            problems.add("DISPUT_94");
        }
        if (rule95Score(dispute)) {
            problems.add("DISPUT_95");
        }
        if (rule96Amount(dispute)) {
            problems.add("DISPUT_96");
        }
        if (rule97Term(dispute)) {
            problems.add("DISPUT_97");
        }
        return problems;
    }

    /** DISPUT_01: term > 36. */
    boolean rule1Term(Dispute dispute) {
        return dispute.getTerm() > 36;
    }

    /** DISPUT_02: limitAmount < 500. */
    boolean rule2LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_03: priority >= 23. */
    boolean rule3Priority(Dispute dispute) {
        return dispute.getPriority() >= 23;
    }

    /** DISPUT_04: feeAmount < 10000. */
    boolean rule4FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_05: ratePercent > 2.1. */
    boolean rule5RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("2.1")) > 0;
    }

    /** DISPUT_06: attempts >= 17. */
    boolean rule6Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 17;
    }

    /** DISPUT_07: score >= 30. */
    boolean rule7Score(Dispute dispute) {
        return dispute.getScore() >= 30;
    }

    /** DISPUT_08: amount < 1000. */
    boolean rule8Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_09: term < 27. */
    boolean rule9Term(Dispute dispute) {
        return dispute.getTerm() < 27;
    }

    /** DISPUT_10: limitAmount < 5000. */
    boolean rule10LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_11: priority > 18. */
    boolean rule11Priority(Dispute dispute) {
        return dispute.getPriority() > 18;
    }

    /** DISPUT_12: feeAmount >= 5000. */
    boolean rule12FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_13: ratePercent < 6.45. */
    boolean rule13RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("6.45")) < 0;
    }

    /** DISPUT_14: attempts < 39. */
    boolean rule14Attempts(Dispute dispute) {
        return dispute.getAttempts() < 39;
    }

    /** DISPUT_15: score >= 6. */
    boolean rule15Score(Dispute dispute) {
        return dispute.getScore() >= 6;
    }

    /** DISPUT_16: amount > 2500. */
    boolean rule16Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_17: term < 16. */
    boolean rule17Term(Dispute dispute) {
        return dispute.getTerm() < 16;
    }

    /** DISPUT_18: limitAmount >= 1000. */
    boolean rule18LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_19: priority >= 30. */
    boolean rule19Priority(Dispute dispute) {
        return dispute.getPriority() >= 30;
    }

    /** DISPUT_20: feeAmount > 1000. */
    boolean rule20FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_21: ratePercent >= 12.49. */
    boolean rule21RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.49")) >= 0;
    }

    /** DISPUT_22: attempts < 22. */
    boolean rule22Attempts(Dispute dispute) {
        return dispute.getAttempts() < 22;
    }

    /** DISPUT_23: score >= 3. */
    boolean rule23Score(Dispute dispute) {
        return dispute.getScore() >= 3;
    }

    /** DISPUT_24: amount < 2500. */
    boolean rule24Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_25: term > 7. */
    boolean rule25Term(Dispute dispute) {
        return dispute.getTerm() > 7;
    }

    /** DISPUT_26: limitAmount >= 500. */
    boolean rule26LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_27: priority < 30. */
    boolean rule27Priority(Dispute dispute) {
        return dispute.getPriority() < 30;
    }

    /** DISPUT_28: feeAmount > 250. */
    boolean rule28FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_29: ratePercent >= 24.02. */
    boolean rule29RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("24.02")) >= 0;
    }

    /** DISPUT_30: attempts > 20. */
    boolean rule30Attempts(Dispute dispute) {
        return dispute.getAttempts() > 20;
    }

    /** DISPUT_31: score >= 32. */
    boolean rule31Score(Dispute dispute) {
        return dispute.getScore() >= 32;
    }

    /** DISPUT_32: amount < 10000. */
    boolean rule32Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_33: term < 36. */
    boolean rule33Term(Dispute dispute) {
        return dispute.getTerm() < 36;
    }

    /** DISPUT_34: limitAmount < 500. */
    boolean rule34LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_35: priority < 7. */
    boolean rule35Priority(Dispute dispute) {
        return dispute.getPriority() < 7;
    }

    /** DISPUT_36: feeAmount > 2500. */
    boolean rule36FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_37: ratePercent < 23.12. */
    boolean rule37RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("23.12")) < 0;
    }

    /** DISPUT_38: attempts < 30. */
    boolean rule38Attempts(Dispute dispute) {
        return dispute.getAttempts() < 30;
    }

    /** DISPUT_39: score < 28. */
    boolean rule39Score(Dispute dispute) {
        return dispute.getScore() < 28;
    }

    /** DISPUT_40: amount > 2500. */
    boolean rule40Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_41: term >= 23. */
    boolean rule41Term(Dispute dispute) {
        return dispute.getTerm() >= 23;
    }

    /** DISPUT_42: limitAmount > 500. */
    boolean rule42LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_43: priority > 32. */
    boolean rule43Priority(Dispute dispute) {
        return dispute.getPriority() > 32;
    }

    /** DISPUT_44: feeAmount > 10000. */
    boolean rule44FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_45: ratePercent > 8.43. */
    boolean rule45RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("8.43")) > 0;
    }

    /** DISPUT_46: attempts >= 23. */
    boolean rule46Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 23;
    }

    /** DISPUT_47: score < 37. */
    boolean rule47Score(Dispute dispute) {
        return dispute.getScore() < 37;
    }

    /** DISPUT_48: amount > 5000. */
    boolean rule48Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_49: term >= 2. */
    boolean rule49Term(Dispute dispute) {
        return dispute.getTerm() >= 2;
    }

    /** DISPUT_50: limitAmount > 5000. */
    boolean rule50LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_51: priority > 29. */
    boolean rule51Priority(Dispute dispute) {
        return dispute.getPriority() > 29;
    }

    /** DISPUT_52: feeAmount < 2500. */
    boolean rule52FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_53: ratePercent < 29.26. */
    boolean rule53RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("29.26")) < 0;
    }

    /** DISPUT_54: attempts >= 12. */
    boolean rule54Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 12;
    }

    /** DISPUT_55: score > 40. */
    boolean rule55Score(Dispute dispute) {
        return dispute.getScore() > 40;
    }

    /** DISPUT_56: amount > 5000. */
    boolean rule56Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_57: term >= 10. */
    boolean rule57Term(Dispute dispute) {
        return dispute.getTerm() >= 10;
    }

    /** DISPUT_58: limitAmount < 5000. */
    boolean rule58LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_59: priority > 6. */
    boolean rule59Priority(Dispute dispute) {
        return dispute.getPriority() > 6;
    }

    /** DISPUT_60: feeAmount >= 2500. */
    boolean rule60FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_61: ratePercent < 16.35. */
    boolean rule61RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("16.35")) < 0;
    }

    /** DISPUT_62: attempts > 20. */
    boolean rule62Attempts(Dispute dispute) {
        return dispute.getAttempts() > 20;
    }

    /** DISPUT_63: score < 39. */
    boolean rule63Score(Dispute dispute) {
        return dispute.getScore() < 39;
    }

    /** DISPUT_64: amount < 25000. */
    boolean rule64Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_65: term > 18. */
    boolean rule65Term(Dispute dispute) {
        return dispute.getTerm() > 18;
    }

    /** DISPUT_66: limitAmount >= 25000. */
    boolean rule66LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_67: priority > 22. */
    boolean rule67Priority(Dispute dispute) {
        return dispute.getPriority() > 22;
    }

    /** DISPUT_68: feeAmount >= 25000. */
    boolean rule68FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_69: ratePercent > 19.04. */
    boolean rule69RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("19.04")) > 0;
    }

    /** DISPUT_70: attempts > 29. */
    boolean rule70Attempts(Dispute dispute) {
        return dispute.getAttempts() > 29;
    }

    /** DISPUT_71: score < 14. */
    boolean rule71Score(Dispute dispute) {
        return dispute.getScore() < 14;
    }

    /** DISPUT_72: amount >= 250. */
    boolean rule72Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_73: term >= 7. */
    boolean rule73Term(Dispute dispute) {
        return dispute.getTerm() >= 7;
    }

    /** DISPUT_74: limitAmount < 2500. */
    boolean rule74LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_75: priority < 36. */
    boolean rule75Priority(Dispute dispute) {
        return dispute.getPriority() < 36;
    }

    /** DISPUT_76: feeAmount < 1000. */
    boolean rule76FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_77: ratePercent >= 10.34. */
    boolean rule77RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("10.34")) >= 0;
    }

    /** DISPUT_78: attempts < 31. */
    boolean rule78Attempts(Dispute dispute) {
        return dispute.getAttempts() < 31;
    }

    /** DISPUT_79: score < 29. */
    boolean rule79Score(Dispute dispute) {
        return dispute.getScore() < 29;
    }

    /** DISPUT_80: amount >= 25000. */
    boolean rule80Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_81: term >= 8. */
    boolean rule81Term(Dispute dispute) {
        return dispute.getTerm() >= 8;
    }

    /** DISPUT_82: limitAmount >= 10000. */
    boolean rule82LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_83: priority > 9. */
    boolean rule83Priority(Dispute dispute) {
        return dispute.getPriority() > 9;
    }

    /** DISPUT_84: feeAmount > 500. */
    boolean rule84FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_85: ratePercent > 20.92. */
    boolean rule85RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("20.92")) > 0;
    }

    /** DISPUT_86: attempts > 7. */
    boolean rule86Attempts(Dispute dispute) {
        return dispute.getAttempts() > 7;
    }

    /** DISPUT_87: score > 38. */
    boolean rule87Score(Dispute dispute) {
        return dispute.getScore() > 38;
    }

    /** DISPUT_88: amount > 5000. */
    boolean rule88Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_89: term > 40. */
    boolean rule89Term(Dispute dispute) {
        return dispute.getTerm() > 40;
    }

    /** DISPUT_90: limitAmount >= 1000. */
    boolean rule90LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_91: priority >= 39. */
    boolean rule91Priority(Dispute dispute) {
        return dispute.getPriority() >= 39;
    }

    /** DISPUT_92: feeAmount >= 500. */
    boolean rule92FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_93: ratePercent >= 3.33. */
    boolean rule93RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("3.33")) >= 0;
    }

    /** DISPUT_94: attempts < 31. */
    boolean rule94Attempts(Dispute dispute) {
        return dispute.getAttempts() < 31;
    }

    /** DISPUT_95: score > 12. */
    boolean rule95Score(Dispute dispute) {
        return dispute.getScore() > 12;
    }

    /** DISPUT_96: amount >= 250. */
    boolean rule96Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_97: term > 26. */
    boolean rule97Term(Dispute dispute) {
        return dispute.getTerm() > 26;
    }
}

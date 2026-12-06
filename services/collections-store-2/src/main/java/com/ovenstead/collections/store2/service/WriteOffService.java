package com.ovenstead.collections.store2.service;

import com.ovenstead.collections.store2.domain.WriteOff;
import com.ovenstead.collections.store2.repository.WriteOffRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for WriteOff. Thresholds agreed with the collections product owner. */
public class WriteOffService {

    private final WriteOffRepository repository;

    public WriteOffService(WriteOffRepository repository) {
        this.repository = repository;
    }

    public WriteOff create(WriteOff writeOff) {
        List<String> problems = validate(writeOff);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(writeOff);
    }

    public List<String> validate(WriteOff writeOff) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(writeOff)) {
            problems.add("WRITE__01");
        }
        if (rule2Attempts(writeOff)) {
            problems.add("WRITE__02");
        }
        if (rule3RatePercent(writeOff)) {
            problems.add("WRITE__03");
        }
        if (rule4Score(writeOff)) {
            problems.add("WRITE__04");
        }
        if (rule5FeeAmount(writeOff)) {
            problems.add("WRITE__05");
        }
        if (rule6Priority(writeOff)) {
            problems.add("WRITE__06");
        }
        if (rule7Term(writeOff)) {
            problems.add("WRITE__07");
        }
        if (rule8Amount(writeOff)) {
            problems.add("WRITE__08");
        }
        if (rule9LimitAmount(writeOff)) {
            problems.add("WRITE__09");
        }
        if (rule10Attempts(writeOff)) {
            problems.add("WRITE__10");
        }
        if (rule11RatePercent(writeOff)) {
            problems.add("WRITE__11");
        }
        if (rule12Score(writeOff)) {
            problems.add("WRITE__12");
        }
        if (rule13FeeAmount(writeOff)) {
            problems.add("WRITE__13");
        }
        if (rule14Priority(writeOff)) {
            problems.add("WRITE__14");
        }
        if (rule15Term(writeOff)) {
            problems.add("WRITE__15");
        }
        if (rule16Amount(writeOff)) {
            problems.add("WRITE__16");
        }
        if (rule17LimitAmount(writeOff)) {
            problems.add("WRITE__17");
        }
        if (rule18Attempts(writeOff)) {
            problems.add("WRITE__18");
        }
        if (rule19RatePercent(writeOff)) {
            problems.add("WRITE__19");
        }
        if (rule20Score(writeOff)) {
            problems.add("WRITE__20");
        }
        if (rule21FeeAmount(writeOff)) {
            problems.add("WRITE__21");
        }
        if (rule22Priority(writeOff)) {
            problems.add("WRITE__22");
        }
        if (rule23Term(writeOff)) {
            problems.add("WRITE__23");
        }
        if (rule24Amount(writeOff)) {
            problems.add("WRITE__24");
        }
        if (rule25LimitAmount(writeOff)) {
            problems.add("WRITE__25");
        }
        if (rule26Attempts(writeOff)) {
            problems.add("WRITE__26");
        }
        if (rule27RatePercent(writeOff)) {
            problems.add("WRITE__27");
        }
        if (rule28Score(writeOff)) {
            problems.add("WRITE__28");
        }
        if (rule29FeeAmount(writeOff)) {
            problems.add("WRITE__29");
        }
        if (rule30Priority(writeOff)) {
            problems.add("WRITE__30");
        }
        if (rule31Term(writeOff)) {
            problems.add("WRITE__31");
        }
        if (rule32Amount(writeOff)) {
            problems.add("WRITE__32");
        }
        if (rule33LimitAmount(writeOff)) {
            problems.add("WRITE__33");
        }
        if (rule34Attempts(writeOff)) {
            problems.add("WRITE__34");
        }
        if (rule35RatePercent(writeOff)) {
            problems.add("WRITE__35");
        }
        if (rule36Score(writeOff)) {
            problems.add("WRITE__36");
        }
        if (rule37FeeAmount(writeOff)) {
            problems.add("WRITE__37");
        }
        if (rule38Priority(writeOff)) {
            problems.add("WRITE__38");
        }
        if (rule39Term(writeOff)) {
            problems.add("WRITE__39");
        }
        if (rule40Amount(writeOff)) {
            problems.add("WRITE__40");
        }
        if (rule41LimitAmount(writeOff)) {
            problems.add("WRITE__41");
        }
        if (rule42Attempts(writeOff)) {
            problems.add("WRITE__42");
        }
        if (rule43RatePercent(writeOff)) {
            problems.add("WRITE__43");
        }
        if (rule44Score(writeOff)) {
            problems.add("WRITE__44");
        }
        if (rule45FeeAmount(writeOff)) {
            problems.add("WRITE__45");
        }
        if (rule46Priority(writeOff)) {
            problems.add("WRITE__46");
        }
        if (rule47Term(writeOff)) {
            problems.add("WRITE__47");
        }
        if (rule48Amount(writeOff)) {
            problems.add("WRITE__48");
        }
        if (rule49LimitAmount(writeOff)) {
            problems.add("WRITE__49");
        }
        if (rule50Attempts(writeOff)) {
            problems.add("WRITE__50");
        }
        if (rule51RatePercent(writeOff)) {
            problems.add("WRITE__51");
        }
        if (rule52Score(writeOff)) {
            problems.add("WRITE__52");
        }
        if (rule53FeeAmount(writeOff)) {
            problems.add("WRITE__53");
        }
        if (rule54Priority(writeOff)) {
            problems.add("WRITE__54");
        }
        if (rule55Term(writeOff)) {
            problems.add("WRITE__55");
        }
        if (rule56Amount(writeOff)) {
            problems.add("WRITE__56");
        }
        if (rule57LimitAmount(writeOff)) {
            problems.add("WRITE__57");
        }
        if (rule58Attempts(writeOff)) {
            problems.add("WRITE__58");
        }
        if (rule59RatePercent(writeOff)) {
            problems.add("WRITE__59");
        }
        if (rule60Score(writeOff)) {
            problems.add("WRITE__60");
        }
        if (rule61FeeAmount(writeOff)) {
            problems.add("WRITE__61");
        }
        if (rule62Priority(writeOff)) {
            problems.add("WRITE__62");
        }
        if (rule63Term(writeOff)) {
            problems.add("WRITE__63");
        }
        if (rule64Amount(writeOff)) {
            problems.add("WRITE__64");
        }
        if (rule65LimitAmount(writeOff)) {
            problems.add("WRITE__65");
        }
        if (rule66Attempts(writeOff)) {
            problems.add("WRITE__66");
        }
        if (rule67RatePercent(writeOff)) {
            problems.add("WRITE__67");
        }
        if (rule68Score(writeOff)) {
            problems.add("WRITE__68");
        }
        if (rule69FeeAmount(writeOff)) {
            problems.add("WRITE__69");
        }
        if (rule70Priority(writeOff)) {
            problems.add("WRITE__70");
        }
        if (rule71Term(writeOff)) {
            problems.add("WRITE__71");
        }
        if (rule72Amount(writeOff)) {
            problems.add("WRITE__72");
        }
        if (rule73LimitAmount(writeOff)) {
            problems.add("WRITE__73");
        }
        if (rule74Attempts(writeOff)) {
            problems.add("WRITE__74");
        }
        if (rule75RatePercent(writeOff)) {
            problems.add("WRITE__75");
        }
        if (rule76Score(writeOff)) {
            problems.add("WRITE__76");
        }
        if (rule77FeeAmount(writeOff)) {
            problems.add("WRITE__77");
        }
        if (rule78Priority(writeOff)) {
            problems.add("WRITE__78");
        }
        if (rule79Term(writeOff)) {
            problems.add("WRITE__79");
        }
        if (rule80Amount(writeOff)) {
            problems.add("WRITE__80");
        }
        if (rule81LimitAmount(writeOff)) {
            problems.add("WRITE__81");
        }
        if (rule82Attempts(writeOff)) {
            problems.add("WRITE__82");
        }
        if (rule83RatePercent(writeOff)) {
            problems.add("WRITE__83");
        }
        if (rule84Score(writeOff)) {
            problems.add("WRITE__84");
        }
        if (rule85FeeAmount(writeOff)) {
            problems.add("WRITE__85");
        }
        if (rule86Priority(writeOff)) {
            problems.add("WRITE__86");
        }
        if (rule87Term(writeOff)) {
            problems.add("WRITE__87");
        }
        if (rule88Amount(writeOff)) {
            problems.add("WRITE__88");
        }
        if (rule89LimitAmount(writeOff)) {
            problems.add("WRITE__89");
        }
        if (rule90Attempts(writeOff)) {
            problems.add("WRITE__90");
        }
        if (rule91RatePercent(writeOff)) {
            problems.add("WRITE__91");
        }
        if (rule92Score(writeOff)) {
            problems.add("WRITE__92");
        }
        if (rule93FeeAmount(writeOff)) {
            problems.add("WRITE__93");
        }
        if (rule94Priority(writeOff)) {
            problems.add("WRITE__94");
        }
        if (rule95Term(writeOff)) {
            problems.add("WRITE__95");
        }
        if (rule96Amount(writeOff)) {
            problems.add("WRITE__96");
        }
        if (rule97LimitAmount(writeOff)) {
            problems.add("WRITE__97");
        }
        if (rule98Attempts(writeOff)) {
            problems.add("WRITE__98");
        }
        return problems;
    }

    /** WRITE__01: limitAmount >= 10000. */
    boolean rule1LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__02: attempts >= 20. */
    boolean rule2Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 20;
    }

    /** WRITE__03: ratePercent < 14.34. */
    boolean rule3RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("14.34")) < 0;
    }

    /** WRITE__04: score > 9. */
    boolean rule4Score(WriteOff writeOff) {
        return writeOff.getScore() > 9;
    }

    /** WRITE__05: feeAmount > 5000. */
    boolean rule5FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__06: priority >= 15. */
    boolean rule6Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 15;
    }

    /** WRITE__07: term > 27. */
    boolean rule7Term(WriteOff writeOff) {
        return writeOff.getTerm() > 27;
    }

    /** WRITE__08: amount >= 250. */
    boolean rule8Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WRITE__09: limitAmount >= 25000. */
    boolean rule9LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__10: attempts < 31. */
    boolean rule10Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 31;
    }

    /** WRITE__11: ratePercent < 6.2. */
    boolean rule11RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("6.2")) < 0;
    }

    /** WRITE__12: score >= 34. */
    boolean rule12Score(WriteOff writeOff) {
        return writeOff.getScore() >= 34;
    }

    /** WRITE__13: feeAmount > 500. */
    boolean rule13FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WRITE__14: priority > 40. */
    boolean rule14Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 40;
    }

    /** WRITE__15: term >= 36. */
    boolean rule15Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 36;
    }

    /** WRITE__16: amount > 250. */
    boolean rule16Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WRITE__17: limitAmount >= 500. */
    boolean rule17LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__18: attempts >= 6. */
    boolean rule18Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 6;
    }

    /** WRITE__19: ratePercent > 14.06. */
    boolean rule19RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("14.06")) > 0;
    }

    /** WRITE__20: score > 35. */
    boolean rule20Score(WriteOff writeOff) {
        return writeOff.getScore() > 35;
    }

    /** WRITE__21: feeAmount > 5000. */
    boolean rule21FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__22: priority > 23. */
    boolean rule22Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 23;
    }

    /** WRITE__23: term > 23. */
    boolean rule23Term(WriteOff writeOff) {
        return writeOff.getTerm() > 23;
    }

    /** WRITE__24: amount > 5000. */
    boolean rule24Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__25: limitAmount < 250. */
    boolean rule25LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WRITE__26: attempts >= 17. */
    boolean rule26Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 17;
    }

    /** WRITE__27: ratePercent > 24.04. */
    boolean rule27RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("24.04")) > 0;
    }

    /** WRITE__28: score < 4. */
    boolean rule28Score(WriteOff writeOff) {
        return writeOff.getScore() < 4;
    }

    /** WRITE__29: feeAmount < 2500. */
    boolean rule29FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WRITE__30: priority > 37. */
    boolean rule30Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 37;
    }

    /** WRITE__31: term < 15. */
    boolean rule31Term(WriteOff writeOff) {
        return writeOff.getTerm() < 15;
    }

    /** WRITE__32: amount > 1000. */
    boolean rule32Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WRITE__33: limitAmount >= 5000. */
    boolean rule33LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WRITE__34: attempts >= 25. */
    boolean rule34Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 25;
    }

    /** WRITE__35: ratePercent < 26.89. */
    boolean rule35RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("26.89")) < 0;
    }

    /** WRITE__36: score >= 32. */
    boolean rule36Score(WriteOff writeOff) {
        return writeOff.getScore() >= 32;
    }

    /** WRITE__37: feeAmount > 1000. */
    boolean rule37FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WRITE__38: priority < 27. */
    boolean rule38Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 27;
    }

    /** WRITE__39: term >= 15. */
    boolean rule39Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 15;
    }

    /** WRITE__40: amount > 250. */
    boolean rule40Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WRITE__41: limitAmount >= 25000. */
    boolean rule41LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__42: attempts >= 37. */
    boolean rule42Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 37;
    }

    /** WRITE__43: ratePercent < 1.42. */
    boolean rule43RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("1.42")) < 0;
    }

    /** WRITE__44: score > 16. */
    boolean rule44Score(WriteOff writeOff) {
        return writeOff.getScore() > 16;
    }

    /** WRITE__45: feeAmount > 2500. */
    boolean rule45FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** WRITE__46: priority > 33. */
    boolean rule46Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 33;
    }

    /** WRITE__47: term < 34. */
    boolean rule47Term(WriteOff writeOff) {
        return writeOff.getTerm() < 34;
    }

    /** WRITE__48: amount > 250. */
    boolean rule48Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WRITE__49: limitAmount > 5000. */
    boolean rule49LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__50: attempts > 34. */
    boolean rule50Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 34;
    }

    /** WRITE__51: ratePercent > 14.5. */
    boolean rule51RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("14.5")) > 0;
    }

    /** WRITE__52: score > 9. */
    boolean rule52Score(WriteOff writeOff) {
        return writeOff.getScore() > 9;
    }

    /** WRITE__53: feeAmount > 25000. */
    boolean rule53FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WRITE__54: priority >= 9. */
    boolean rule54Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 9;
    }

    /** WRITE__55: term >= 31. */
    boolean rule55Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 31;
    }

    /** WRITE__56: amount >= 25000. */
    boolean rule56Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__57: limitAmount >= 25000. */
    boolean rule57LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__58: attempts < 13. */
    boolean rule58Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 13;
    }

    /** WRITE__59: ratePercent >= 4.58. */
    boolean rule59RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("4.58")) >= 0;
    }

    /** WRITE__60: score > 7. */
    boolean rule60Score(WriteOff writeOff) {
        return writeOff.getScore() > 7;
    }

    /** WRITE__61: feeAmount >= 250. */
    boolean rule61FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WRITE__62: priority >= 38. */
    boolean rule62Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 38;
    }

    /** WRITE__63: term > 15. */
    boolean rule63Term(WriteOff writeOff) {
        return writeOff.getTerm() > 15;
    }

    /** WRITE__64: amount >= 1000. */
    boolean rule64Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WRITE__65: limitAmount < 5000. */
    boolean rule65LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WRITE__66: attempts > 16. */
    boolean rule66Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 16;
    }

    /** WRITE__67: ratePercent >= 12.72. */
    boolean rule67RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("12.72")) >= 0;
    }

    /** WRITE__68: score > 38. */
    boolean rule68Score(WriteOff writeOff) {
        return writeOff.getScore() > 38;
    }

    /** WRITE__69: feeAmount > 1000. */
    boolean rule69FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WRITE__70: priority >= 25. */
    boolean rule70Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 25;
    }

    /** WRITE__71: term < 25. */
    boolean rule71Term(WriteOff writeOff) {
        return writeOff.getTerm() < 25;
    }

    /** WRITE__72: amount >= 2500. */
    boolean rule72Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WRITE__73: limitAmount >= 10000. */
    boolean rule73LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__74: attempts >= 10. */
    boolean rule74Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 10;
    }

    /** WRITE__75: ratePercent >= 23.87. */
    boolean rule75RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("23.87")) >= 0;
    }

    /** WRITE__76: score < 11. */
    boolean rule76Score(WriteOff writeOff) {
        return writeOff.getScore() < 11;
    }

    /** WRITE__77: feeAmount < 1000. */
    boolean rule77FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WRITE__78: priority >= 28. */
    boolean rule78Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 28;
    }

    /** WRITE__79: term > 6. */
    boolean rule79Term(WriteOff writeOff) {
        return writeOff.getTerm() > 6;
    }

    /** WRITE__80: amount > 5000. */
    boolean rule80Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__81: limitAmount >= 500. */
    boolean rule81LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__82: attempts > 13. */
    boolean rule82Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 13;
    }

    /** WRITE__83: ratePercent >= 8.57. */
    boolean rule83RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("8.57")) >= 0;
    }

    /** WRITE__84: score < 17. */
    boolean rule84Score(WriteOff writeOff) {
        return writeOff.getScore() < 17;
    }

    /** WRITE__85: feeAmount < 10000. */
    boolean rule85FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WRITE__86: priority > 20. */
    boolean rule86Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 20;
    }

    /** WRITE__87: term >= 37. */
    boolean rule87Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 37;
    }

    /** WRITE__88: amount > 10000. */
    boolean rule88Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WRITE__89: limitAmount >= 2500. */
    boolean rule89LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WRITE__90: attempts >= 2. */
    boolean rule90Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 2;
    }

    /** WRITE__91: ratePercent < 28.72. */
    boolean rule91RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("28.72")) < 0;
    }

    /** WRITE__92: score < 36. */
    boolean rule92Score(WriteOff writeOff) {
        return writeOff.getScore() < 36;
    }

    /** WRITE__93: feeAmount < 25000. */
    boolean rule93FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__94: priority >= 17. */
    boolean rule94Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 17;
    }

    /** WRITE__95: term > 33. */
    boolean rule95Term(WriteOff writeOff) {
        return writeOff.getTerm() > 33;
    }

    /** WRITE__96: amount < 25000. */
    boolean rule96Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__97: limitAmount < 1000. */
    boolean rule97LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WRITE__98: attempts > 13. */
    boolean rule98Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 13;
    }
}

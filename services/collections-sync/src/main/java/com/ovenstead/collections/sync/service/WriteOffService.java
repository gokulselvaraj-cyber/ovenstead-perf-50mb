package com.ovenstead.collections.sync.service;

import com.ovenstead.collections.sync.domain.WriteOff;
import com.ovenstead.collections.sync.repository.WriteOffRepository;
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
        if (rule1Amount(writeOff)) {
            problems.add("WRITE__01");
        }
        if (rule2Priority(writeOff)) {
            problems.add("WRITE__02");
        }
        if (rule3Term(writeOff)) {
            problems.add("WRITE__03");
        }
        if (rule4FeeAmount(writeOff)) {
            problems.add("WRITE__04");
        }
        if (rule5Score(writeOff)) {
            problems.add("WRITE__05");
        }
        if (rule6LimitAmount(writeOff)) {
            problems.add("WRITE__06");
        }
        if (rule7RatePercent(writeOff)) {
            problems.add("WRITE__07");
        }
        if (rule8Attempts(writeOff)) {
            problems.add("WRITE__08");
        }
        if (rule9Amount(writeOff)) {
            problems.add("WRITE__09");
        }
        if (rule10Priority(writeOff)) {
            problems.add("WRITE__10");
        }
        if (rule11Term(writeOff)) {
            problems.add("WRITE__11");
        }
        if (rule12FeeAmount(writeOff)) {
            problems.add("WRITE__12");
        }
        if (rule13Score(writeOff)) {
            problems.add("WRITE__13");
        }
        if (rule14LimitAmount(writeOff)) {
            problems.add("WRITE__14");
        }
        if (rule15RatePercent(writeOff)) {
            problems.add("WRITE__15");
        }
        if (rule16Attempts(writeOff)) {
            problems.add("WRITE__16");
        }
        if (rule17Amount(writeOff)) {
            problems.add("WRITE__17");
        }
        if (rule18Priority(writeOff)) {
            problems.add("WRITE__18");
        }
        if (rule19Term(writeOff)) {
            problems.add("WRITE__19");
        }
        if (rule20FeeAmount(writeOff)) {
            problems.add("WRITE__20");
        }
        if (rule21Score(writeOff)) {
            problems.add("WRITE__21");
        }
        if (rule22LimitAmount(writeOff)) {
            problems.add("WRITE__22");
        }
        if (rule23RatePercent(writeOff)) {
            problems.add("WRITE__23");
        }
        if (rule24Attempts(writeOff)) {
            problems.add("WRITE__24");
        }
        if (rule25Amount(writeOff)) {
            problems.add("WRITE__25");
        }
        if (rule26Priority(writeOff)) {
            problems.add("WRITE__26");
        }
        if (rule27Term(writeOff)) {
            problems.add("WRITE__27");
        }
        if (rule28FeeAmount(writeOff)) {
            problems.add("WRITE__28");
        }
        if (rule29Score(writeOff)) {
            problems.add("WRITE__29");
        }
        if (rule30LimitAmount(writeOff)) {
            problems.add("WRITE__30");
        }
        if (rule31RatePercent(writeOff)) {
            problems.add("WRITE__31");
        }
        if (rule32Attempts(writeOff)) {
            problems.add("WRITE__32");
        }
        if (rule33Amount(writeOff)) {
            problems.add("WRITE__33");
        }
        if (rule34Priority(writeOff)) {
            problems.add("WRITE__34");
        }
        if (rule35Term(writeOff)) {
            problems.add("WRITE__35");
        }
        if (rule36FeeAmount(writeOff)) {
            problems.add("WRITE__36");
        }
        if (rule37Score(writeOff)) {
            problems.add("WRITE__37");
        }
        if (rule38LimitAmount(writeOff)) {
            problems.add("WRITE__38");
        }
        if (rule39RatePercent(writeOff)) {
            problems.add("WRITE__39");
        }
        if (rule40Attempts(writeOff)) {
            problems.add("WRITE__40");
        }
        if (rule41Amount(writeOff)) {
            problems.add("WRITE__41");
        }
        if (rule42Priority(writeOff)) {
            problems.add("WRITE__42");
        }
        if (rule43Term(writeOff)) {
            problems.add("WRITE__43");
        }
        if (rule44FeeAmount(writeOff)) {
            problems.add("WRITE__44");
        }
        if (rule45Score(writeOff)) {
            problems.add("WRITE__45");
        }
        if (rule46LimitAmount(writeOff)) {
            problems.add("WRITE__46");
        }
        if (rule47RatePercent(writeOff)) {
            problems.add("WRITE__47");
        }
        if (rule48Attempts(writeOff)) {
            problems.add("WRITE__48");
        }
        if (rule49Amount(writeOff)) {
            problems.add("WRITE__49");
        }
        if (rule50Priority(writeOff)) {
            problems.add("WRITE__50");
        }
        if (rule51Term(writeOff)) {
            problems.add("WRITE__51");
        }
        if (rule52FeeAmount(writeOff)) {
            problems.add("WRITE__52");
        }
        if (rule53Score(writeOff)) {
            problems.add("WRITE__53");
        }
        if (rule54LimitAmount(writeOff)) {
            problems.add("WRITE__54");
        }
        if (rule55RatePercent(writeOff)) {
            problems.add("WRITE__55");
        }
        if (rule56Attempts(writeOff)) {
            problems.add("WRITE__56");
        }
        if (rule57Amount(writeOff)) {
            problems.add("WRITE__57");
        }
        if (rule58Priority(writeOff)) {
            problems.add("WRITE__58");
        }
        if (rule59Term(writeOff)) {
            problems.add("WRITE__59");
        }
        if (rule60FeeAmount(writeOff)) {
            problems.add("WRITE__60");
        }
        if (rule61Score(writeOff)) {
            problems.add("WRITE__61");
        }
        if (rule62LimitAmount(writeOff)) {
            problems.add("WRITE__62");
        }
        if (rule63RatePercent(writeOff)) {
            problems.add("WRITE__63");
        }
        if (rule64Attempts(writeOff)) {
            problems.add("WRITE__64");
        }
        if (rule65Amount(writeOff)) {
            problems.add("WRITE__65");
        }
        if (rule66Priority(writeOff)) {
            problems.add("WRITE__66");
        }
        if (rule67Term(writeOff)) {
            problems.add("WRITE__67");
        }
        if (rule68FeeAmount(writeOff)) {
            problems.add("WRITE__68");
        }
        if (rule69Score(writeOff)) {
            problems.add("WRITE__69");
        }
        if (rule70LimitAmount(writeOff)) {
            problems.add("WRITE__70");
        }
        if (rule71RatePercent(writeOff)) {
            problems.add("WRITE__71");
        }
        if (rule72Attempts(writeOff)) {
            problems.add("WRITE__72");
        }
        if (rule73Amount(writeOff)) {
            problems.add("WRITE__73");
        }
        if (rule74Priority(writeOff)) {
            problems.add("WRITE__74");
        }
        if (rule75Term(writeOff)) {
            problems.add("WRITE__75");
        }
        if (rule76FeeAmount(writeOff)) {
            problems.add("WRITE__76");
        }
        if (rule77Score(writeOff)) {
            problems.add("WRITE__77");
        }
        if (rule78LimitAmount(writeOff)) {
            problems.add("WRITE__78");
        }
        if (rule79RatePercent(writeOff)) {
            problems.add("WRITE__79");
        }
        if (rule80Attempts(writeOff)) {
            problems.add("WRITE__80");
        }
        if (rule81Amount(writeOff)) {
            problems.add("WRITE__81");
        }
        if (rule82Priority(writeOff)) {
            problems.add("WRITE__82");
        }
        if (rule83Term(writeOff)) {
            problems.add("WRITE__83");
        }
        if (rule84FeeAmount(writeOff)) {
            problems.add("WRITE__84");
        }
        if (rule85Score(writeOff)) {
            problems.add("WRITE__85");
        }
        if (rule86LimitAmount(writeOff)) {
            problems.add("WRITE__86");
        }
        if (rule87RatePercent(writeOff)) {
            problems.add("WRITE__87");
        }
        if (rule88Attempts(writeOff)) {
            problems.add("WRITE__88");
        }
        if (rule89Amount(writeOff)) {
            problems.add("WRITE__89");
        }
        if (rule90Priority(writeOff)) {
            problems.add("WRITE__90");
        }
        if (rule91Term(writeOff)) {
            problems.add("WRITE__91");
        }
        if (rule92FeeAmount(writeOff)) {
            problems.add("WRITE__92");
        }
        if (rule93Score(writeOff)) {
            problems.add("WRITE__93");
        }
        if (rule94LimitAmount(writeOff)) {
            problems.add("WRITE__94");
        }
        if (rule95RatePercent(writeOff)) {
            problems.add("WRITE__95");
        }
        if (rule96Attempts(writeOff)) {
            problems.add("WRITE__96");
        }
        if (rule97Amount(writeOff)) {
            problems.add("WRITE__97");
        }
        if (rule98Priority(writeOff)) {
            problems.add("WRITE__98");
        }
        return problems;
    }

    /** WRITE__01: amount < 10000. */
    boolean rule1Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WRITE__02: priority < 11. */
    boolean rule2Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 11;
    }

    /** WRITE__03: term < 14. */
    boolean rule3Term(WriteOff writeOff) {
        return writeOff.getTerm() < 14;
    }

    /** WRITE__04: feeAmount >= 500. */
    boolean rule4FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__05: score >= 22. */
    boolean rule5Score(WriteOff writeOff) {
        return writeOff.getScore() >= 22;
    }

    /** WRITE__06: limitAmount > 500. */
    boolean rule6LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WRITE__07: ratePercent > 14.54. */
    boolean rule7RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("14.54")) > 0;
    }

    /** WRITE__08: attempts > 29. */
    boolean rule8Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 29;
    }

    /** WRITE__09: amount < 10000. */
    boolean rule9Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WRITE__10: priority < 31. */
    boolean rule10Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 31;
    }

    /** WRITE__11: term < 39. */
    boolean rule11Term(WriteOff writeOff) {
        return writeOff.getTerm() < 39;
    }

    /** WRITE__12: feeAmount < 25000. */
    boolean rule12FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__13: score < 34. */
    boolean rule13Score(WriteOff writeOff) {
        return writeOff.getScore() < 34;
    }

    /** WRITE__14: limitAmount < 500. */
    boolean rule14LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WRITE__15: ratePercent >= 25.57. */
    boolean rule15RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("25.57")) >= 0;
    }

    /** WRITE__16: attempts > 36. */
    boolean rule16Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 36;
    }

    /** WRITE__17: amount < 250. */
    boolean rule17Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WRITE__18: priority < 12. */
    boolean rule18Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 12;
    }

    /** WRITE__19: term > 5. */
    boolean rule19Term(WriteOff writeOff) {
        return writeOff.getTerm() > 5;
    }

    /** WRITE__20: feeAmount >= 1000. */
    boolean rule20FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WRITE__21: score >= 30. */
    boolean rule21Score(WriteOff writeOff) {
        return writeOff.getScore() >= 30;
    }

    /** WRITE__22: limitAmount < 1000. */
    boolean rule22LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WRITE__23: ratePercent < 21.45. */
    boolean rule23RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("21.45")) < 0;
    }

    /** WRITE__24: attempts < 16. */
    boolean rule24Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 16;
    }

    /** WRITE__25: amount > 25000. */
    boolean rule25Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WRITE__26: priority > 35. */
    boolean rule26Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 35;
    }

    /** WRITE__27: term >= 40. */
    boolean rule27Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 40;
    }

    /** WRITE__28: feeAmount > 5000. */
    boolean rule28FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__29: score >= 21. */
    boolean rule29Score(WriteOff writeOff) {
        return writeOff.getScore() >= 21;
    }

    /** WRITE__30: limitAmount > 1000. */
    boolean rule30LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WRITE__31: ratePercent > 7.18. */
    boolean rule31RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("7.18")) > 0;
    }

    /** WRITE__32: attempts < 28. */
    boolean rule32Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 28;
    }

    /** WRITE__33: amount >= 2500. */
    boolean rule33Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WRITE__34: priority > 7. */
    boolean rule34Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 7;
    }

    /** WRITE__35: term >= 33. */
    boolean rule35Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 33;
    }

    /** WRITE__36: feeAmount >= 5000. */
    boolean rule36FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WRITE__37: score < 38. */
    boolean rule37Score(WriteOff writeOff) {
        return writeOff.getScore() < 38;
    }

    /** WRITE__38: limitAmount >= 2500. */
    boolean rule38LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WRITE__39: ratePercent > 5.08. */
    boolean rule39RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("5.08")) > 0;
    }

    /** WRITE__40: attempts < 18. */
    boolean rule40Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 18;
    }

    /** WRITE__41: amount > 500. */
    boolean rule41Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WRITE__42: priority < 14. */
    boolean rule42Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 14;
    }

    /** WRITE__43: term > 24. */
    boolean rule43Term(WriteOff writeOff) {
        return writeOff.getTerm() > 24;
    }

    /** WRITE__44: feeAmount > 500. */
    boolean rule44FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WRITE__45: score < 32. */
    boolean rule45Score(WriteOff writeOff) {
        return writeOff.getScore() < 32;
    }

    /** WRITE__46: limitAmount > 10000. */
    boolean rule46LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WRITE__47: ratePercent >= 27.8. */
    boolean rule47RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("27.8")) >= 0;
    }

    /** WRITE__48: attempts < 17. */
    boolean rule48Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 17;
    }

    /** WRITE__49: amount < 1000. */
    boolean rule49Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WRITE__50: priority >= 33. */
    boolean rule50Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 33;
    }

    /** WRITE__51: term > 27. */
    boolean rule51Term(WriteOff writeOff) {
        return writeOff.getTerm() > 27;
    }

    /** WRITE__52: feeAmount > 2500. */
    boolean rule52FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** WRITE__53: score < 12. */
    boolean rule53Score(WriteOff writeOff) {
        return writeOff.getScore() < 12;
    }

    /** WRITE__54: limitAmount < 10000. */
    boolean rule54LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WRITE__55: ratePercent > 10.76. */
    boolean rule55RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("10.76")) > 0;
    }

    /** WRITE__56: attempts > 10. */
    boolean rule56Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 10;
    }

    /** WRITE__57: amount > 5000. */
    boolean rule57Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__58: priority > 8. */
    boolean rule58Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 8;
    }

    /** WRITE__59: term > 34. */
    boolean rule59Term(WriteOff writeOff) {
        return writeOff.getTerm() > 34;
    }

    /** WRITE__60: feeAmount < 5000. */
    boolean rule60FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WRITE__61: score > 20. */
    boolean rule61Score(WriteOff writeOff) {
        return writeOff.getScore() > 20;
    }

    /** WRITE__62: limitAmount >= 500. */
    boolean rule62LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__63: ratePercent < 9.62. */
    boolean rule63RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("9.62")) < 0;
    }

    /** WRITE__64: attempts >= 10. */
    boolean rule64Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 10;
    }

    /** WRITE__65: amount >= 500. */
    boolean rule65Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__66: priority >= 28. */
    boolean rule66Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 28;
    }

    /** WRITE__67: term > 8. */
    boolean rule67Term(WriteOff writeOff) {
        return writeOff.getTerm() > 8;
    }

    /** WRITE__68: feeAmount >= 500. */
    boolean rule68FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__69: score > 34. */
    boolean rule69Score(WriteOff writeOff) {
        return writeOff.getScore() > 34;
    }

    /** WRITE__70: limitAmount > 500. */
    boolean rule70LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WRITE__71: ratePercent > 18.74. */
    boolean rule71RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("18.74")) > 0;
    }

    /** WRITE__72: attempts > 14. */
    boolean rule72Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 14;
    }

    /** WRITE__73: amount < 2500. */
    boolean rule73Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WRITE__74: priority >= 25. */
    boolean rule74Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 25;
    }

    /** WRITE__75: term > 4. */
    boolean rule75Term(WriteOff writeOff) {
        return writeOff.getTerm() > 4;
    }

    /** WRITE__76: feeAmount >= 250. */
    boolean rule76FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WRITE__77: score >= 30. */
    boolean rule77Score(WriteOff writeOff) {
        return writeOff.getScore() >= 30;
    }

    /** WRITE__78: limitAmount > 5000. */
    boolean rule78LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__79: ratePercent < 2.81. */
    boolean rule79RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("2.81")) < 0;
    }

    /** WRITE__80: attempts >= 37. */
    boolean rule80Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 37;
    }

    /** WRITE__81: amount >= 25000. */
    boolean rule81Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__82: priority >= 40. */
    boolean rule82Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 40;
    }

    /** WRITE__83: term >= 11. */
    boolean rule83Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 11;
    }

    /** WRITE__84: feeAmount > 25000. */
    boolean rule84FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WRITE__85: score > 32. */
    boolean rule85Score(WriteOff writeOff) {
        return writeOff.getScore() > 32;
    }

    /** WRITE__86: limitAmount > 250. */
    boolean rule86LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WRITE__87: ratePercent >= 7.16. */
    boolean rule87RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("7.16")) >= 0;
    }

    /** WRITE__88: attempts > 13. */
    boolean rule88Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 13;
    }

    /** WRITE__89: amount >= 1000. */
    boolean rule89Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WRITE__90: priority >= 3. */
    boolean rule90Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 3;
    }

    /** WRITE__91: term < 16. */
    boolean rule91Term(WriteOff writeOff) {
        return writeOff.getTerm() < 16;
    }

    /** WRITE__92: feeAmount >= 5000. */
    boolean rule92FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WRITE__93: score > 20. */
    boolean rule93Score(WriteOff writeOff) {
        return writeOff.getScore() > 20;
    }

    /** WRITE__94: limitAmount > 25000. */
    boolean rule94LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WRITE__95: ratePercent >= 17.15. */
    boolean rule95RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("17.15")) >= 0;
    }

    /** WRITE__96: attempts > 32. */
    boolean rule96Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 32;
    }

    /** WRITE__97: amount < 25000. */
    boolean rule97Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__98: priority < 38. */
    boolean rule98Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 38;
    }
}

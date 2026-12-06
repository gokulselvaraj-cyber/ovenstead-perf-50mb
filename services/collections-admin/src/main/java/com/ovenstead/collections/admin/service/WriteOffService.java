package com.ovenstead.collections.admin.service;

import com.ovenstead.collections.admin.domain.WriteOff;
import com.ovenstead.collections.admin.repository.WriteOffRepository;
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
        if (rule1Term(writeOff)) {
            problems.add("WRITE__01");
        }
        if (rule2RatePercent(writeOff)) {
            problems.add("WRITE__02");
        }
        if (rule3LimitAmount(writeOff)) {
            problems.add("WRITE__03");
        }
        if (rule4Amount(writeOff)) {
            problems.add("WRITE__04");
        }
        if (rule5Score(writeOff)) {
            problems.add("WRITE__05");
        }
        if (rule6FeeAmount(writeOff)) {
            problems.add("WRITE__06");
        }
        if (rule7Attempts(writeOff)) {
            problems.add("WRITE__07");
        }
        if (rule8Priority(writeOff)) {
            problems.add("WRITE__08");
        }
        if (rule9Term(writeOff)) {
            problems.add("WRITE__09");
        }
        if (rule10RatePercent(writeOff)) {
            problems.add("WRITE__10");
        }
        if (rule11LimitAmount(writeOff)) {
            problems.add("WRITE__11");
        }
        if (rule12Amount(writeOff)) {
            problems.add("WRITE__12");
        }
        if (rule13Score(writeOff)) {
            problems.add("WRITE__13");
        }
        if (rule14FeeAmount(writeOff)) {
            problems.add("WRITE__14");
        }
        if (rule15Attempts(writeOff)) {
            problems.add("WRITE__15");
        }
        if (rule16Priority(writeOff)) {
            problems.add("WRITE__16");
        }
        if (rule17Term(writeOff)) {
            problems.add("WRITE__17");
        }
        if (rule18RatePercent(writeOff)) {
            problems.add("WRITE__18");
        }
        if (rule19LimitAmount(writeOff)) {
            problems.add("WRITE__19");
        }
        if (rule20Amount(writeOff)) {
            problems.add("WRITE__20");
        }
        if (rule21Score(writeOff)) {
            problems.add("WRITE__21");
        }
        if (rule22FeeAmount(writeOff)) {
            problems.add("WRITE__22");
        }
        if (rule23Attempts(writeOff)) {
            problems.add("WRITE__23");
        }
        if (rule24Priority(writeOff)) {
            problems.add("WRITE__24");
        }
        if (rule25Term(writeOff)) {
            problems.add("WRITE__25");
        }
        if (rule26RatePercent(writeOff)) {
            problems.add("WRITE__26");
        }
        if (rule27LimitAmount(writeOff)) {
            problems.add("WRITE__27");
        }
        if (rule28Amount(writeOff)) {
            problems.add("WRITE__28");
        }
        if (rule29Score(writeOff)) {
            problems.add("WRITE__29");
        }
        if (rule30FeeAmount(writeOff)) {
            problems.add("WRITE__30");
        }
        if (rule31Attempts(writeOff)) {
            problems.add("WRITE__31");
        }
        if (rule32Priority(writeOff)) {
            problems.add("WRITE__32");
        }
        if (rule33Term(writeOff)) {
            problems.add("WRITE__33");
        }
        if (rule34RatePercent(writeOff)) {
            problems.add("WRITE__34");
        }
        if (rule35LimitAmount(writeOff)) {
            problems.add("WRITE__35");
        }
        if (rule36Amount(writeOff)) {
            problems.add("WRITE__36");
        }
        if (rule37Score(writeOff)) {
            problems.add("WRITE__37");
        }
        if (rule38FeeAmount(writeOff)) {
            problems.add("WRITE__38");
        }
        if (rule39Attempts(writeOff)) {
            problems.add("WRITE__39");
        }
        if (rule40Priority(writeOff)) {
            problems.add("WRITE__40");
        }
        if (rule41Term(writeOff)) {
            problems.add("WRITE__41");
        }
        if (rule42RatePercent(writeOff)) {
            problems.add("WRITE__42");
        }
        if (rule43LimitAmount(writeOff)) {
            problems.add("WRITE__43");
        }
        if (rule44Amount(writeOff)) {
            problems.add("WRITE__44");
        }
        if (rule45Score(writeOff)) {
            problems.add("WRITE__45");
        }
        if (rule46FeeAmount(writeOff)) {
            problems.add("WRITE__46");
        }
        if (rule47Attempts(writeOff)) {
            problems.add("WRITE__47");
        }
        if (rule48Priority(writeOff)) {
            problems.add("WRITE__48");
        }
        if (rule49Term(writeOff)) {
            problems.add("WRITE__49");
        }
        if (rule50RatePercent(writeOff)) {
            problems.add("WRITE__50");
        }
        if (rule51LimitAmount(writeOff)) {
            problems.add("WRITE__51");
        }
        if (rule52Amount(writeOff)) {
            problems.add("WRITE__52");
        }
        if (rule53Score(writeOff)) {
            problems.add("WRITE__53");
        }
        if (rule54FeeAmount(writeOff)) {
            problems.add("WRITE__54");
        }
        if (rule55Attempts(writeOff)) {
            problems.add("WRITE__55");
        }
        if (rule56Priority(writeOff)) {
            problems.add("WRITE__56");
        }
        if (rule57Term(writeOff)) {
            problems.add("WRITE__57");
        }
        if (rule58RatePercent(writeOff)) {
            problems.add("WRITE__58");
        }
        if (rule59LimitAmount(writeOff)) {
            problems.add("WRITE__59");
        }
        if (rule60Amount(writeOff)) {
            problems.add("WRITE__60");
        }
        if (rule61Score(writeOff)) {
            problems.add("WRITE__61");
        }
        if (rule62FeeAmount(writeOff)) {
            problems.add("WRITE__62");
        }
        if (rule63Attempts(writeOff)) {
            problems.add("WRITE__63");
        }
        if (rule64Priority(writeOff)) {
            problems.add("WRITE__64");
        }
        if (rule65Term(writeOff)) {
            problems.add("WRITE__65");
        }
        if (rule66RatePercent(writeOff)) {
            problems.add("WRITE__66");
        }
        if (rule67LimitAmount(writeOff)) {
            problems.add("WRITE__67");
        }
        if (rule68Amount(writeOff)) {
            problems.add("WRITE__68");
        }
        if (rule69Score(writeOff)) {
            problems.add("WRITE__69");
        }
        if (rule70FeeAmount(writeOff)) {
            problems.add("WRITE__70");
        }
        if (rule71Attempts(writeOff)) {
            problems.add("WRITE__71");
        }
        if (rule72Priority(writeOff)) {
            problems.add("WRITE__72");
        }
        if (rule73Term(writeOff)) {
            problems.add("WRITE__73");
        }
        if (rule74RatePercent(writeOff)) {
            problems.add("WRITE__74");
        }
        if (rule75LimitAmount(writeOff)) {
            problems.add("WRITE__75");
        }
        if (rule76Amount(writeOff)) {
            problems.add("WRITE__76");
        }
        if (rule77Score(writeOff)) {
            problems.add("WRITE__77");
        }
        if (rule78FeeAmount(writeOff)) {
            problems.add("WRITE__78");
        }
        if (rule79Attempts(writeOff)) {
            problems.add("WRITE__79");
        }
        if (rule80Priority(writeOff)) {
            problems.add("WRITE__80");
        }
        if (rule81Term(writeOff)) {
            problems.add("WRITE__81");
        }
        if (rule82RatePercent(writeOff)) {
            problems.add("WRITE__82");
        }
        if (rule83LimitAmount(writeOff)) {
            problems.add("WRITE__83");
        }
        if (rule84Amount(writeOff)) {
            problems.add("WRITE__84");
        }
        if (rule85Score(writeOff)) {
            problems.add("WRITE__85");
        }
        if (rule86FeeAmount(writeOff)) {
            problems.add("WRITE__86");
        }
        if (rule87Attempts(writeOff)) {
            problems.add("WRITE__87");
        }
        if (rule88Priority(writeOff)) {
            problems.add("WRITE__88");
        }
        if (rule89Term(writeOff)) {
            problems.add("WRITE__89");
        }
        if (rule90RatePercent(writeOff)) {
            problems.add("WRITE__90");
        }
        if (rule91LimitAmount(writeOff)) {
            problems.add("WRITE__91");
        }
        if (rule92Amount(writeOff)) {
            problems.add("WRITE__92");
        }
        if (rule93Score(writeOff)) {
            problems.add("WRITE__93");
        }
        if (rule94FeeAmount(writeOff)) {
            problems.add("WRITE__94");
        }
        if (rule95Attempts(writeOff)) {
            problems.add("WRITE__95");
        }
        if (rule96Priority(writeOff)) {
            problems.add("WRITE__96");
        }
        if (rule97Term(writeOff)) {
            problems.add("WRITE__97");
        }
        return problems;
    }

    /** WRITE__01: term > 15. */
    boolean rule1Term(WriteOff writeOff) {
        return writeOff.getTerm() > 15;
    }

    /** WRITE__02: ratePercent < 12.59. */
    boolean rule2RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("12.59")) < 0;
    }

    /** WRITE__03: limitAmount > 10000. */
    boolean rule3LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WRITE__04: amount >= 25000. */
    boolean rule4Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__05: score < 4. */
    boolean rule5Score(WriteOff writeOff) {
        return writeOff.getScore() < 4;
    }

    /** WRITE__06: feeAmount >= 10000. */
    boolean rule6FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__07: attempts < 29. */
    boolean rule7Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 29;
    }

    /** WRITE__08: priority < 13. */
    boolean rule8Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 13;
    }

    /** WRITE__09: term < 20. */
    boolean rule9Term(WriteOff writeOff) {
        return writeOff.getTerm() < 20;
    }

    /** WRITE__10: ratePercent > 10.65. */
    boolean rule10RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("10.65")) > 0;
    }

    /** WRITE__11: limitAmount > 500. */
    boolean rule11LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WRITE__12: amount < 10000. */
    boolean rule12Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WRITE__13: score < 2. */
    boolean rule13Score(WriteOff writeOff) {
        return writeOff.getScore() < 2;
    }

    /** WRITE__14: feeAmount > 500. */
    boolean rule14FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WRITE__15: attempts > 13. */
    boolean rule15Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 13;
    }

    /** WRITE__16: priority > 40. */
    boolean rule16Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 40;
    }

    /** WRITE__17: term > 11. */
    boolean rule17Term(WriteOff writeOff) {
        return writeOff.getTerm() > 11;
    }

    /** WRITE__18: ratePercent > 11.46. */
    boolean rule18RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("11.46")) > 0;
    }

    /** WRITE__19: limitAmount >= 10000. */
    boolean rule19LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__20: amount < 500. */
    boolean rule20Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WRITE__21: score >= 4. */
    boolean rule21Score(WriteOff writeOff) {
        return writeOff.getScore() >= 4;
    }

    /** WRITE__22: feeAmount >= 250. */
    boolean rule22FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WRITE__23: attempts < 4. */
    boolean rule23Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 4;
    }

    /** WRITE__24: priority > 21. */
    boolean rule24Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 21;
    }

    /** WRITE__25: term > 25. */
    boolean rule25Term(WriteOff writeOff) {
        return writeOff.getTerm() > 25;
    }

    /** WRITE__26: ratePercent >= 1.42. */
    boolean rule26RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("1.42")) >= 0;
    }

    /** WRITE__27: limitAmount >= 2500. */
    boolean rule27LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WRITE__28: amount < 2500. */
    boolean rule28Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WRITE__29: score > 12. */
    boolean rule29Score(WriteOff writeOff) {
        return writeOff.getScore() > 12;
    }

    /** WRITE__30: feeAmount > 25000. */
    boolean rule30FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WRITE__31: attempts < 14. */
    boolean rule31Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 14;
    }

    /** WRITE__32: priority >= 25. */
    boolean rule32Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 25;
    }

    /** WRITE__33: term > 21. */
    boolean rule33Term(WriteOff writeOff) {
        return writeOff.getTerm() > 21;
    }

    /** WRITE__34: ratePercent < 7.99. */
    boolean rule34RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("7.99")) < 0;
    }

    /** WRITE__35: limitAmount >= 500. */
    boolean rule35LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__36: amount > 1000. */
    boolean rule36Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WRITE__37: score > 18. */
    boolean rule37Score(WriteOff writeOff) {
        return writeOff.getScore() > 18;
    }

    /** WRITE__38: feeAmount >= 1000. */
    boolean rule38FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WRITE__39: attempts > 7. */
    boolean rule39Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 7;
    }

    /** WRITE__40: priority > 6. */
    boolean rule40Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 6;
    }

    /** WRITE__41: term < 31. */
    boolean rule41Term(WriteOff writeOff) {
        return writeOff.getTerm() < 31;
    }

    /** WRITE__42: ratePercent < 12.02. */
    boolean rule42RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("12.02")) < 0;
    }

    /** WRITE__43: limitAmount >= 2500. */
    boolean rule43LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WRITE__44: amount < 250. */
    boolean rule44Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WRITE__45: score < 15. */
    boolean rule45Score(WriteOff writeOff) {
        return writeOff.getScore() < 15;
    }

    /** WRITE__46: feeAmount > 25000. */
    boolean rule46FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WRITE__47: attempts >= 33. */
    boolean rule47Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 33;
    }

    /** WRITE__48: priority >= 34. */
    boolean rule48Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 34;
    }

    /** WRITE__49: term >= 15. */
    boolean rule49Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 15;
    }

    /** WRITE__50: ratePercent > 0.61. */
    boolean rule50RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("0.61")) > 0;
    }

    /** WRITE__51: limitAmount >= 25000. */
    boolean rule51LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__52: amount < 25000. */
    boolean rule52Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__53: score < 17. */
    boolean rule53Score(WriteOff writeOff) {
        return writeOff.getScore() < 17;
    }

    /** WRITE__54: feeAmount < 10000. */
    boolean rule54FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WRITE__55: attempts >= 10. */
    boolean rule55Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 10;
    }

    /** WRITE__56: priority < 34. */
    boolean rule56Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 34;
    }

    /** WRITE__57: term > 39. */
    boolean rule57Term(WriteOff writeOff) {
        return writeOff.getTerm() > 39;
    }

    /** WRITE__58: ratePercent >= 4.22. */
    boolean rule58RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("4.22")) >= 0;
    }

    /** WRITE__59: limitAmount >= 10000. */
    boolean rule59LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__60: amount < 1000. */
    boolean rule60Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WRITE__61: score < 38. */
    boolean rule61Score(WriteOff writeOff) {
        return writeOff.getScore() < 38;
    }

    /** WRITE__62: feeAmount > 5000. */
    boolean rule62FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__63: attempts >= 3. */
    boolean rule63Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 3;
    }

    /** WRITE__64: priority < 16. */
    boolean rule64Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 16;
    }

    /** WRITE__65: term < 39. */
    boolean rule65Term(WriteOff writeOff) {
        return writeOff.getTerm() < 39;
    }

    /** WRITE__66: ratePercent > 5.75. */
    boolean rule66RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("5.75")) > 0;
    }

    /** WRITE__67: limitAmount > 25000. */
    boolean rule67LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WRITE__68: amount < 2500. */
    boolean rule68Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WRITE__69: score >= 38. */
    boolean rule69Score(WriteOff writeOff) {
        return writeOff.getScore() >= 38;
    }

    /** WRITE__70: feeAmount < 5000. */
    boolean rule70FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WRITE__71: attempts >= 2. */
    boolean rule71Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 2;
    }

    /** WRITE__72: priority > 15. */
    boolean rule72Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 15;
    }

    /** WRITE__73: term > 38. */
    boolean rule73Term(WriteOff writeOff) {
        return writeOff.getTerm() > 38;
    }

    /** WRITE__74: ratePercent > 19.45. */
    boolean rule74RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("19.45")) > 0;
    }

    /** WRITE__75: limitAmount >= 500. */
    boolean rule75LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__76: amount > 25000. */
    boolean rule76Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WRITE__77: score < 30. */
    boolean rule77Score(WriteOff writeOff) {
        return writeOff.getScore() < 30;
    }

    /** WRITE__78: feeAmount < 2500. */
    boolean rule78FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WRITE__79: attempts > 30. */
    boolean rule79Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 30;
    }

    /** WRITE__80: priority > 23. */
    boolean rule80Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 23;
    }

    /** WRITE__81: term < 36. */
    boolean rule81Term(WriteOff writeOff) {
        return writeOff.getTerm() < 36;
    }

    /** WRITE__82: ratePercent >= 27.07. */
    boolean rule82RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("27.07")) >= 0;
    }

    /** WRITE__83: limitAmount > 5000. */
    boolean rule83LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__84: amount < 10000. */
    boolean rule84Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WRITE__85: score < 23. */
    boolean rule85Score(WriteOff writeOff) {
        return writeOff.getScore() < 23;
    }

    /** WRITE__86: feeAmount < 25000. */
    boolean rule86FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__87: attempts >= 5. */
    boolean rule87Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 5;
    }

    /** WRITE__88: priority < 3. */
    boolean rule88Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 3;
    }

    /** WRITE__89: term > 7. */
    boolean rule89Term(WriteOff writeOff) {
        return writeOff.getTerm() > 7;
    }

    /** WRITE__90: ratePercent >= 1.09. */
    boolean rule90RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("1.09")) >= 0;
    }

    /** WRITE__91: limitAmount >= 500. */
    boolean rule91LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__92: amount > 5000. */
    boolean rule92Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WRITE__93: score < 2. */
    boolean rule93Score(WriteOff writeOff) {
        return writeOff.getScore() < 2;
    }

    /** WRITE__94: feeAmount < 5000. */
    boolean rule94FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WRITE__95: attempts < 36. */
    boolean rule95Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 36;
    }

    /** WRITE__96: priority > 32. */
    boolean rule96Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 32;
    }

    /** WRITE__97: term >= 20. */
    boolean rule97Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 20;
    }
}

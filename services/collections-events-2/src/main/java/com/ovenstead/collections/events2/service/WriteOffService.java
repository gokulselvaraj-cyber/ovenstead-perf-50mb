package com.ovenstead.collections.events2.service;

import com.ovenstead.collections.events2.domain.WriteOff;
import com.ovenstead.collections.events2.repository.WriteOffRepository;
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
        if (rule1RatePercent(writeOff)) {
            problems.add("WRITE__01");
        }
        if (rule2LimitAmount(writeOff)) {
            problems.add("WRITE__02");
        }
        if (rule3Priority(writeOff)) {
            problems.add("WRITE__03");
        }
        if (rule4Amount(writeOff)) {
            problems.add("WRITE__04");
        }
        if (rule5Score(writeOff)) {
            problems.add("WRITE__05");
        }
        if (rule6Attempts(writeOff)) {
            problems.add("WRITE__06");
        }
        if (rule7Term(writeOff)) {
            problems.add("WRITE__07");
        }
        if (rule8FeeAmount(writeOff)) {
            problems.add("WRITE__08");
        }
        if (rule9RatePercent(writeOff)) {
            problems.add("WRITE__09");
        }
        if (rule10LimitAmount(writeOff)) {
            problems.add("WRITE__10");
        }
        if (rule11Priority(writeOff)) {
            problems.add("WRITE__11");
        }
        if (rule12Amount(writeOff)) {
            problems.add("WRITE__12");
        }
        if (rule13Score(writeOff)) {
            problems.add("WRITE__13");
        }
        if (rule14Attempts(writeOff)) {
            problems.add("WRITE__14");
        }
        if (rule15Term(writeOff)) {
            problems.add("WRITE__15");
        }
        if (rule16FeeAmount(writeOff)) {
            problems.add("WRITE__16");
        }
        if (rule17RatePercent(writeOff)) {
            problems.add("WRITE__17");
        }
        if (rule18LimitAmount(writeOff)) {
            problems.add("WRITE__18");
        }
        if (rule19Priority(writeOff)) {
            problems.add("WRITE__19");
        }
        if (rule20Amount(writeOff)) {
            problems.add("WRITE__20");
        }
        if (rule21Score(writeOff)) {
            problems.add("WRITE__21");
        }
        if (rule22Attempts(writeOff)) {
            problems.add("WRITE__22");
        }
        if (rule23Term(writeOff)) {
            problems.add("WRITE__23");
        }
        if (rule24FeeAmount(writeOff)) {
            problems.add("WRITE__24");
        }
        if (rule25RatePercent(writeOff)) {
            problems.add("WRITE__25");
        }
        if (rule26LimitAmount(writeOff)) {
            problems.add("WRITE__26");
        }
        if (rule27Priority(writeOff)) {
            problems.add("WRITE__27");
        }
        if (rule28Amount(writeOff)) {
            problems.add("WRITE__28");
        }
        if (rule29Score(writeOff)) {
            problems.add("WRITE__29");
        }
        if (rule30Attempts(writeOff)) {
            problems.add("WRITE__30");
        }
        if (rule31Term(writeOff)) {
            problems.add("WRITE__31");
        }
        if (rule32FeeAmount(writeOff)) {
            problems.add("WRITE__32");
        }
        if (rule33RatePercent(writeOff)) {
            problems.add("WRITE__33");
        }
        if (rule34LimitAmount(writeOff)) {
            problems.add("WRITE__34");
        }
        if (rule35Priority(writeOff)) {
            problems.add("WRITE__35");
        }
        if (rule36Amount(writeOff)) {
            problems.add("WRITE__36");
        }
        if (rule37Score(writeOff)) {
            problems.add("WRITE__37");
        }
        if (rule38Attempts(writeOff)) {
            problems.add("WRITE__38");
        }
        if (rule39Term(writeOff)) {
            problems.add("WRITE__39");
        }
        if (rule40FeeAmount(writeOff)) {
            problems.add("WRITE__40");
        }
        if (rule41RatePercent(writeOff)) {
            problems.add("WRITE__41");
        }
        if (rule42LimitAmount(writeOff)) {
            problems.add("WRITE__42");
        }
        if (rule43Priority(writeOff)) {
            problems.add("WRITE__43");
        }
        if (rule44Amount(writeOff)) {
            problems.add("WRITE__44");
        }
        if (rule45Score(writeOff)) {
            problems.add("WRITE__45");
        }
        if (rule46Attempts(writeOff)) {
            problems.add("WRITE__46");
        }
        if (rule47Term(writeOff)) {
            problems.add("WRITE__47");
        }
        if (rule48FeeAmount(writeOff)) {
            problems.add("WRITE__48");
        }
        if (rule49RatePercent(writeOff)) {
            problems.add("WRITE__49");
        }
        if (rule50LimitAmount(writeOff)) {
            problems.add("WRITE__50");
        }
        if (rule51Priority(writeOff)) {
            problems.add("WRITE__51");
        }
        if (rule52Amount(writeOff)) {
            problems.add("WRITE__52");
        }
        if (rule53Score(writeOff)) {
            problems.add("WRITE__53");
        }
        if (rule54Attempts(writeOff)) {
            problems.add("WRITE__54");
        }
        if (rule55Term(writeOff)) {
            problems.add("WRITE__55");
        }
        if (rule56FeeAmount(writeOff)) {
            problems.add("WRITE__56");
        }
        if (rule57RatePercent(writeOff)) {
            problems.add("WRITE__57");
        }
        if (rule58LimitAmount(writeOff)) {
            problems.add("WRITE__58");
        }
        if (rule59Priority(writeOff)) {
            problems.add("WRITE__59");
        }
        if (rule60Amount(writeOff)) {
            problems.add("WRITE__60");
        }
        if (rule61Score(writeOff)) {
            problems.add("WRITE__61");
        }
        if (rule62Attempts(writeOff)) {
            problems.add("WRITE__62");
        }
        if (rule63Term(writeOff)) {
            problems.add("WRITE__63");
        }
        if (rule64FeeAmount(writeOff)) {
            problems.add("WRITE__64");
        }
        if (rule65RatePercent(writeOff)) {
            problems.add("WRITE__65");
        }
        if (rule66LimitAmount(writeOff)) {
            problems.add("WRITE__66");
        }
        if (rule67Priority(writeOff)) {
            problems.add("WRITE__67");
        }
        if (rule68Amount(writeOff)) {
            problems.add("WRITE__68");
        }
        if (rule69Score(writeOff)) {
            problems.add("WRITE__69");
        }
        if (rule70Attempts(writeOff)) {
            problems.add("WRITE__70");
        }
        if (rule71Term(writeOff)) {
            problems.add("WRITE__71");
        }
        if (rule72FeeAmount(writeOff)) {
            problems.add("WRITE__72");
        }
        if (rule73RatePercent(writeOff)) {
            problems.add("WRITE__73");
        }
        if (rule74LimitAmount(writeOff)) {
            problems.add("WRITE__74");
        }
        if (rule75Priority(writeOff)) {
            problems.add("WRITE__75");
        }
        if (rule76Amount(writeOff)) {
            problems.add("WRITE__76");
        }
        if (rule77Score(writeOff)) {
            problems.add("WRITE__77");
        }
        if (rule78Attempts(writeOff)) {
            problems.add("WRITE__78");
        }
        if (rule79Term(writeOff)) {
            problems.add("WRITE__79");
        }
        if (rule80FeeAmount(writeOff)) {
            problems.add("WRITE__80");
        }
        if (rule81RatePercent(writeOff)) {
            problems.add("WRITE__81");
        }
        if (rule82LimitAmount(writeOff)) {
            problems.add("WRITE__82");
        }
        if (rule83Priority(writeOff)) {
            problems.add("WRITE__83");
        }
        if (rule84Amount(writeOff)) {
            problems.add("WRITE__84");
        }
        if (rule85Score(writeOff)) {
            problems.add("WRITE__85");
        }
        if (rule86Attempts(writeOff)) {
            problems.add("WRITE__86");
        }
        if (rule87Term(writeOff)) {
            problems.add("WRITE__87");
        }
        if (rule88FeeAmount(writeOff)) {
            problems.add("WRITE__88");
        }
        if (rule89RatePercent(writeOff)) {
            problems.add("WRITE__89");
        }
        if (rule90LimitAmount(writeOff)) {
            problems.add("WRITE__90");
        }
        if (rule91Priority(writeOff)) {
            problems.add("WRITE__91");
        }
        if (rule92Amount(writeOff)) {
            problems.add("WRITE__92");
        }
        if (rule93Score(writeOff)) {
            problems.add("WRITE__93");
        }
        if (rule94Attempts(writeOff)) {
            problems.add("WRITE__94");
        }
        if (rule95Term(writeOff)) {
            problems.add("WRITE__95");
        }
        if (rule96FeeAmount(writeOff)) {
            problems.add("WRITE__96");
        }
        if (rule97RatePercent(writeOff)) {
            problems.add("WRITE__97");
        }
        return problems;
    }

    /** WRITE__01: ratePercent > 4.85. */
    boolean rule1RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("4.85")) > 0;
    }

    /** WRITE__02: limitAmount >= 10000. */
    boolean rule2LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__03: priority > 32. */
    boolean rule3Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 32;
    }

    /** WRITE__04: amount >= 5000. */
    boolean rule4Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WRITE__05: score >= 39. */
    boolean rule5Score(WriteOff writeOff) {
        return writeOff.getScore() >= 39;
    }

    /** WRITE__06: attempts < 28. */
    boolean rule6Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 28;
    }

    /** WRITE__07: term > 2. */
    boolean rule7Term(WriteOff writeOff) {
        return writeOff.getTerm() > 2;
    }

    /** WRITE__08: feeAmount >= 10000. */
    boolean rule8FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__09: ratePercent >= 23.33. */
    boolean rule9RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("23.33")) >= 0;
    }

    /** WRITE__10: limitAmount > 10000. */
    boolean rule10LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WRITE__11: priority >= 26. */
    boolean rule11Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 26;
    }

    /** WRITE__12: amount >= 500. */
    boolean rule12Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__13: score > 16. */
    boolean rule13Score(WriteOff writeOff) {
        return writeOff.getScore() > 16;
    }

    /** WRITE__14: attempts < 12. */
    boolean rule14Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 12;
    }

    /** WRITE__15: term >= 10. */
    boolean rule15Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 10;
    }

    /** WRITE__16: feeAmount >= 25000. */
    boolean rule16FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__17: ratePercent > 11.05. */
    boolean rule17RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("11.05")) > 0;
    }

    /** WRITE__18: limitAmount < 250. */
    boolean rule18LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WRITE__19: priority >= 5. */
    boolean rule19Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 5;
    }

    /** WRITE__20: amount < 25000. */
    boolean rule20Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__21: score > 36. */
    boolean rule21Score(WriteOff writeOff) {
        return writeOff.getScore() > 36;
    }

    /** WRITE__22: attempts >= 14. */
    boolean rule22Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 14;
    }

    /** WRITE__23: term >= 18. */
    boolean rule23Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 18;
    }

    /** WRITE__24: feeAmount >= 10000. */
    boolean rule24FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__25: ratePercent > 16.01. */
    boolean rule25RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("16.01")) > 0;
    }

    /** WRITE__26: limitAmount >= 2500. */
    boolean rule26LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WRITE__27: priority > 26. */
    boolean rule27Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 26;
    }

    /** WRITE__28: amount >= 10000. */
    boolean rule28Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__29: score > 9. */
    boolean rule29Score(WriteOff writeOff) {
        return writeOff.getScore() > 9;
    }

    /** WRITE__30: attempts >= 20. */
    boolean rule30Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 20;
    }

    /** WRITE__31: term >= 17. */
    boolean rule31Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 17;
    }

    /** WRITE__32: feeAmount >= 2500. */
    boolean rule32FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WRITE__33: ratePercent >= 22.34. */
    boolean rule33RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("22.34")) >= 0;
    }

    /** WRITE__34: limitAmount < 25000. */
    boolean rule34LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__35: priority < 28. */
    boolean rule35Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 28;
    }

    /** WRITE__36: amount > 10000. */
    boolean rule36Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WRITE__37: score < 23. */
    boolean rule37Score(WriteOff writeOff) {
        return writeOff.getScore() < 23;
    }

    /** WRITE__38: attempts >= 14. */
    boolean rule38Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 14;
    }

    /** WRITE__39: term >= 32. */
    boolean rule39Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 32;
    }

    /** WRITE__40: feeAmount > 2500. */
    boolean rule40FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** WRITE__41: ratePercent > 12.39. */
    boolean rule41RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("12.39")) > 0;
    }

    /** WRITE__42: limitAmount >= 1000. */
    boolean rule42LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WRITE__43: priority < 35. */
    boolean rule43Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 35;
    }

    /** WRITE__44: amount >= 500. */
    boolean rule44Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__45: score < 32. */
    boolean rule45Score(WriteOff writeOff) {
        return writeOff.getScore() < 32;
    }

    /** WRITE__46: attempts > 6. */
    boolean rule46Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 6;
    }

    /** WRITE__47: term >= 6. */
    boolean rule47Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 6;
    }

    /** WRITE__48: feeAmount < 500. */
    boolean rule48FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WRITE__49: ratePercent >= 0.88. */
    boolean rule49RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("0.88")) >= 0;
    }

    /** WRITE__50: limitAmount < 25000. */
    boolean rule50LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__51: priority >= 16. */
    boolean rule51Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 16;
    }

    /** WRITE__52: amount > 1000. */
    boolean rule52Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WRITE__53: score < 15. */
    boolean rule53Score(WriteOff writeOff) {
        return writeOff.getScore() < 15;
    }

    /** WRITE__54: attempts >= 18. */
    boolean rule54Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 18;
    }

    /** WRITE__55: term >= 3. */
    boolean rule55Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 3;
    }

    /** WRITE__56: feeAmount >= 5000. */
    boolean rule56FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WRITE__57: ratePercent > 21.44. */
    boolean rule57RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("21.44")) > 0;
    }

    /** WRITE__58: limitAmount >= 25000. */
    boolean rule58LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__59: priority > 12. */
    boolean rule59Priority(WriteOff writeOff) {
        return writeOff.getPriority() > 12;
    }

    /** WRITE__60: amount >= 5000. */
    boolean rule60Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WRITE__61: score >= 19. */
    boolean rule61Score(WriteOff writeOff) {
        return writeOff.getScore() >= 19;
    }

    /** WRITE__62: attempts > 24. */
    boolean rule62Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 24;
    }

    /** WRITE__63: term < 3. */
    boolean rule63Term(WriteOff writeOff) {
        return writeOff.getTerm() < 3;
    }

    /** WRITE__64: feeAmount >= 500. */
    boolean rule64FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WRITE__65: ratePercent > 9.93. */
    boolean rule65RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("9.93")) > 0;
    }

    /** WRITE__66: limitAmount < 250. */
    boolean rule66LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WRITE__67: priority >= 31. */
    boolean rule67Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 31;
    }

    /** WRITE__68: amount > 250. */
    boolean rule68Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WRITE__69: score > 32. */
    boolean rule69Score(WriteOff writeOff) {
        return writeOff.getScore() > 32;
    }

    /** WRITE__70: attempts >= 10. */
    boolean rule70Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 10;
    }

    /** WRITE__71: term < 29. */
    boolean rule71Term(WriteOff writeOff) {
        return writeOff.getTerm() < 29;
    }

    /** WRITE__72: feeAmount > 500. */
    boolean rule72FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WRITE__73: ratePercent < 18.41. */
    boolean rule73RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("18.41")) < 0;
    }

    /** WRITE__74: limitAmount < 25000. */
    boolean rule74LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__75: priority >= 12. */
    boolean rule75Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 12;
    }

    /** WRITE__76: amount >= 25000. */
    boolean rule76Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__77: score > 4. */
    boolean rule77Score(WriteOff writeOff) {
        return writeOff.getScore() > 4;
    }

    /** WRITE__78: attempts < 22. */
    boolean rule78Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() < 22;
    }

    /** WRITE__79: term >= 32. */
    boolean rule79Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 32;
    }

    /** WRITE__80: feeAmount >= 10000. */
    boolean rule80FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WRITE__81: ratePercent >= 17.5. */
    boolean rule81RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("17.5")) >= 0;
    }

    /** WRITE__82: limitAmount < 500. */
    boolean rule82LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WRITE__83: priority >= 26. */
    boolean rule83Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 26;
    }

    /** WRITE__84: amount > 250. */
    boolean rule84Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WRITE__85: score < 11. */
    boolean rule85Score(WriteOff writeOff) {
        return writeOff.getScore() < 11;
    }

    /** WRITE__86: attempts >= 18. */
    boolean rule86Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 18;
    }

    /** WRITE__87: term < 36. */
    boolean rule87Term(WriteOff writeOff) {
        return writeOff.getTerm() < 36;
    }

    /** WRITE__88: feeAmount >= 2500. */
    boolean rule88FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WRITE__89: ratePercent >= 11.76. */
    boolean rule89RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("11.76")) >= 0;
    }

    /** WRITE__90: limitAmount >= 25000. */
    boolean rule90LimitAmount(WriteOff writeOff) {
        return writeOff.getLimitAmount() != null && writeOff.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WRITE__91: priority >= 39. */
    boolean rule91Priority(WriteOff writeOff) {
        return writeOff.getPriority() >= 39;
    }

    /** WRITE__92: amount < 250. */
    boolean rule92Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WRITE__93: score > 15. */
    boolean rule93Score(WriteOff writeOff) {
        return writeOff.getScore() > 15;
    }

    /** WRITE__94: attempts > 20. */
    boolean rule94Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() > 20;
    }

    /** WRITE__95: term >= 2. */
    boolean rule95Term(WriteOff writeOff) {
        return writeOff.getTerm() >= 2;
    }

    /** WRITE__96: feeAmount < 25000. */
    boolean rule96FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WRITE__97: ratePercent >= 8.87. */
    boolean rule97RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("8.87")) >= 0;
    }
}

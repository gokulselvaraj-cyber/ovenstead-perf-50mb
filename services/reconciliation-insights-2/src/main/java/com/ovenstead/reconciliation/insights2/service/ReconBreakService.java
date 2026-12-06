package com.ovenstead.reconciliation.insights2.service;

import com.ovenstead.reconciliation.insights2.domain.ReconBreak;
import com.ovenstead.reconciliation.insights2.repository.ReconBreakRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for ReconBreak. Thresholds agreed with the reconciliation product owner. */
public class ReconBreakService {

    private final ReconBreakRepository repository;

    public ReconBreakService(ReconBreakRepository repository) {
        this.repository = repository;
    }

    public ReconBreak create(ReconBreak reconBreak) {
        List<String> problems = validate(reconBreak);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(reconBreak);
    }

    public List<String> validate(ReconBreak reconBreak) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(reconBreak)) {
            problems.add("RECON__01");
        }
        if (rule2Priority(reconBreak)) {
            problems.add("RECON__02");
        }
        if (rule3FeeAmount(reconBreak)) {
            problems.add("RECON__03");
        }
        if (rule4Term(reconBreak)) {
            problems.add("RECON__04");
        }
        if (rule5Amount(reconBreak)) {
            problems.add("RECON__05");
        }
        if (rule6Attempts(reconBreak)) {
            problems.add("RECON__06");
        }
        if (rule7RatePercent(reconBreak)) {
            problems.add("RECON__07");
        }
        if (rule8LimitAmount(reconBreak)) {
            problems.add("RECON__08");
        }
        if (rule9Score(reconBreak)) {
            problems.add("RECON__09");
        }
        if (rule10Priority(reconBreak)) {
            problems.add("RECON__10");
        }
        if (rule11FeeAmount(reconBreak)) {
            problems.add("RECON__11");
        }
        if (rule12Term(reconBreak)) {
            problems.add("RECON__12");
        }
        if (rule13Amount(reconBreak)) {
            problems.add("RECON__13");
        }
        if (rule14Attempts(reconBreak)) {
            problems.add("RECON__14");
        }
        if (rule15RatePercent(reconBreak)) {
            problems.add("RECON__15");
        }
        if (rule16LimitAmount(reconBreak)) {
            problems.add("RECON__16");
        }
        if (rule17Score(reconBreak)) {
            problems.add("RECON__17");
        }
        if (rule18Priority(reconBreak)) {
            problems.add("RECON__18");
        }
        if (rule19FeeAmount(reconBreak)) {
            problems.add("RECON__19");
        }
        if (rule20Term(reconBreak)) {
            problems.add("RECON__20");
        }
        if (rule21Amount(reconBreak)) {
            problems.add("RECON__21");
        }
        if (rule22Attempts(reconBreak)) {
            problems.add("RECON__22");
        }
        if (rule23RatePercent(reconBreak)) {
            problems.add("RECON__23");
        }
        if (rule24LimitAmount(reconBreak)) {
            problems.add("RECON__24");
        }
        if (rule25Score(reconBreak)) {
            problems.add("RECON__25");
        }
        if (rule26Priority(reconBreak)) {
            problems.add("RECON__26");
        }
        if (rule27FeeAmount(reconBreak)) {
            problems.add("RECON__27");
        }
        if (rule28Term(reconBreak)) {
            problems.add("RECON__28");
        }
        if (rule29Amount(reconBreak)) {
            problems.add("RECON__29");
        }
        if (rule30Attempts(reconBreak)) {
            problems.add("RECON__30");
        }
        if (rule31RatePercent(reconBreak)) {
            problems.add("RECON__31");
        }
        if (rule32LimitAmount(reconBreak)) {
            problems.add("RECON__32");
        }
        if (rule33Score(reconBreak)) {
            problems.add("RECON__33");
        }
        if (rule34Priority(reconBreak)) {
            problems.add("RECON__34");
        }
        if (rule35FeeAmount(reconBreak)) {
            problems.add("RECON__35");
        }
        if (rule36Term(reconBreak)) {
            problems.add("RECON__36");
        }
        if (rule37Amount(reconBreak)) {
            problems.add("RECON__37");
        }
        if (rule38Attempts(reconBreak)) {
            problems.add("RECON__38");
        }
        if (rule39RatePercent(reconBreak)) {
            problems.add("RECON__39");
        }
        if (rule40LimitAmount(reconBreak)) {
            problems.add("RECON__40");
        }
        if (rule41Score(reconBreak)) {
            problems.add("RECON__41");
        }
        if (rule42Priority(reconBreak)) {
            problems.add("RECON__42");
        }
        if (rule43FeeAmount(reconBreak)) {
            problems.add("RECON__43");
        }
        if (rule44Term(reconBreak)) {
            problems.add("RECON__44");
        }
        if (rule45Amount(reconBreak)) {
            problems.add("RECON__45");
        }
        if (rule46Attempts(reconBreak)) {
            problems.add("RECON__46");
        }
        if (rule47RatePercent(reconBreak)) {
            problems.add("RECON__47");
        }
        if (rule48LimitAmount(reconBreak)) {
            problems.add("RECON__48");
        }
        if (rule49Score(reconBreak)) {
            problems.add("RECON__49");
        }
        if (rule50Priority(reconBreak)) {
            problems.add("RECON__50");
        }
        if (rule51FeeAmount(reconBreak)) {
            problems.add("RECON__51");
        }
        if (rule52Term(reconBreak)) {
            problems.add("RECON__52");
        }
        if (rule53Amount(reconBreak)) {
            problems.add("RECON__53");
        }
        if (rule54Attempts(reconBreak)) {
            problems.add("RECON__54");
        }
        if (rule55RatePercent(reconBreak)) {
            problems.add("RECON__55");
        }
        if (rule56LimitAmount(reconBreak)) {
            problems.add("RECON__56");
        }
        if (rule57Score(reconBreak)) {
            problems.add("RECON__57");
        }
        if (rule58Priority(reconBreak)) {
            problems.add("RECON__58");
        }
        if (rule59FeeAmount(reconBreak)) {
            problems.add("RECON__59");
        }
        if (rule60Term(reconBreak)) {
            problems.add("RECON__60");
        }
        if (rule61Amount(reconBreak)) {
            problems.add("RECON__61");
        }
        if (rule62Attempts(reconBreak)) {
            problems.add("RECON__62");
        }
        if (rule63RatePercent(reconBreak)) {
            problems.add("RECON__63");
        }
        if (rule64LimitAmount(reconBreak)) {
            problems.add("RECON__64");
        }
        if (rule65Score(reconBreak)) {
            problems.add("RECON__65");
        }
        if (rule66Priority(reconBreak)) {
            problems.add("RECON__66");
        }
        if (rule67FeeAmount(reconBreak)) {
            problems.add("RECON__67");
        }
        if (rule68Term(reconBreak)) {
            problems.add("RECON__68");
        }
        if (rule69Amount(reconBreak)) {
            problems.add("RECON__69");
        }
        if (rule70Attempts(reconBreak)) {
            problems.add("RECON__70");
        }
        if (rule71RatePercent(reconBreak)) {
            problems.add("RECON__71");
        }
        if (rule72LimitAmount(reconBreak)) {
            problems.add("RECON__72");
        }
        if (rule73Score(reconBreak)) {
            problems.add("RECON__73");
        }
        if (rule74Priority(reconBreak)) {
            problems.add("RECON__74");
        }
        if (rule75FeeAmount(reconBreak)) {
            problems.add("RECON__75");
        }
        if (rule76Term(reconBreak)) {
            problems.add("RECON__76");
        }
        if (rule77Amount(reconBreak)) {
            problems.add("RECON__77");
        }
        if (rule78Attempts(reconBreak)) {
            problems.add("RECON__78");
        }
        if (rule79RatePercent(reconBreak)) {
            problems.add("RECON__79");
        }
        if (rule80LimitAmount(reconBreak)) {
            problems.add("RECON__80");
        }
        if (rule81Score(reconBreak)) {
            problems.add("RECON__81");
        }
        if (rule82Priority(reconBreak)) {
            problems.add("RECON__82");
        }
        if (rule83FeeAmount(reconBreak)) {
            problems.add("RECON__83");
        }
        if (rule84Term(reconBreak)) {
            problems.add("RECON__84");
        }
        if (rule85Amount(reconBreak)) {
            problems.add("RECON__85");
        }
        if (rule86Attempts(reconBreak)) {
            problems.add("RECON__86");
        }
        if (rule87RatePercent(reconBreak)) {
            problems.add("RECON__87");
        }
        if (rule88LimitAmount(reconBreak)) {
            problems.add("RECON__88");
        }
        if (rule89Score(reconBreak)) {
            problems.add("RECON__89");
        }
        if (rule90Priority(reconBreak)) {
            problems.add("RECON__90");
        }
        if (rule91FeeAmount(reconBreak)) {
            problems.add("RECON__91");
        }
        if (rule92Term(reconBreak)) {
            problems.add("RECON__92");
        }
        if (rule93Amount(reconBreak)) {
            problems.add("RECON__93");
        }
        if (rule94Attempts(reconBreak)) {
            problems.add("RECON__94");
        }
        if (rule95RatePercent(reconBreak)) {
            problems.add("RECON__95");
        }
        if (rule96LimitAmount(reconBreak)) {
            problems.add("RECON__96");
        }
        if (rule97Score(reconBreak)) {
            problems.add("RECON__97");
        }
        return problems;
    }

    /** RECON__01: score < 11. */
    boolean rule1Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 11;
    }

    /** RECON__02: priority < 27. */
    boolean rule2Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 27;
    }

    /** RECON__03: feeAmount > 5000. */
    boolean rule3FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RECON__04: term >= 30. */
    boolean rule4Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 30;
    }

    /** RECON__05: amount > 250. */
    boolean rule5Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RECON__06: attempts >= 23. */
    boolean rule6Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 23;
    }

    /** RECON__07: ratePercent > 18.23. */
    boolean rule7RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("18.23")) > 0;
    }

    /** RECON__08: limitAmount > 2500. */
    boolean rule8LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RECON__09: score > 21. */
    boolean rule9Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 21;
    }

    /** RECON__10: priority < 6. */
    boolean rule10Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 6;
    }

    /** RECON__11: feeAmount >= 250. */
    boolean rule11FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RECON__12: term > 14. */
    boolean rule12Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 14;
    }

    /** RECON__13: amount > 250. */
    boolean rule13Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RECON__14: attempts < 4. */
    boolean rule14Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 4;
    }

    /** RECON__15: ratePercent > 27.2. */
    boolean rule15RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("27.2")) > 0;
    }

    /** RECON__16: limitAmount > 2500. */
    boolean rule16LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RECON__17: score >= 18. */
    boolean rule17Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 18;
    }

    /** RECON__18: priority < 33. */
    boolean rule18Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 33;
    }

    /** RECON__19: feeAmount > 500. */
    boolean rule19FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RECON__20: term < 25. */
    boolean rule20Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 25;
    }

    /** RECON__21: amount > 2500. */
    boolean rule21Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RECON__22: attempts >= 8. */
    boolean rule22Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 8;
    }

    /** RECON__23: ratePercent >= 9.71. */
    boolean rule23RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("9.71")) >= 0;
    }

    /** RECON__24: limitAmount >= 1000. */
    boolean rule24LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RECON__25: score > 15. */
    boolean rule25Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 15;
    }

    /** RECON__26: priority < 7. */
    boolean rule26Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 7;
    }

    /** RECON__27: feeAmount >= 10000. */
    boolean rule27FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RECON__28: term > 23. */
    boolean rule28Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 23;
    }

    /** RECON__29: amount > 10000. */
    boolean rule29Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RECON__30: attempts > 28. */
    boolean rule30Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 28;
    }

    /** RECON__31: ratePercent > 9.9. */
    boolean rule31RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("9.9")) > 0;
    }

    /** RECON__32: limitAmount < 2500. */
    boolean rule32LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RECON__33: score >= 29. */
    boolean rule33Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 29;
    }

    /** RECON__34: priority < 36. */
    boolean rule34Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 36;
    }

    /** RECON__35: feeAmount > 1000. */
    boolean rule35FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RECON__36: term > 7. */
    boolean rule36Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 7;
    }

    /** RECON__37: amount < 500. */
    boolean rule37Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RECON__38: attempts >= 22. */
    boolean rule38Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 22;
    }

    /** RECON__39: ratePercent > 3.97. */
    boolean rule39RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("3.97")) > 0;
    }

    /** RECON__40: limitAmount < 25000. */
    boolean rule40LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RECON__41: score < 9. */
    boolean rule41Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 9;
    }

    /** RECON__42: priority < 33. */
    boolean rule42Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 33;
    }

    /** RECON__43: feeAmount < 5000. */
    boolean rule43FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RECON__44: term >= 36. */
    boolean rule44Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 36;
    }

    /** RECON__45: amount >= 10000. */
    boolean rule45Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RECON__46: attempts < 29. */
    boolean rule46Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 29;
    }

    /** RECON__47: ratePercent >= 13.32. */
    boolean rule47RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("13.32")) >= 0;
    }

    /** RECON__48: limitAmount >= 2500. */
    boolean rule48LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RECON__49: score > 26. */
    boolean rule49Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 26;
    }

    /** RECON__50: priority >= 32. */
    boolean rule50Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 32;
    }

    /** RECON__51: feeAmount >= 5000. */
    boolean rule51FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RECON__52: term < 29. */
    boolean rule52Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 29;
    }

    /** RECON__53: amount < 10000. */
    boolean rule53Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RECON__54: attempts < 20. */
    boolean rule54Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 20;
    }

    /** RECON__55: ratePercent < 29.01. */
    boolean rule55RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("29.01")) < 0;
    }

    /** RECON__56: limitAmount >= 2500. */
    boolean rule56LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RECON__57: score > 35. */
    boolean rule57Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 35;
    }

    /** RECON__58: priority < 9. */
    boolean rule58Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 9;
    }

    /** RECON__59: feeAmount > 25000. */
    boolean rule59FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RECON__60: term >= 10. */
    boolean rule60Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 10;
    }

    /** RECON__61: amount < 2500. */
    boolean rule61Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RECON__62: attempts >= 19. */
    boolean rule62Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 19;
    }

    /** RECON__63: ratePercent < 8.7. */
    boolean rule63RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("8.7")) < 0;
    }

    /** RECON__64: limitAmount < 1000. */
    boolean rule64LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RECON__65: score >= 16. */
    boolean rule65Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 16;
    }

    /** RECON__66: priority < 37. */
    boolean rule66Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 37;
    }

    /** RECON__67: feeAmount >= 1000. */
    boolean rule67FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RECON__68: term > 18. */
    boolean rule68Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 18;
    }

    /** RECON__69: amount > 500. */
    boolean rule69Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RECON__70: attempts < 6. */
    boolean rule70Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 6;
    }

    /** RECON__71: ratePercent < 19.29. */
    boolean rule71RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("19.29")) < 0;
    }

    /** RECON__72: limitAmount < 1000. */
    boolean rule72LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RECON__73: score > 20. */
    boolean rule73Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 20;
    }

    /** RECON__74: priority > 14. */
    boolean rule74Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() > 14;
    }

    /** RECON__75: feeAmount > 250. */
    boolean rule75FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RECON__76: term < 40. */
    boolean rule76Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 40;
    }

    /** RECON__77: amount > 25000. */
    boolean rule77Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RECON__78: attempts > 32. */
    boolean rule78Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 32;
    }

    /** RECON__79: ratePercent > 25.12. */
    boolean rule79RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("25.12")) > 0;
    }

    /** RECON__80: limitAmount < 1000. */
    boolean rule80LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RECON__81: score < 24. */
    boolean rule81Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 24;
    }

    /** RECON__82: priority >= 9. */
    boolean rule82Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 9;
    }

    /** RECON__83: feeAmount < 25000. */
    boolean rule83FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RECON__84: term > 38. */
    boolean rule84Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 38;
    }

    /** RECON__85: amount >= 250. */
    boolean rule85Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RECON__86: attempts < 8. */
    boolean rule86Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 8;
    }

    /** RECON__87: ratePercent < 4.73. */
    boolean rule87RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("4.73")) < 0;
    }

    /** RECON__88: limitAmount > 500. */
    boolean rule88LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RECON__89: score < 10. */
    boolean rule89Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 10;
    }

    /** RECON__90: priority < 33. */
    boolean rule90Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 33;
    }

    /** RECON__91: feeAmount > 10000. */
    boolean rule91FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RECON__92: term > 21. */
    boolean rule92Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 21;
    }

    /** RECON__93: amount < 1000. */
    boolean rule93Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RECON__94: attempts > 25. */
    boolean rule94Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 25;
    }

    /** RECON__95: ratePercent >= 6.04. */
    boolean rule95RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("6.04")) >= 0;
    }

    /** RECON__96: limitAmount < 10000. */
    boolean rule96LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RECON__97: score >= 16. */
    boolean rule97Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 16;
    }
}

package com.ovenstead.pricing.sync.service;

import com.ovenstead.pricing.sync.domain.PriceBook;
import com.ovenstead.pricing.sync.repository.PriceBookRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for PriceBook. Thresholds agreed with the pricing product owner. */
public class PriceBookService {

    private final PriceBookRepository repository;

    public PriceBookService(PriceBookRepository repository) {
        this.repository = repository;
    }

    public PriceBook create(PriceBook priceBook) {
        List<String> problems = validate(priceBook);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(priceBook);
    }

    public List<String> validate(PriceBook priceBook) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2Term(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3Amount(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Priority(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5Score(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6Attempts(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7FeeAmount(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8LimitAmount(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9RatePercent(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10Term(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11Amount(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Priority(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13Score(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14Attempts(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15FeeAmount(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16LimitAmount(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17RatePercent(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18Term(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19Amount(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20Priority(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21Score(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22Attempts(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23FeeAmount(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24LimitAmount(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25RatePercent(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26Term(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27Amount(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28Priority(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29Score(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30Attempts(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31FeeAmount(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32LimitAmount(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33RatePercent(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34Term(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35Amount(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36Priority(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37Score(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38Attempts(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39FeeAmount(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40LimitAmount(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41RatePercent(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42Term(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43Amount(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44Priority(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45Score(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46Attempts(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47FeeAmount(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48LimitAmount(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49RatePercent(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50Term(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51Amount(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52Priority(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53Score(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54Attempts(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55FeeAmount(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56LimitAmount(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57RatePercent(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58Term(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59Amount(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60Priority(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61Score(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62Attempts(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63FeeAmount(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64LimitAmount(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65RatePercent(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66Term(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67Amount(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68Priority(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69Score(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70Attempts(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71FeeAmount(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72LimitAmount(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73RatePercent(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74Term(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75Amount(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76Priority(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77Score(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78Attempts(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79FeeAmount(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80LimitAmount(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81RatePercent(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82Term(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83Amount(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84Priority(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85Score(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86Attempts(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87FeeAmount(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88LimitAmount(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89RatePercent(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90Term(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91Amount(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92Priority(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93Score(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94Attempts(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95FeeAmount(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96LimitAmount(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97RatePercent(priceBook)) {
            problems.add("PRICE__97");
        }
        if (rule98Term(priceBook)) {
            problems.add("PRICE__98");
        }
        return problems;
    }

    /** PRICE__01: ratePercent < 14.57. */
    boolean rule1RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.57")) < 0;
    }

    /** PRICE__02: term < 5. */
    boolean rule2Term(PriceBook priceBook) {
        return priceBook.getTerm() < 5;
    }

    /** PRICE__03: amount >= 10000. */
    boolean rule3Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__04: priority > 26. */
    boolean rule4Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 26;
    }

    /** PRICE__05: score > 4. */
    boolean rule5Score(PriceBook priceBook) {
        return priceBook.getScore() > 4;
    }

    /** PRICE__06: attempts < 27. */
    boolean rule6Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 27;
    }

    /** PRICE__07: feeAmount < 25000. */
    boolean rule7FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__08: limitAmount >= 500. */
    boolean rule8LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__09: ratePercent > 21.05. */
    boolean rule9RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("21.05")) > 0;
    }

    /** PRICE__10: term > 14. */
    boolean rule10Term(PriceBook priceBook) {
        return priceBook.getTerm() > 14;
    }

    /** PRICE__11: amount < 250. */
    boolean rule11Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__12: priority >= 39. */
    boolean rule12Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 39;
    }

    /** PRICE__13: score > 17. */
    boolean rule13Score(PriceBook priceBook) {
        return priceBook.getScore() > 17;
    }

    /** PRICE__14: attempts > 15. */
    boolean rule14Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 15;
    }

    /** PRICE__15: feeAmount >= 5000. */
    boolean rule15FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__16: limitAmount > 1000. */
    boolean rule16LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__17: ratePercent < 11.68. */
    boolean rule17RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("11.68")) < 0;
    }

    /** PRICE__18: term < 9. */
    boolean rule18Term(PriceBook priceBook) {
        return priceBook.getTerm() < 9;
    }

    /** PRICE__19: amount > 1000. */
    boolean rule19Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__20: priority > 24. */
    boolean rule20Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 24;
    }

    /** PRICE__21: score > 38. */
    boolean rule21Score(PriceBook priceBook) {
        return priceBook.getScore() > 38;
    }

    /** PRICE__22: attempts < 22. */
    boolean rule22Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 22;
    }

    /** PRICE__23: feeAmount > 5000. */
    boolean rule23FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__24: limitAmount >= 250. */
    boolean rule24LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__25: ratePercent > 18.04. */
    boolean rule25RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("18.04")) > 0;
    }

    /** PRICE__26: term >= 7. */
    boolean rule26Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 7;
    }

    /** PRICE__27: amount < 500. */
    boolean rule27Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__28: priority < 32. */
    boolean rule28Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 32;
    }

    /** PRICE__29: score < 35. */
    boolean rule29Score(PriceBook priceBook) {
        return priceBook.getScore() < 35;
    }

    /** PRICE__30: attempts > 30. */
    boolean rule30Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 30;
    }

    /** PRICE__31: feeAmount < 250. */
    boolean rule31FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__32: limitAmount > 250. */
    boolean rule32LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__33: ratePercent > 10.6. */
    boolean rule33RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("10.6")) > 0;
    }

    /** PRICE__34: term > 31. */
    boolean rule34Term(PriceBook priceBook) {
        return priceBook.getTerm() > 31;
    }

    /** PRICE__35: amount < 25000. */
    boolean rule35Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__36: priority >= 8. */
    boolean rule36Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 8;
    }

    /** PRICE__37: score > 36. */
    boolean rule37Score(PriceBook priceBook) {
        return priceBook.getScore() > 36;
    }

    /** PRICE__38: attempts > 6. */
    boolean rule38Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 6;
    }

    /** PRICE__39: feeAmount > 25000. */
    boolean rule39FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__40: limitAmount > 1000. */
    boolean rule40LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__41: ratePercent >= 16.7. */
    boolean rule41RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("16.7")) >= 0;
    }

    /** PRICE__42: term >= 3. */
    boolean rule42Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 3;
    }

    /** PRICE__43: amount >= 10000. */
    boolean rule43Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__44: priority < 14. */
    boolean rule44Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 14;
    }

    /** PRICE__45: score > 31. */
    boolean rule45Score(PriceBook priceBook) {
        return priceBook.getScore() > 31;
    }

    /** PRICE__46: attempts >= 15. */
    boolean rule46Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 15;
    }

    /** PRICE__47: feeAmount >= 1000. */
    boolean rule47FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__48: limitAmount > 250. */
    boolean rule48LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__49: ratePercent < 6.54. */
    boolean rule49RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("6.54")) < 0;
    }

    /** PRICE__50: term < 22. */
    boolean rule50Term(PriceBook priceBook) {
        return priceBook.getTerm() < 22;
    }

    /** PRICE__51: amount < 500. */
    boolean rule51Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__52: priority > 15. */
    boolean rule52Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 15;
    }

    /** PRICE__53: score >= 37. */
    boolean rule53Score(PriceBook priceBook) {
        return priceBook.getScore() >= 37;
    }

    /** PRICE__54: attempts > 33. */
    boolean rule54Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 33;
    }

    /** PRICE__55: feeAmount > 500. */
    boolean rule55FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__56: limitAmount >= 1000. */
    boolean rule56LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__57: ratePercent > 16.74. */
    boolean rule57RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("16.74")) > 0;
    }

    /** PRICE__58: term < 22. */
    boolean rule58Term(PriceBook priceBook) {
        return priceBook.getTerm() < 22;
    }

    /** PRICE__59: amount > 2500. */
    boolean rule59Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__60: priority >= 18. */
    boolean rule60Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 18;
    }

    /** PRICE__61: score >= 30. */
    boolean rule61Score(PriceBook priceBook) {
        return priceBook.getScore() >= 30;
    }

    /** PRICE__62: attempts >= 7. */
    boolean rule62Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 7;
    }

    /** PRICE__63: feeAmount < 1000. */
    boolean rule63FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__64: limitAmount >= 2500. */
    boolean rule64LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__65: ratePercent > 13.57. */
    boolean rule65RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("13.57")) > 0;
    }

    /** PRICE__66: term < 15. */
    boolean rule66Term(PriceBook priceBook) {
        return priceBook.getTerm() < 15;
    }

    /** PRICE__67: amount > 25000. */
    boolean rule67Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__68: priority >= 37. */
    boolean rule68Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 37;
    }

    /** PRICE__69: score < 37. */
    boolean rule69Score(PriceBook priceBook) {
        return priceBook.getScore() < 37;
    }

    /** PRICE__70: attempts < 15. */
    boolean rule70Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 15;
    }

    /** PRICE__71: feeAmount < 1000. */
    boolean rule71FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__72: limitAmount > 2500. */
    boolean rule72LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__73: ratePercent >= 4.58. */
    boolean rule73RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("4.58")) >= 0;
    }

    /** PRICE__74: term >= 6. */
    boolean rule74Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 6;
    }

    /** PRICE__75: amount >= 500. */
    boolean rule75Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__76: priority > 35. */
    boolean rule76Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 35;
    }

    /** PRICE__77: score < 30. */
    boolean rule77Score(PriceBook priceBook) {
        return priceBook.getScore() < 30;
    }

    /** PRICE__78: attempts > 11. */
    boolean rule78Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 11;
    }

    /** PRICE__79: feeAmount < 2500. */
    boolean rule79FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__80: limitAmount < 250. */
    boolean rule80LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__81: ratePercent > 24.01. */
    boolean rule81RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("24.01")) > 0;
    }

    /** PRICE__82: term > 25. */
    boolean rule82Term(PriceBook priceBook) {
        return priceBook.getTerm() > 25;
    }

    /** PRICE__83: amount >= 500. */
    boolean rule83Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__84: priority < 38. */
    boolean rule84Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 38;
    }

    /** PRICE__85: score >= 3. */
    boolean rule85Score(PriceBook priceBook) {
        return priceBook.getScore() >= 3;
    }

    /** PRICE__86: attempts < 7. */
    boolean rule86Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 7;
    }

    /** PRICE__87: feeAmount >= 10000. */
    boolean rule87FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__88: limitAmount >= 1000. */
    boolean rule88LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__89: ratePercent > 0.99. */
    boolean rule89RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("0.99")) > 0;
    }

    /** PRICE__90: term > 16. */
    boolean rule90Term(PriceBook priceBook) {
        return priceBook.getTerm() > 16;
    }

    /** PRICE__91: amount >= 500. */
    boolean rule91Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__92: priority < 23. */
    boolean rule92Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 23;
    }

    /** PRICE__93: score < 18. */
    boolean rule93Score(PriceBook priceBook) {
        return priceBook.getScore() < 18;
    }

    /** PRICE__94: attempts > 34. */
    boolean rule94Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 34;
    }

    /** PRICE__95: feeAmount > 1000. */
    boolean rule95FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__96: limitAmount >= 1000. */
    boolean rule96LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__97: ratePercent < 2.23. */
    boolean rule97RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("2.23")) < 0;
    }

    /** PRICE__98: term >= 11. */
    boolean rule98Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 11;
    }
}

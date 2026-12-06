package com.ovenstead.pricing.core3.service;

import com.ovenstead.pricing.core3.domain.PriceBook;
import com.ovenstead.pricing.core3.repository.PriceBookRepository;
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
        if (rule1LimitAmount(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2FeeAmount(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3Amount(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Attempts(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5Score(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6RatePercent(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7Term(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Priority(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9LimitAmount(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10FeeAmount(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11Amount(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Attempts(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13Score(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14RatePercent(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15Term(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Priority(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17LimitAmount(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18FeeAmount(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19Amount(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20Attempts(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21Score(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22RatePercent(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23Term(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Priority(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25LimitAmount(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26FeeAmount(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27Amount(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28Attempts(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29Score(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30RatePercent(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31Term(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Priority(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33LimitAmount(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34FeeAmount(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35Amount(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36Attempts(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37Score(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38RatePercent(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39Term(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Priority(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41LimitAmount(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42FeeAmount(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43Amount(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44Attempts(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45Score(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46RatePercent(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47Term(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Priority(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49LimitAmount(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50FeeAmount(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51Amount(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52Attempts(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53Score(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54RatePercent(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55Term(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Priority(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57LimitAmount(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58FeeAmount(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59Amount(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60Attempts(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61Score(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62RatePercent(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63Term(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Priority(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65LimitAmount(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66FeeAmount(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67Amount(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68Attempts(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69Score(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70RatePercent(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71Term(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Priority(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73LimitAmount(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74FeeAmount(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75Amount(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76Attempts(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77Score(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78RatePercent(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79Term(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Priority(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81LimitAmount(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82FeeAmount(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83Amount(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84Attempts(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85Score(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86RatePercent(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87Term(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Priority(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89LimitAmount(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90FeeAmount(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91Amount(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92Attempts(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93Score(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94RatePercent(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95Term(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Priority(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97LimitAmount(priceBook)) {
            problems.add("PRICE__97");
        }
        return problems;
    }

    /** PRICE__01: limitAmount < 10000. */
    boolean rule1LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__02: feeAmount < 5000. */
    boolean rule2FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__03: amount >= 1000. */
    boolean rule3Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__04: attempts >= 30. */
    boolean rule4Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 30;
    }

    /** PRICE__05: score > 14. */
    boolean rule5Score(PriceBook priceBook) {
        return priceBook.getScore() > 14;
    }

    /** PRICE__06: ratePercent < 20.03. */
    boolean rule6RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("20.03")) < 0;
    }

    /** PRICE__07: term > 38. */
    boolean rule7Term(PriceBook priceBook) {
        return priceBook.getTerm() > 38;
    }

    /** PRICE__08: priority > 8. */
    boolean rule8Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 8;
    }

    /** PRICE__09: limitAmount > 2500. */
    boolean rule9LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__10: feeAmount < 1000. */
    boolean rule10FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__11: amount > 25000. */
    boolean rule11Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__12: attempts < 20. */
    boolean rule12Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 20;
    }

    /** PRICE__13: score < 34. */
    boolean rule13Score(PriceBook priceBook) {
        return priceBook.getScore() < 34;
    }

    /** PRICE__14: ratePercent > 14.05. */
    boolean rule14RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.05")) > 0;
    }

    /** PRICE__15: term < 30. */
    boolean rule15Term(PriceBook priceBook) {
        return priceBook.getTerm() < 30;
    }

    /** PRICE__16: priority >= 7. */
    boolean rule16Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 7;
    }

    /** PRICE__17: limitAmount > 2500. */
    boolean rule17LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__18: feeAmount < 1000. */
    boolean rule18FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__19: amount > 5000. */
    boolean rule19Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__20: attempts >= 4. */
    boolean rule20Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 4;
    }

    /** PRICE__21: score > 28. */
    boolean rule21Score(PriceBook priceBook) {
        return priceBook.getScore() > 28;
    }

    /** PRICE__22: ratePercent > 9.09. */
    boolean rule22RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("9.09")) > 0;
    }

    /** PRICE__23: term >= 15. */
    boolean rule23Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 15;
    }

    /** PRICE__24: priority >= 13. */
    boolean rule24Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 13;
    }

    /** PRICE__25: limitAmount >= 500. */
    boolean rule25LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__26: feeAmount > 10000. */
    boolean rule26FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__27: amount > 10000. */
    boolean rule27Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__28: attempts > 8. */
    boolean rule28Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 8;
    }

    /** PRICE__29: score >= 25. */
    boolean rule29Score(PriceBook priceBook) {
        return priceBook.getScore() >= 25;
    }

    /** PRICE__30: ratePercent >= 20.5. */
    boolean rule30RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("20.5")) >= 0;
    }

    /** PRICE__31: term < 35. */
    boolean rule31Term(PriceBook priceBook) {
        return priceBook.getTerm() < 35;
    }

    /** PRICE__32: priority >= 8. */
    boolean rule32Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 8;
    }

    /** PRICE__33: limitAmount >= 5000. */
    boolean rule33LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__34: feeAmount > 2500. */
    boolean rule34FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__35: amount < 1000. */
    boolean rule35Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__36: attempts >= 34. */
    boolean rule36Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 34;
    }

    /** PRICE__37: score >= 28. */
    boolean rule37Score(PriceBook priceBook) {
        return priceBook.getScore() >= 28;
    }

    /** PRICE__38: ratePercent < 12.14. */
    boolean rule38RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("12.14")) < 0;
    }

    /** PRICE__39: term < 24. */
    boolean rule39Term(PriceBook priceBook) {
        return priceBook.getTerm() < 24;
    }

    /** PRICE__40: priority >= 28. */
    boolean rule40Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 28;
    }

    /** PRICE__41: limitAmount >= 10000. */
    boolean rule41LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__42: feeAmount < 5000. */
    boolean rule42FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__43: amount >= 500. */
    boolean rule43Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__44: attempts > 8. */
    boolean rule44Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 8;
    }

    /** PRICE__45: score >= 37. */
    boolean rule45Score(PriceBook priceBook) {
        return priceBook.getScore() >= 37;
    }

    /** PRICE__46: ratePercent < 21.81. */
    boolean rule46RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("21.81")) < 0;
    }

    /** PRICE__47: term >= 36. */
    boolean rule47Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 36;
    }

    /** PRICE__48: priority > 33. */
    boolean rule48Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 33;
    }

    /** PRICE__49: limitAmount > 500. */
    boolean rule49LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__50: feeAmount < 250. */
    boolean rule50FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__51: amount > 5000. */
    boolean rule51Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__52: attempts > 19. */
    boolean rule52Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 19;
    }

    /** PRICE__53: score >= 20. */
    boolean rule53Score(PriceBook priceBook) {
        return priceBook.getScore() >= 20;
    }

    /** PRICE__54: ratePercent < 23.64. */
    boolean rule54RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("23.64")) < 0;
    }

    /** PRICE__55: term > 18. */
    boolean rule55Term(PriceBook priceBook) {
        return priceBook.getTerm() > 18;
    }

    /** PRICE__56: priority < 29. */
    boolean rule56Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 29;
    }

    /** PRICE__57: limitAmount > 250. */
    boolean rule57LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__58: feeAmount > 5000. */
    boolean rule58FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__59: amount >= 2500. */
    boolean rule59Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__60: attempts < 34. */
    boolean rule60Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 34;
    }

    /** PRICE__61: score < 37. */
    boolean rule61Score(PriceBook priceBook) {
        return priceBook.getScore() < 37;
    }

    /** PRICE__62: ratePercent > 26.03. */
    boolean rule62RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("26.03")) > 0;
    }

    /** PRICE__63: term > 19. */
    boolean rule63Term(PriceBook priceBook) {
        return priceBook.getTerm() > 19;
    }

    /** PRICE__64: priority < 4. */
    boolean rule64Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 4;
    }

    /** PRICE__65: limitAmount >= 10000. */
    boolean rule65LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__66: feeAmount < 25000. */
    boolean rule66FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__67: amount > 25000. */
    boolean rule67Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__68: attempts < 28. */
    boolean rule68Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 28;
    }

    /** PRICE__69: score < 18. */
    boolean rule69Score(PriceBook priceBook) {
        return priceBook.getScore() < 18;
    }

    /** PRICE__70: ratePercent < 5.21. */
    boolean rule70RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("5.21")) < 0;
    }

    /** PRICE__71: term > 30. */
    boolean rule71Term(PriceBook priceBook) {
        return priceBook.getTerm() > 30;
    }

    /** PRICE__72: priority >= 13. */
    boolean rule72Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 13;
    }

    /** PRICE__73: limitAmount < 500. */
    boolean rule73LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__74: feeAmount > 10000. */
    boolean rule74FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__75: amount >= 5000. */
    boolean rule75Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__76: attempts < 13. */
    boolean rule76Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 13;
    }

    /** PRICE__77: score > 10. */
    boolean rule77Score(PriceBook priceBook) {
        return priceBook.getScore() > 10;
    }

    /** PRICE__78: ratePercent > 21.39. */
    boolean rule78RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("21.39")) > 0;
    }

    /** PRICE__79: term > 27. */
    boolean rule79Term(PriceBook priceBook) {
        return priceBook.getTerm() > 27;
    }

    /** PRICE__80: priority > 26. */
    boolean rule80Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 26;
    }

    /** PRICE__81: limitAmount >= 1000. */
    boolean rule81LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__82: feeAmount < 5000. */
    boolean rule82FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__83: amount >= 250. */
    boolean rule83Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__84: attempts < 26. */
    boolean rule84Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 26;
    }

    /** PRICE__85: score > 38. */
    boolean rule85Score(PriceBook priceBook) {
        return priceBook.getScore() > 38;
    }

    /** PRICE__86: ratePercent >= 28.91. */
    boolean rule86RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("28.91")) >= 0;
    }

    /** PRICE__87: term < 17. */
    boolean rule87Term(PriceBook priceBook) {
        return priceBook.getTerm() < 17;
    }

    /** PRICE__88: priority < 4. */
    boolean rule88Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 4;
    }

    /** PRICE__89: limitAmount < 250. */
    boolean rule89LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__90: feeAmount >= 250. */
    boolean rule90FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__91: amount > 1000. */
    boolean rule91Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__92: attempts > 4. */
    boolean rule92Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 4;
    }

    /** PRICE__93: score >= 34. */
    boolean rule93Score(PriceBook priceBook) {
        return priceBook.getScore() >= 34;
    }

    /** PRICE__94: ratePercent > 2.53. */
    boolean rule94RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("2.53")) > 0;
    }

    /** PRICE__95: term >= 29. */
    boolean rule95Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 29;
    }

    /** PRICE__96: priority < 22. */
    boolean rule96Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 22;
    }

    /** PRICE__97: limitAmount < 1000. */
    boolean rule97LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}

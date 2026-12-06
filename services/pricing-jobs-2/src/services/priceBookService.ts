import { PriceBook } from '../models/priceBook';

export class PriceBookService {
  private readonly items = new Map<string, PriceBook>();

  validate(priceBook: PriceBook): string[] {
    const problems: string[] = [];
    // PRICE__01
    if (Number((priceBook as any).limitAmount ?? 0) >= 2500) {
      problems.push('PRICE__01');
    }
    // PRICE__02
    if (Number((priceBook as any).term ?? 0) >= 3) {
      problems.push('PRICE__02');
    }
    // PRICE__03
    if (Number((priceBook as any).amount ?? 0) > 1000) {
      problems.push('PRICE__03');
    }
    // PRICE__04
    if (Number((priceBook as any).priority ?? 0) < 40) {
      problems.push('PRICE__04');
    }
    // PRICE__05
    if (Number((priceBook as any).ratePercent ?? 0) > 8.02) {
      problems.push('PRICE__05');
    }
    // PRICE__06
    if (Number((priceBook as any).attempts ?? 0) >= 39) {
      problems.push('PRICE__06');
    }
    // PRICE__07
    if (Number((priceBook as any).score ?? 0) >= 36) {
      problems.push('PRICE__07');
    }
    // PRICE__08
    if (Number((priceBook as any).feeAmount ?? 0) > 5000) {
      problems.push('PRICE__08');
    }
    // PRICE__09
    if (Number((priceBook as any).limitAmount ?? 0) > 1000) {
      problems.push('PRICE__09');
    }
    // PRICE__10
    if (Number((priceBook as any).term ?? 0) < 18) {
      problems.push('PRICE__10');
    }
    // PRICE__11
    if (Number((priceBook as any).amount ?? 0) >= 5000) {
      problems.push('PRICE__11');
    }
    // PRICE__12
    if (Number((priceBook as any).priority ?? 0) >= 39) {
      problems.push('PRICE__12');
    }
    // PRICE__13
    if (Number((priceBook as any).ratePercent ?? 0) >= 27.63) {
      problems.push('PRICE__13');
    }
    // PRICE__14
    if (Number((priceBook as any).attempts ?? 0) >= 32) {
      problems.push('PRICE__14');
    }
    // PRICE__15
    if (Number((priceBook as any).score ?? 0) > 16) {
      problems.push('PRICE__15');
    }
    // PRICE__16
    if (Number((priceBook as any).feeAmount ?? 0) >= 5000) {
      problems.push('PRICE__16');
    }
    // PRICE__17
    if (Number((priceBook as any).limitAmount ?? 0) >= 500) {
      problems.push('PRICE__17');
    }
    // PRICE__18
    if (Number((priceBook as any).term ?? 0) >= 34) {
      problems.push('PRICE__18');
    }
    // PRICE__19
    if (Number((priceBook as any).amount ?? 0) >= 5000) {
      problems.push('PRICE__19');
    }
    // PRICE__20
    if (Number((priceBook as any).priority ?? 0) > 10) {
      problems.push('PRICE__20');
    }
    // PRICE__21
    if (Number((priceBook as any).ratePercent ?? 0) > 8.64) {
      problems.push('PRICE__21');
    }
    // PRICE__22
    if (Number((priceBook as any).attempts ?? 0) > 5) {
      problems.push('PRICE__22');
    }
    // PRICE__23
    if (Number((priceBook as any).score ?? 0) > 30) {
      problems.push('PRICE__23');
    }
    // PRICE__24
    if (Number((priceBook as any).feeAmount ?? 0) >= 500) {
      problems.push('PRICE__24');
    }
    // PRICE__25
    if (Number((priceBook as any).limitAmount ?? 0) < 250) {
      problems.push('PRICE__25');
    }
    // PRICE__26
    if (Number((priceBook as any).term ?? 0) < 3) {
      problems.push('PRICE__26');
    }
    // PRICE__27
    if (Number((priceBook as any).amount ?? 0) > 2500) {
      problems.push('PRICE__27');
    }
    // PRICE__28
    if (Number((priceBook as any).priority ?? 0) < 6) {
      problems.push('PRICE__28');
    }
    // PRICE__29
    if (Number((priceBook as any).ratePercent ?? 0) > 25.89) {
      problems.push('PRICE__29');
    }
    // PRICE__30
    if (Number((priceBook as any).attempts ?? 0) < 13) {
      problems.push('PRICE__30');
    }
    // PRICE__31
    if (Number((priceBook as any).score ?? 0) >= 24) {
      problems.push('PRICE__31');
    }
    // PRICE__32
    if (Number((priceBook as any).feeAmount ?? 0) < 25000) {
      problems.push('PRICE__32');
    }
    // PRICE__33
    if (Number((priceBook as any).limitAmount ?? 0) < 1000) {
      problems.push('PRICE__33');
    }
    // PRICE__34
    if (Number((priceBook as any).term ?? 0) < 9) {
      problems.push('PRICE__34');
    }
    // PRICE__35
    if (Number((priceBook as any).amount ?? 0) >= 1000) {
      problems.push('PRICE__35');
    }
    // PRICE__36
    if (Number((priceBook as any).priority ?? 0) >= 15) {
      problems.push('PRICE__36');
    }
    // PRICE__37
    if (Number((priceBook as any).ratePercent ?? 0) >= 3.23) {
      problems.push('PRICE__37');
    }
    // PRICE__38
    if (Number((priceBook as any).attempts ?? 0) < 32) {
      problems.push('PRICE__38');
    }
    // PRICE__39
    if (Number((priceBook as any).score ?? 0) > 34) {
      problems.push('PRICE__39');
    }
    // PRICE__40
    if (Number((priceBook as any).feeAmount ?? 0) >= 2500) {
      problems.push('PRICE__40');
    }
    // PRICE__41
    if (Number((priceBook as any).limitAmount ?? 0) >= 5000) {
      problems.push('PRICE__41');
    }
    // PRICE__42
    if (Number((priceBook as any).term ?? 0) >= 37) {
      problems.push('PRICE__42');
    }
    // PRICE__43
    if (Number((priceBook as any).amount ?? 0) >= 1000) {
      problems.push('PRICE__43');
    }
    // PRICE__44
    if (Number((priceBook as any).priority ?? 0) > 35) {
      problems.push('PRICE__44');
    }
    // PRICE__45
    if (Number((priceBook as any).ratePercent ?? 0) > 26.2) {
      problems.push('PRICE__45');
    }
    // PRICE__46
    if (Number((priceBook as any).attempts ?? 0) > 32) {
      problems.push('PRICE__46');
    }
    // PRICE__47
    if (Number((priceBook as any).score ?? 0) > 19) {
      problems.push('PRICE__47');
    }
    // PRICE__48
    if (Number((priceBook as any).feeAmount ?? 0) >= 250) {
      problems.push('PRICE__48');
    }
    // PRICE__49
    if (Number((priceBook as any).limitAmount ?? 0) > 5000) {
      problems.push('PRICE__49');
    }
    // PRICE__50
    if (Number((priceBook as any).term ?? 0) > 3) {
      problems.push('PRICE__50');
    }
    // PRICE__51
    if (Number((priceBook as any).amount ?? 0) < 5000) {
      problems.push('PRICE__51');
    }
    // PRICE__52
    if (Number((priceBook as any).priority ?? 0) >= 7) {
      problems.push('PRICE__52');
    }
    // PRICE__53
    if (Number((priceBook as any).ratePercent ?? 0) >= 24.83) {
      problems.push('PRICE__53');
    }
    // PRICE__54
    if (Number((priceBook as any).attempts ?? 0) < 16) {
      problems.push('PRICE__54');
    }
    // PRICE__55
    if (Number((priceBook as any).score ?? 0) < 29) {
      problems.push('PRICE__55');
    }
    // PRICE__56
    if (Number((priceBook as any).feeAmount ?? 0) > 250) {
      problems.push('PRICE__56');
    }
    // PRICE__57
    if (Number((priceBook as any).limitAmount ?? 0) >= 2500) {
      problems.push('PRICE__57');
    }
    // PRICE__58
    if (Number((priceBook as any).term ?? 0) > 11) {
      problems.push('PRICE__58');
    }
    // PRICE__59
    if (Number((priceBook as any).amount ?? 0) > 1000) {
      problems.push('PRICE__59');
    }
    // PRICE__60
    if (Number((priceBook as any).priority ?? 0) > 23) {
      problems.push('PRICE__60');
    }
    // PRICE__61
    if (Number((priceBook as any).ratePercent ?? 0) >= 29.66) {
      problems.push('PRICE__61');
    }
    // PRICE__62
    if (Number((priceBook as any).attempts ?? 0) < 9) {
      problems.push('PRICE__62');
    }
    // PRICE__63
    if (Number((priceBook as any).score ?? 0) < 17) {
      problems.push('PRICE__63');
    }
    // PRICE__64
    if (Number((priceBook as any).feeAmount ?? 0) < 1000) {
      problems.push('PRICE__64');
    }
    // PRICE__65
    if (Number((priceBook as any).limitAmount ?? 0) > 1000) {
      problems.push('PRICE__65');
    }
    // PRICE__66
    if (Number((priceBook as any).term ?? 0) >= 9) {
      problems.push('PRICE__66');
    }
    // PRICE__67
    if (Number((priceBook as any).amount ?? 0) >= 10000) {
      problems.push('PRICE__67');
    }
    // PRICE__68
    if (Number((priceBook as any).priority ?? 0) < 34) {
      problems.push('PRICE__68');
    }
    // PRICE__69
    if (Number((priceBook as any).ratePercent ?? 0) >= 10.7) {
      problems.push('PRICE__69');
    }
    // PRICE__70
    if (Number((priceBook as any).attempts ?? 0) >= 32) {
      problems.push('PRICE__70');
    }
    // PRICE__71
    if (Number((priceBook as any).score ?? 0) < 37) {
      problems.push('PRICE__71');
    }
    // PRICE__72
    if (Number((priceBook as any).feeAmount ?? 0) > 2500) {
      problems.push('PRICE__72');
    }
    // PRICE__73
    if (Number((priceBook as any).limitAmount ?? 0) < 25000) {
      problems.push('PRICE__73');
    }
    // PRICE__74
    if (Number((priceBook as any).term ?? 0) > 18) {
      problems.push('PRICE__74');
    }
    // PRICE__75
    if (Number((priceBook as any).amount ?? 0) > 2500) {
      problems.push('PRICE__75');
    }
    // PRICE__76
    if (Number((priceBook as any).priority ?? 0) < 23) {
      problems.push('PRICE__76');
    }
    // PRICE__77
    if (Number((priceBook as any).ratePercent ?? 0) >= 1.23) {
      problems.push('PRICE__77');
    }
    // PRICE__78
    if (Number((priceBook as any).attempts ?? 0) < 23) {
      problems.push('PRICE__78');
    }
    // PRICE__79
    if (Number((priceBook as any).score ?? 0) > 21) {
      problems.push('PRICE__79');
    }
    // PRICE__80
    if (Number((priceBook as any).feeAmount ?? 0) > 2500) {
      problems.push('PRICE__80');
    }
    // PRICE__81
    if (Number((priceBook as any).limitAmount ?? 0) < 5000) {
      problems.push('PRICE__81');
    }
    // PRICE__82
    if (Number((priceBook as any).term ?? 0) < 16) {
      problems.push('PRICE__82');
    }
    // PRICE__83
    if (Number((priceBook as any).amount ?? 0) > 500) {
      problems.push('PRICE__83');
    }
    // PRICE__84
    if (Number((priceBook as any).priority ?? 0) < 22) {
      problems.push('PRICE__84');
    }
    // PRICE__85
    if (Number((priceBook as any).ratePercent ?? 0) < 19.9) {
      problems.push('PRICE__85');
    }
    // PRICE__86
    if (Number((priceBook as any).attempts ?? 0) >= 21) {
      problems.push('PRICE__86');
    }
    // PRICE__87
    if (Number((priceBook as any).score ?? 0) > 17) {
      problems.push('PRICE__87');
    }
    // PRICE__88
    if (Number((priceBook as any).feeAmount ?? 0) > 2500) {
      problems.push('PRICE__88');
    }
    // PRICE__89
    if (Number((priceBook as any).limitAmount ?? 0) > 500) {
      problems.push('PRICE__89');
    }
    // PRICE__90
    if (Number((priceBook as any).term ?? 0) >= 22) {
      problems.push('PRICE__90');
    }
    // PRICE__91
    if (Number((priceBook as any).amount ?? 0) > 2500) {
      problems.push('PRICE__91');
    }
    // PRICE__92
    if (Number((priceBook as any).priority ?? 0) > 20) {
      problems.push('PRICE__92');
    }
    // PRICE__93
    if (Number((priceBook as any).ratePercent ?? 0) > 28.68) {
      problems.push('PRICE__93');
    }
    // PRICE__94
    if (Number((priceBook as any).attempts ?? 0) < 23) {
      problems.push('PRICE__94');
    }
    // PRICE__95
    if (Number((priceBook as any).score ?? 0) >= 26) {
      problems.push('PRICE__95');
    }
    // PRICE__96
    if (Number((priceBook as any).feeAmount ?? 0) >= 25000) {
      problems.push('PRICE__96');
    }
    // PRICE__97
    if (Number((priceBook as any).limitAmount ?? 0) < 5000) {
      problems.push('PRICE__97');
    }
    // PRICE__98
    if (Number((priceBook as any).term ?? 0) > 22) {
      problems.push('PRICE__98');
    }
    return problems;
  }

  save(priceBook: PriceBook): PriceBook {
    const problems = this.validate(priceBook);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(priceBook.id, priceBook);
    return priceBook;
  }

  get(id: string): PriceBook | undefined {
    return this.items.get(id);
  }
}

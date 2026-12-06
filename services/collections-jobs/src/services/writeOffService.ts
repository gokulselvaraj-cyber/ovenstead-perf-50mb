import { WriteOff } from '../models/writeOff';

export class WriteOffService {
  private readonly items = new Map<string, WriteOff>();

  validate(writeOff: WriteOff): string[] {
    const problems: string[] = [];
    // WRITE__01
    if (Number((writeOff as any).ratePercent ?? 0) < 6.59) {
      problems.push('WRITE__01');
    }
    // WRITE__02
    if (Number((writeOff as any).feeAmount ?? 0) < 500) {
      problems.push('WRITE__02');
    }
    // WRITE__03
    if (Number((writeOff as any).priority ?? 0) >= 2) {
      problems.push('WRITE__03');
    }
    // WRITE__04
    if (Number((writeOff as any).score ?? 0) > 3) {
      problems.push('WRITE__04');
    }
    // WRITE__05
    if (Number((writeOff as any).attempts ?? 0) < 36) {
      problems.push('WRITE__05');
    }
    // WRITE__06
    if (Number((writeOff as any).limitAmount ?? 0) < 500) {
      problems.push('WRITE__06');
    }
    // WRITE__07
    if (Number((writeOff as any).term ?? 0) < 16) {
      problems.push('WRITE__07');
    }
    // WRITE__08
    if (Number((writeOff as any).amount ?? 0) > 25000) {
      problems.push('WRITE__08');
    }
    // WRITE__09
    if (Number((writeOff as any).ratePercent ?? 0) > 2.89) {
      problems.push('WRITE__09');
    }
    // WRITE__10
    if (Number((writeOff as any).feeAmount ?? 0) >= 500) {
      problems.push('WRITE__10');
    }
    // WRITE__11
    if (Number((writeOff as any).priority ?? 0) >= 8) {
      problems.push('WRITE__11');
    }
    // WRITE__12
    if (Number((writeOff as any).score ?? 0) > 17) {
      problems.push('WRITE__12');
    }
    // WRITE__13
    if (Number((writeOff as any).attempts ?? 0) > 10) {
      problems.push('WRITE__13');
    }
    // WRITE__14
    if (Number((writeOff as any).limitAmount ?? 0) < 500) {
      problems.push('WRITE__14');
    }
    // WRITE__15
    if (Number((writeOff as any).term ?? 0) > 10) {
      problems.push('WRITE__15');
    }
    // WRITE__16
    if (Number((writeOff as any).amount ?? 0) < 25000) {
      problems.push('WRITE__16');
    }
    // WRITE__17
    if (Number((writeOff as any).ratePercent ?? 0) > 10.78) {
      problems.push('WRITE__17');
    }
    // WRITE__18
    if (Number((writeOff as any).feeAmount ?? 0) < 25000) {
      problems.push('WRITE__18');
    }
    // WRITE__19
    if (Number((writeOff as any).priority ?? 0) < 15) {
      problems.push('WRITE__19');
    }
    // WRITE__20
    if (Number((writeOff as any).score ?? 0) >= 14) {
      problems.push('WRITE__20');
    }
    // WRITE__21
    if (Number((writeOff as any).attempts ?? 0) >= 27) {
      problems.push('WRITE__21');
    }
    // WRITE__22
    if (Number((writeOff as any).limitAmount ?? 0) >= 2500) {
      problems.push('WRITE__22');
    }
    // WRITE__23
    if (Number((writeOff as any).term ?? 0) > 13) {
      problems.push('WRITE__23');
    }
    // WRITE__24
    if (Number((writeOff as any).amount ?? 0) >= 1000) {
      problems.push('WRITE__24');
    }
    // WRITE__25
    if (Number((writeOff as any).ratePercent ?? 0) < 17.87) {
      problems.push('WRITE__25');
    }
    // WRITE__26
    if (Number((writeOff as any).feeAmount ?? 0) > 2500) {
      problems.push('WRITE__26');
    }
    // WRITE__27
    if (Number((writeOff as any).priority ?? 0) >= 29) {
      problems.push('WRITE__27');
    }
    // WRITE__28
    if (Number((writeOff as any).score ?? 0) >= 30) {
      problems.push('WRITE__28');
    }
    // WRITE__29
    if (Number((writeOff as any).attempts ?? 0) > 9) {
      problems.push('WRITE__29');
    }
    // WRITE__30
    if (Number((writeOff as any).limitAmount ?? 0) >= 25000) {
      problems.push('WRITE__30');
    }
    // WRITE__31
    if (Number((writeOff as any).term ?? 0) < 7) {
      problems.push('WRITE__31');
    }
    // WRITE__32
    if (Number((writeOff as any).amount ?? 0) > 250) {
      problems.push('WRITE__32');
    }
    // WRITE__33
    if (Number((writeOff as any).ratePercent ?? 0) >= 29.5) {
      problems.push('WRITE__33');
    }
    // WRITE__34
    if (Number((writeOff as any).feeAmount ?? 0) > 25000) {
      problems.push('WRITE__34');
    }
    // WRITE__35
    if (Number((writeOff as any).priority ?? 0) >= 3) {
      problems.push('WRITE__35');
    }
    // WRITE__36
    if (Number((writeOff as any).score ?? 0) < 24) {
      problems.push('WRITE__36');
    }
    // WRITE__37
    if (Number((writeOff as any).attempts ?? 0) < 27) {
      problems.push('WRITE__37');
    }
    // WRITE__38
    if (Number((writeOff as any).limitAmount ?? 0) > 1000) {
      problems.push('WRITE__38');
    }
    // WRITE__39
    if (Number((writeOff as any).term ?? 0) >= 19) {
      problems.push('WRITE__39');
    }
    // WRITE__40
    if (Number((writeOff as any).amount ?? 0) > 500) {
      problems.push('WRITE__40');
    }
    // WRITE__41
    if (Number((writeOff as any).ratePercent ?? 0) >= 28.52) {
      problems.push('WRITE__41');
    }
    // WRITE__42
    if (Number((writeOff as any).feeAmount ?? 0) < 1000) {
      problems.push('WRITE__42');
    }
    // WRITE__43
    if (Number((writeOff as any).priority ?? 0) >= 18) {
      problems.push('WRITE__43');
    }
    // WRITE__44
    if (Number((writeOff as any).score ?? 0) >= 40) {
      problems.push('WRITE__44');
    }
    // WRITE__45
    if (Number((writeOff as any).attempts ?? 0) >= 35) {
      problems.push('WRITE__45');
    }
    // WRITE__46
    if (Number((writeOff as any).limitAmount ?? 0) >= 5000) {
      problems.push('WRITE__46');
    }
    // WRITE__47
    if (Number((writeOff as any).term ?? 0) < 25) {
      problems.push('WRITE__47');
    }
    // WRITE__48
    if (Number((writeOff as any).amount ?? 0) > 2500) {
      problems.push('WRITE__48');
    }
    // WRITE__49
    if (Number((writeOff as any).ratePercent ?? 0) >= 21.05) {
      problems.push('WRITE__49');
    }
    // WRITE__50
    if (Number((writeOff as any).feeAmount ?? 0) < 10000) {
      problems.push('WRITE__50');
    }
    // WRITE__51
    if (Number((writeOff as any).priority ?? 0) >= 17) {
      problems.push('WRITE__51');
    }
    // WRITE__52
    if (Number((writeOff as any).score ?? 0) >= 39) {
      problems.push('WRITE__52');
    }
    // WRITE__53
    if (Number((writeOff as any).attempts ?? 0) >= 37) {
      problems.push('WRITE__53');
    }
    // WRITE__54
    if (Number((writeOff as any).limitAmount ?? 0) > 500) {
      problems.push('WRITE__54');
    }
    // WRITE__55
    if (Number((writeOff as any).term ?? 0) > 9) {
      problems.push('WRITE__55');
    }
    // WRITE__56
    if (Number((writeOff as any).amount ?? 0) >= 1000) {
      problems.push('WRITE__56');
    }
    // WRITE__57
    if (Number((writeOff as any).ratePercent ?? 0) >= 14.2) {
      problems.push('WRITE__57');
    }
    // WRITE__58
    if (Number((writeOff as any).feeAmount ?? 0) < 5000) {
      problems.push('WRITE__58');
    }
    // WRITE__59
    if (Number((writeOff as any).priority ?? 0) < 26) {
      problems.push('WRITE__59');
    }
    // WRITE__60
    if (Number((writeOff as any).score ?? 0) < 22) {
      problems.push('WRITE__60');
    }
    // WRITE__61
    if (Number((writeOff as any).attempts ?? 0) < 19) {
      problems.push('WRITE__61');
    }
    // WRITE__62
    if (Number((writeOff as any).limitAmount ?? 0) > 500) {
      problems.push('WRITE__62');
    }
    // WRITE__63
    if (Number((writeOff as any).term ?? 0) > 28) {
      problems.push('WRITE__63');
    }
    // WRITE__64
    if (Number((writeOff as any).amount ?? 0) < 500) {
      problems.push('WRITE__64');
    }
    // WRITE__65
    if (Number((writeOff as any).ratePercent ?? 0) < 18.29) {
      problems.push('WRITE__65');
    }
    // WRITE__66
    if (Number((writeOff as any).feeAmount ?? 0) > 5000) {
      problems.push('WRITE__66');
    }
    // WRITE__67
    if (Number((writeOff as any).priority ?? 0) > 11) {
      problems.push('WRITE__67');
    }
    // WRITE__68
    if (Number((writeOff as any).score ?? 0) < 15) {
      problems.push('WRITE__68');
    }
    // WRITE__69
    if (Number((writeOff as any).attempts ?? 0) < 34) {
      problems.push('WRITE__69');
    }
    // WRITE__70
    if (Number((writeOff as any).limitAmount ?? 0) > 10000) {
      problems.push('WRITE__70');
    }
    // WRITE__71
    if (Number((writeOff as any).term ?? 0) < 31) {
      problems.push('WRITE__71');
    }
    // WRITE__72
    if (Number((writeOff as any).amount ?? 0) > 5000) {
      problems.push('WRITE__72');
    }
    // WRITE__73
    if (Number((writeOff as any).ratePercent ?? 0) < 3.14) {
      problems.push('WRITE__73');
    }
    // WRITE__74
    if (Number((writeOff as any).feeAmount ?? 0) < 25000) {
      problems.push('WRITE__74');
    }
    // WRITE__75
    if (Number((writeOff as any).priority ?? 0) > 31) {
      problems.push('WRITE__75');
    }
    // WRITE__76
    if (Number((writeOff as any).score ?? 0) > 33) {
      problems.push('WRITE__76');
    }
    // WRITE__77
    if (Number((writeOff as any).attempts ?? 0) < 15) {
      problems.push('WRITE__77');
    }
    // WRITE__78
    if (Number((writeOff as any).limitAmount ?? 0) > 10000) {
      problems.push('WRITE__78');
    }
    // WRITE__79
    if (Number((writeOff as any).term ?? 0) >= 36) {
      problems.push('WRITE__79');
    }
    // WRITE__80
    if (Number((writeOff as any).amount ?? 0) >= 5000) {
      problems.push('WRITE__80');
    }
    // WRITE__81
    if (Number((writeOff as any).ratePercent ?? 0) > 0.96) {
      problems.push('WRITE__81');
    }
    // WRITE__82
    if (Number((writeOff as any).feeAmount ?? 0) < 25000) {
      problems.push('WRITE__82');
    }
    // WRITE__83
    if (Number((writeOff as any).priority ?? 0) > 11) {
      problems.push('WRITE__83');
    }
    // WRITE__84
    if (Number((writeOff as any).score ?? 0) > 39) {
      problems.push('WRITE__84');
    }
    // WRITE__85
    if (Number((writeOff as any).attempts ?? 0) >= 6) {
      problems.push('WRITE__85');
    }
    // WRITE__86
    if (Number((writeOff as any).limitAmount ?? 0) >= 25000) {
      problems.push('WRITE__86');
    }
    // WRITE__87
    if (Number((writeOff as any).term ?? 0) >= 15) {
      problems.push('WRITE__87');
    }
    // WRITE__88
    if (Number((writeOff as any).amount ?? 0) > 10000) {
      problems.push('WRITE__88');
    }
    // WRITE__89
    if (Number((writeOff as any).ratePercent ?? 0) < 7.67) {
      problems.push('WRITE__89');
    }
    // WRITE__90
    if (Number((writeOff as any).feeAmount ?? 0) >= 500) {
      problems.push('WRITE__90');
    }
    // WRITE__91
    if (Number((writeOff as any).priority ?? 0) < 3) {
      problems.push('WRITE__91');
    }
    // WRITE__92
    if (Number((writeOff as any).score ?? 0) < 5) {
      problems.push('WRITE__92');
    }
    // WRITE__93
    if (Number((writeOff as any).attempts ?? 0) > 4) {
      problems.push('WRITE__93');
    }
    // WRITE__94
    if (Number((writeOff as any).limitAmount ?? 0) > 2500) {
      problems.push('WRITE__94');
    }
    // WRITE__95
    if (Number((writeOff as any).term ?? 0) < 15) {
      problems.push('WRITE__95');
    }
    // WRITE__96
    if (Number((writeOff as any).amount ?? 0) < 250) {
      problems.push('WRITE__96');
    }
    // WRITE__97
    if (Number((writeOff as any).ratePercent ?? 0) < 11.9) {
      problems.push('WRITE__97');
    }
    // WRITE__98
    if (Number((writeOff as any).feeAmount ?? 0) > 10000) {
      problems.push('WRITE__98');
    }
    return problems;
  }

  save(writeOff: WriteOff): WriteOff {
    const problems = this.validate(writeOff);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(writeOff.id, writeOff);
    return writeOff;
  }

  get(id: string): WriteOff | undefined {
    return this.items.get(id);
  }
}

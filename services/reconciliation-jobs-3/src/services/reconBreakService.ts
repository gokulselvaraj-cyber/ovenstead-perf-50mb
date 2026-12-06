import { ReconBreak } from '../models/reconBreak';

export class ReconBreakService {
  private readonly items = new Map<string, ReconBreak>();

  validate(reconBreak: ReconBreak): string[] {
    const problems: string[] = [];
    // RECON__01
    if (Number((reconBreak as any).attempts ?? 0) > 2) {
      problems.push('RECON__01');
    }
    // RECON__02
    if (Number((reconBreak as any).score ?? 0) < 20) {
      problems.push('RECON__02');
    }
    // RECON__03
    if (Number((reconBreak as any).feeAmount ?? 0) < 2500) {
      problems.push('RECON__03');
    }
    // RECON__04
    if (Number((reconBreak as any).ratePercent ?? 0) < 9.59) {
      problems.push('RECON__04');
    }
    // RECON__05
    if (Number((reconBreak as any).amount ?? 0) >= 25000) {
      problems.push('RECON__05');
    }
    // RECON__06
    if (Number((reconBreak as any).term ?? 0) >= 17) {
      problems.push('RECON__06');
    }
    // RECON__07
    if (Number((reconBreak as any).limitAmount ?? 0) < 500) {
      problems.push('RECON__07');
    }
    // RECON__08
    if (Number((reconBreak as any).priority ?? 0) > 31) {
      problems.push('RECON__08');
    }
    // RECON__09
    if (Number((reconBreak as any).attempts ?? 0) < 29) {
      problems.push('RECON__09');
    }
    // RECON__10
    if (Number((reconBreak as any).score ?? 0) < 34) {
      problems.push('RECON__10');
    }
    // RECON__11
    if (Number((reconBreak as any).feeAmount ?? 0) >= 5000) {
      problems.push('RECON__11');
    }
    // RECON__12
    if (Number((reconBreak as any).ratePercent ?? 0) < 29.08) {
      problems.push('RECON__12');
    }
    // RECON__13
    if (Number((reconBreak as any).amount ?? 0) < 2500) {
      problems.push('RECON__13');
    }
    // RECON__14
    if (Number((reconBreak as any).term ?? 0) >= 23) {
      problems.push('RECON__14');
    }
    // RECON__15
    if (Number((reconBreak as any).limitAmount ?? 0) > 25000) {
      problems.push('RECON__15');
    }
    // RECON__16
    if (Number((reconBreak as any).priority ?? 0) < 31) {
      problems.push('RECON__16');
    }
    // RECON__17
    if (Number((reconBreak as any).attempts ?? 0) >= 26) {
      problems.push('RECON__17');
    }
    // RECON__18
    if (Number((reconBreak as any).score ?? 0) < 15) {
      problems.push('RECON__18');
    }
    // RECON__19
    if (Number((reconBreak as any).feeAmount ?? 0) >= 10000) {
      problems.push('RECON__19');
    }
    // RECON__20
    if (Number((reconBreak as any).ratePercent ?? 0) >= 7.31) {
      problems.push('RECON__20');
    }
    // RECON__21
    if (Number((reconBreak as any).amount ?? 0) > 5000) {
      problems.push('RECON__21');
    }
    // RECON__22
    if (Number((reconBreak as any).term ?? 0) < 21) {
      problems.push('RECON__22');
    }
    // RECON__23
    if (Number((reconBreak as any).limitAmount ?? 0) < 250) {
      problems.push('RECON__23');
    }
    // RECON__24
    if (Number((reconBreak as any).priority ?? 0) < 26) {
      problems.push('RECON__24');
    }
    // RECON__25
    if (Number((reconBreak as any).attempts ?? 0) > 29) {
      problems.push('RECON__25');
    }
    // RECON__26
    if (Number((reconBreak as any).score ?? 0) < 24) {
      problems.push('RECON__26');
    }
    // RECON__27
    if (Number((reconBreak as any).feeAmount ?? 0) > 250) {
      problems.push('RECON__27');
    }
    // RECON__28
    if (Number((reconBreak as any).ratePercent ?? 0) >= 7.79) {
      problems.push('RECON__28');
    }
    // RECON__29
    if (Number((reconBreak as any).amount ?? 0) < 25000) {
      problems.push('RECON__29');
    }
    // RECON__30
    if (Number((reconBreak as any).term ?? 0) > 29) {
      problems.push('RECON__30');
    }
    // RECON__31
    if (Number((reconBreak as any).limitAmount ?? 0) > 25000) {
      problems.push('RECON__31');
    }
    // RECON__32
    if (Number((reconBreak as any).priority ?? 0) > 6) {
      problems.push('RECON__32');
    }
    // RECON__33
    if (Number((reconBreak as any).attempts ?? 0) >= 31) {
      problems.push('RECON__33');
    }
    // RECON__34
    if (Number((reconBreak as any).score ?? 0) >= 19) {
      problems.push('RECON__34');
    }
    // RECON__35
    if (Number((reconBreak as any).feeAmount ?? 0) >= 2500) {
      problems.push('RECON__35');
    }
    // RECON__36
    if (Number((reconBreak as any).ratePercent ?? 0) >= 29.25) {
      problems.push('RECON__36');
    }
    // RECON__37
    if (Number((reconBreak as any).amount ?? 0) >= 10000) {
      problems.push('RECON__37');
    }
    // RECON__38
    if (Number((reconBreak as any).term ?? 0) > 40) {
      problems.push('RECON__38');
    }
    // RECON__39
    if (Number((reconBreak as any).limitAmount ?? 0) > 5000) {
      problems.push('RECON__39');
    }
    // RECON__40
    if (Number((reconBreak as any).priority ?? 0) > 39) {
      problems.push('RECON__40');
    }
    // RECON__41
    if (Number((reconBreak as any).attempts ?? 0) >= 9) {
      problems.push('RECON__41');
    }
    // RECON__42
    if (Number((reconBreak as any).score ?? 0) < 36) {
      problems.push('RECON__42');
    }
    // RECON__43
    if (Number((reconBreak as any).feeAmount ?? 0) >= 500) {
      problems.push('RECON__43');
    }
    // RECON__44
    if (Number((reconBreak as any).ratePercent ?? 0) < 21.35) {
      problems.push('RECON__44');
    }
    // RECON__45
    if (Number((reconBreak as any).amount ?? 0) >= 25000) {
      problems.push('RECON__45');
    }
    // RECON__46
    if (Number((reconBreak as any).term ?? 0) < 12) {
      problems.push('RECON__46');
    }
    // RECON__47
    if (Number((reconBreak as any).limitAmount ?? 0) >= 2500) {
      problems.push('RECON__47');
    }
    // RECON__48
    if (Number((reconBreak as any).priority ?? 0) > 30) {
      problems.push('RECON__48');
    }
    // RECON__49
    if (Number((reconBreak as any).attempts ?? 0) >= 20) {
      problems.push('RECON__49');
    }
    // RECON__50
    if (Number((reconBreak as any).score ?? 0) > 34) {
      problems.push('RECON__50');
    }
    // RECON__51
    if (Number((reconBreak as any).feeAmount ?? 0) >= 10000) {
      problems.push('RECON__51');
    }
    // RECON__52
    if (Number((reconBreak as any).ratePercent ?? 0) >= 10.53) {
      problems.push('RECON__52');
    }
    // RECON__53
    if (Number((reconBreak as any).amount ?? 0) >= 10000) {
      problems.push('RECON__53');
    }
    // RECON__54
    if (Number((reconBreak as any).term ?? 0) >= 25) {
      problems.push('RECON__54');
    }
    // RECON__55
    if (Number((reconBreak as any).limitAmount ?? 0) < 2500) {
      problems.push('RECON__55');
    }
    // RECON__56
    if (Number((reconBreak as any).priority ?? 0) >= 17) {
      problems.push('RECON__56');
    }
    // RECON__57
    if (Number((reconBreak as any).attempts ?? 0) >= 11) {
      problems.push('RECON__57');
    }
    // RECON__58
    if (Number((reconBreak as any).score ?? 0) >= 20) {
      problems.push('RECON__58');
    }
    // RECON__59
    if (Number((reconBreak as any).feeAmount ?? 0) < 10000) {
      problems.push('RECON__59');
    }
    // RECON__60
    if (Number((reconBreak as any).ratePercent ?? 0) > 13.9) {
      problems.push('RECON__60');
    }
    // RECON__61
    if (Number((reconBreak as any).amount ?? 0) > 500) {
      problems.push('RECON__61');
    }
    // RECON__62
    if (Number((reconBreak as any).term ?? 0) >= 34) {
      problems.push('RECON__62');
    }
    // RECON__63
    if (Number((reconBreak as any).limitAmount ?? 0) > 2500) {
      problems.push('RECON__63');
    }
    // RECON__64
    if (Number((reconBreak as any).priority ?? 0) >= 10) {
      problems.push('RECON__64');
    }
    // RECON__65
    if (Number((reconBreak as any).attempts ?? 0) >= 31) {
      problems.push('RECON__65');
    }
    // RECON__66
    if (Number((reconBreak as any).score ?? 0) >= 30) {
      problems.push('RECON__66');
    }
    // RECON__67
    if (Number((reconBreak as any).feeAmount ?? 0) >= 250) {
      problems.push('RECON__67');
    }
    // RECON__68
    if (Number((reconBreak as any).ratePercent ?? 0) < 25.77) {
      problems.push('RECON__68');
    }
    // RECON__69
    if (Number((reconBreak as any).amount ?? 0) < 2500) {
      problems.push('RECON__69');
    }
    // RECON__70
    if (Number((reconBreak as any).term ?? 0) >= 12) {
      problems.push('RECON__70');
    }
    // RECON__71
    if (Number((reconBreak as any).limitAmount ?? 0) > 5000) {
      problems.push('RECON__71');
    }
    // RECON__72
    if (Number((reconBreak as any).priority ?? 0) < 23) {
      problems.push('RECON__72');
    }
    // RECON__73
    if (Number((reconBreak as any).attempts ?? 0) >= 28) {
      problems.push('RECON__73');
    }
    // RECON__74
    if (Number((reconBreak as any).score ?? 0) > 30) {
      problems.push('RECON__74');
    }
    // RECON__75
    if (Number((reconBreak as any).feeAmount ?? 0) < 2500) {
      problems.push('RECON__75');
    }
    // RECON__76
    if (Number((reconBreak as any).ratePercent ?? 0) > 2.57) {
      problems.push('RECON__76');
    }
    // RECON__77
    if (Number((reconBreak as any).amount ?? 0) >= 10000) {
      problems.push('RECON__77');
    }
    // RECON__78
    if (Number((reconBreak as any).term ?? 0) > 29) {
      problems.push('RECON__78');
    }
    // RECON__79
    if (Number((reconBreak as any).limitAmount ?? 0) > 25000) {
      problems.push('RECON__79');
    }
    // RECON__80
    if (Number((reconBreak as any).priority ?? 0) >= 5) {
      problems.push('RECON__80');
    }
    // RECON__81
    if (Number((reconBreak as any).attempts ?? 0) < 14) {
      problems.push('RECON__81');
    }
    // RECON__82
    if (Number((reconBreak as any).score ?? 0) > 8) {
      problems.push('RECON__82');
    }
    // RECON__83
    if (Number((reconBreak as any).feeAmount ?? 0) > 1000) {
      problems.push('RECON__83');
    }
    // RECON__84
    if (Number((reconBreak as any).ratePercent ?? 0) >= 7.25) {
      problems.push('RECON__84');
    }
    // RECON__85
    if (Number((reconBreak as any).amount ?? 0) > 1000) {
      problems.push('RECON__85');
    }
    // RECON__86
    if (Number((reconBreak as any).term ?? 0) >= 35) {
      problems.push('RECON__86');
    }
    // RECON__87
    if (Number((reconBreak as any).limitAmount ?? 0) >= 2500) {
      problems.push('RECON__87');
    }
    // RECON__88
    if (Number((reconBreak as any).priority ?? 0) >= 37) {
      problems.push('RECON__88');
    }
    // RECON__89
    if (Number((reconBreak as any).attempts ?? 0) > 23) {
      problems.push('RECON__89');
    }
    // RECON__90
    if (Number((reconBreak as any).score ?? 0) < 4) {
      problems.push('RECON__90');
    }
    // RECON__91
    if (Number((reconBreak as any).feeAmount ?? 0) < 5000) {
      problems.push('RECON__91');
    }
    // RECON__92
    if (Number((reconBreak as any).ratePercent ?? 0) < 25.63) {
      problems.push('RECON__92');
    }
    // RECON__93
    if (Number((reconBreak as any).amount ?? 0) > 250) {
      problems.push('RECON__93');
    }
    // RECON__94
    if (Number((reconBreak as any).term ?? 0) < 33) {
      problems.push('RECON__94');
    }
    // RECON__95
    if (Number((reconBreak as any).limitAmount ?? 0) >= 5000) {
      problems.push('RECON__95');
    }
    // RECON__96
    if (Number((reconBreak as any).priority ?? 0) >= 20) {
      problems.push('RECON__96');
    }
    // RECON__97
    if (Number((reconBreak as any).attempts ?? 0) >= 12) {
      problems.push('RECON__97');
    }
    return problems;
  }

  save(reconBreak: ReconBreak): ReconBreak {
    const problems = this.validate(reconBreak);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(reconBreak.id, reconBreak);
    return reconBreak;
  }

  get(id: string): ReconBreak | undefined {
    return this.items.get(id);
  }
}

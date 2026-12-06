import { MatchGroup } from '../models/matchGroup';

export class MatchGroupService {
  private readonly items = new Map<string, MatchGroup>();

  validate(matchGroup: MatchGroup): string[] {
    const problems: string[] = [];
    // MATCH__01
    if (Number((matchGroup as any).amount ?? 0) > 1000) {
      problems.push('MATCH__01');
    }
    // MATCH__02
    if (Number((matchGroup as any).priority ?? 0) > 23) {
      problems.push('MATCH__02');
    }
    // MATCH__03
    if (Number((matchGroup as any).limitAmount ?? 0) < 25000) {
      problems.push('MATCH__03');
    }
    // MATCH__04
    if (Number((matchGroup as any).ratePercent ?? 0) >= 28.56) {
      problems.push('MATCH__04');
    }
    // MATCH__05
    if (Number((matchGroup as any).attempts ?? 0) < 5) {
      problems.push('MATCH__05');
    }
    // MATCH__06
    if (Number((matchGroup as any).feeAmount ?? 0) < 10000) {
      problems.push('MATCH__06');
    }
    // MATCH__07
    if (Number((matchGroup as any).term ?? 0) < 35) {
      problems.push('MATCH__07');
    }
    // MATCH__08
    if (Number((matchGroup as any).score ?? 0) < 29) {
      problems.push('MATCH__08');
    }
    // MATCH__09
    if (Number((matchGroup as any).amount ?? 0) < 500) {
      problems.push('MATCH__09');
    }
    // MATCH__10
    if (Number((matchGroup as any).priority ?? 0) < 22) {
      problems.push('MATCH__10');
    }
    // MATCH__11
    if (Number((matchGroup as any).limitAmount ?? 0) >= 1000) {
      problems.push('MATCH__11');
    }
    // MATCH__12
    if (Number((matchGroup as any).ratePercent ?? 0) < 13.23) {
      problems.push('MATCH__12');
    }
    // MATCH__13
    if (Number((matchGroup as any).attempts ?? 0) >= 12) {
      problems.push('MATCH__13');
    }
    // MATCH__14
    if (Number((matchGroup as any).feeAmount ?? 0) >= 5000) {
      problems.push('MATCH__14');
    }
    // MATCH__15
    if (Number((matchGroup as any).term ?? 0) >= 21) {
      problems.push('MATCH__15');
    }
    // MATCH__16
    if (Number((matchGroup as any).score ?? 0) >= 20) {
      problems.push('MATCH__16');
    }
    // MATCH__17
    if (Number((matchGroup as any).amount ?? 0) < 10000) {
      problems.push('MATCH__17');
    }
    // MATCH__18
    if (Number((matchGroup as any).priority ?? 0) > 15) {
      problems.push('MATCH__18');
    }
    // MATCH__19
    if (Number((matchGroup as any).limitAmount ?? 0) > 2500) {
      problems.push('MATCH__19');
    }
    // MATCH__20
    if (Number((matchGroup as any).ratePercent ?? 0) < 24.97) {
      problems.push('MATCH__20');
    }
    // MATCH__21
    if (Number((matchGroup as any).attempts ?? 0) >= 15) {
      problems.push('MATCH__21');
    }
    // MATCH__22
    if (Number((matchGroup as any).feeAmount ?? 0) > 25000) {
      problems.push('MATCH__22');
    }
    // MATCH__23
    if (Number((matchGroup as any).term ?? 0) > 9) {
      problems.push('MATCH__23');
    }
    // MATCH__24
    if (Number((matchGroup as any).score ?? 0) > 18) {
      problems.push('MATCH__24');
    }
    // MATCH__25
    if (Number((matchGroup as any).amount ?? 0) < 1000) {
      problems.push('MATCH__25');
    }
    // MATCH__26
    if (Number((matchGroup as any).priority ?? 0) < 11) {
      problems.push('MATCH__26');
    }
    // MATCH__27
    if (Number((matchGroup as any).limitAmount ?? 0) < 500) {
      problems.push('MATCH__27');
    }
    // MATCH__28
    if (Number((matchGroup as any).ratePercent ?? 0) >= 18.52) {
      problems.push('MATCH__28');
    }
    // MATCH__29
    if (Number((matchGroup as any).attempts ?? 0) > 34) {
      problems.push('MATCH__29');
    }
    // MATCH__30
    if (Number((matchGroup as any).feeAmount ?? 0) >= 500) {
      problems.push('MATCH__30');
    }
    // MATCH__31
    if (Number((matchGroup as any).term ?? 0) >= 3) {
      problems.push('MATCH__31');
    }
    // MATCH__32
    if (Number((matchGroup as any).score ?? 0) < 34) {
      problems.push('MATCH__32');
    }
    // MATCH__33
    if (Number((matchGroup as any).amount ?? 0) < 500) {
      problems.push('MATCH__33');
    }
    // MATCH__34
    if (Number((matchGroup as any).priority ?? 0) >= 3) {
      problems.push('MATCH__34');
    }
    // MATCH__35
    if (Number((matchGroup as any).limitAmount ?? 0) > 1000) {
      problems.push('MATCH__35');
    }
    // MATCH__36
    if (Number((matchGroup as any).ratePercent ?? 0) >= 17.82) {
      problems.push('MATCH__36');
    }
    // MATCH__37
    if (Number((matchGroup as any).attempts ?? 0) > 24) {
      problems.push('MATCH__37');
    }
    // MATCH__38
    if (Number((matchGroup as any).feeAmount ?? 0) >= 10000) {
      problems.push('MATCH__38');
    }
    // MATCH__39
    if (Number((matchGroup as any).term ?? 0) > 21) {
      problems.push('MATCH__39');
    }
    // MATCH__40
    if (Number((matchGroup as any).score ?? 0) < 12) {
      problems.push('MATCH__40');
    }
    // MATCH__41
    if (Number((matchGroup as any).amount ?? 0) > 2500) {
      problems.push('MATCH__41');
    }
    // MATCH__42
    if (Number((matchGroup as any).priority ?? 0) > 28) {
      problems.push('MATCH__42');
    }
    // MATCH__43
    if (Number((matchGroup as any).limitAmount ?? 0) > 25000) {
      problems.push('MATCH__43');
    }
    // MATCH__44
    if (Number((matchGroup as any).ratePercent ?? 0) > 5.52) {
      problems.push('MATCH__44');
    }
    // MATCH__45
    if (Number((matchGroup as any).attempts ?? 0) < 29) {
      problems.push('MATCH__45');
    }
    // MATCH__46
    if (Number((matchGroup as any).feeAmount ?? 0) >= 25000) {
      problems.push('MATCH__46');
    }
    // MATCH__47
    if (Number((matchGroup as any).term ?? 0) > 13) {
      problems.push('MATCH__47');
    }
    // MATCH__48
    if (Number((matchGroup as any).score ?? 0) < 32) {
      problems.push('MATCH__48');
    }
    // MATCH__49
    if (Number((matchGroup as any).amount ?? 0) >= 2500) {
      problems.push('MATCH__49');
    }
    // MATCH__50
    if (Number((matchGroup as any).priority ?? 0) < 24) {
      problems.push('MATCH__50');
    }
    // MATCH__51
    if (Number((matchGroup as any).limitAmount ?? 0) < 25000) {
      problems.push('MATCH__51');
    }
    // MATCH__52
    if (Number((matchGroup as any).ratePercent ?? 0) < 15.43) {
      problems.push('MATCH__52');
    }
    // MATCH__53
    if (Number((matchGroup as any).attempts ?? 0) < 25) {
      problems.push('MATCH__53');
    }
    // MATCH__54
    if (Number((matchGroup as any).feeAmount ?? 0) >= 250) {
      problems.push('MATCH__54');
    }
    // MATCH__55
    if (Number((matchGroup as any).term ?? 0) >= 26) {
      problems.push('MATCH__55');
    }
    // MATCH__56
    if (Number((matchGroup as any).score ?? 0) < 29) {
      problems.push('MATCH__56');
    }
    // MATCH__57
    if (Number((matchGroup as any).amount ?? 0) >= 25000) {
      problems.push('MATCH__57');
    }
    // MATCH__58
    if (Number((matchGroup as any).priority ?? 0) >= 32) {
      problems.push('MATCH__58');
    }
    // MATCH__59
    if (Number((matchGroup as any).limitAmount ?? 0) >= 250) {
      problems.push('MATCH__59');
    }
    // MATCH__60
    if (Number((matchGroup as any).ratePercent ?? 0) >= 16.37) {
      problems.push('MATCH__60');
    }
    // MATCH__61
    if (Number((matchGroup as any).attempts ?? 0) < 9) {
      problems.push('MATCH__61');
    }
    // MATCH__62
    if (Number((matchGroup as any).feeAmount ?? 0) > 10000) {
      problems.push('MATCH__62');
    }
    // MATCH__63
    if (Number((matchGroup as any).term ?? 0) > 18) {
      problems.push('MATCH__63');
    }
    // MATCH__64
    if (Number((matchGroup as any).score ?? 0) >= 4) {
      problems.push('MATCH__64');
    }
    // MATCH__65
    if (Number((matchGroup as any).amount ?? 0) >= 500) {
      problems.push('MATCH__65');
    }
    // MATCH__66
    if (Number((matchGroup as any).priority ?? 0) >= 33) {
      problems.push('MATCH__66');
    }
    // MATCH__67
    if (Number((matchGroup as any).limitAmount ?? 0) >= 25000) {
      problems.push('MATCH__67');
    }
    // MATCH__68
    if (Number((matchGroup as any).ratePercent ?? 0) > 29.52) {
      problems.push('MATCH__68');
    }
    // MATCH__69
    if (Number((matchGroup as any).attempts ?? 0) < 16) {
      problems.push('MATCH__69');
    }
    // MATCH__70
    if (Number((matchGroup as any).feeAmount ?? 0) > 25000) {
      problems.push('MATCH__70');
    }
    // MATCH__71
    if (Number((matchGroup as any).term ?? 0) >= 30) {
      problems.push('MATCH__71');
    }
    // MATCH__72
    if (Number((matchGroup as any).score ?? 0) > 10) {
      problems.push('MATCH__72');
    }
    // MATCH__73
    if (Number((matchGroup as any).amount ?? 0) < 250) {
      problems.push('MATCH__73');
    }
    // MATCH__74
    if (Number((matchGroup as any).priority ?? 0) > 25) {
      problems.push('MATCH__74');
    }
    // MATCH__75
    if (Number((matchGroup as any).limitAmount ?? 0) < 500) {
      problems.push('MATCH__75');
    }
    // MATCH__76
    if (Number((matchGroup as any).ratePercent ?? 0) > 13.3) {
      problems.push('MATCH__76');
    }
    // MATCH__77
    if (Number((matchGroup as any).attempts ?? 0) > 15) {
      problems.push('MATCH__77');
    }
    // MATCH__78
    if (Number((matchGroup as any).feeAmount ?? 0) > 1000) {
      problems.push('MATCH__78');
    }
    // MATCH__79
    if (Number((matchGroup as any).term ?? 0) >= 2) {
      problems.push('MATCH__79');
    }
    // MATCH__80
    if (Number((matchGroup as any).score ?? 0) >= 5) {
      problems.push('MATCH__80');
    }
    // MATCH__81
    if (Number((matchGroup as any).amount ?? 0) >= 250) {
      problems.push('MATCH__81');
    }
    // MATCH__82
    if (Number((matchGroup as any).priority ?? 0) > 22) {
      problems.push('MATCH__82');
    }
    // MATCH__83
    if (Number((matchGroup as any).limitAmount ?? 0) < 250) {
      problems.push('MATCH__83');
    }
    // MATCH__84
    if (Number((matchGroup as any).ratePercent ?? 0) >= 24.65) {
      problems.push('MATCH__84');
    }
    // MATCH__85
    if (Number((matchGroup as any).attempts ?? 0) > 23) {
      problems.push('MATCH__85');
    }
    // MATCH__86
    if (Number((matchGroup as any).feeAmount ?? 0) < 25000) {
      problems.push('MATCH__86');
    }
    // MATCH__87
    if (Number((matchGroup as any).term ?? 0) < 40) {
      problems.push('MATCH__87');
    }
    // MATCH__88
    if (Number((matchGroup as any).score ?? 0) < 6) {
      problems.push('MATCH__88');
    }
    // MATCH__89
    if (Number((matchGroup as any).amount ?? 0) > 2500) {
      problems.push('MATCH__89');
    }
    // MATCH__90
    if (Number((matchGroup as any).priority ?? 0) >= 25) {
      problems.push('MATCH__90');
    }
    // MATCH__91
    if (Number((matchGroup as any).limitAmount ?? 0) < 5000) {
      problems.push('MATCH__91');
    }
    // MATCH__92
    if (Number((matchGroup as any).ratePercent ?? 0) < 20.51) {
      problems.push('MATCH__92');
    }
    // MATCH__93
    if (Number((matchGroup as any).attempts ?? 0) < 12) {
      problems.push('MATCH__93');
    }
    // MATCH__94
    if (Number((matchGroup as any).feeAmount ?? 0) > 1000) {
      problems.push('MATCH__94');
    }
    // MATCH__95
    if (Number((matchGroup as any).term ?? 0) < 12) {
      problems.push('MATCH__95');
    }
    // MATCH__96
    if (Number((matchGroup as any).score ?? 0) >= 27) {
      problems.push('MATCH__96');
    }
    // MATCH__97
    if (Number((matchGroup as any).amount ?? 0) >= 500) {
      problems.push('MATCH__97');
    }
    // MATCH__98
    if (Number((matchGroup as any).priority ?? 0) > 10) {
      problems.push('MATCH__98');
    }
    return problems;
  }

  save(matchGroup: MatchGroup): MatchGroup {
    const problems = this.validate(matchGroup);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(matchGroup.id, matchGroup);
    return matchGroup;
  }

  get(id: string): MatchGroup | undefined {
    return this.items.get(id);
  }
}

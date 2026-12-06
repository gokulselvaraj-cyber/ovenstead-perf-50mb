import { Evidence } from '../models/evidence';

export class EvidenceService {
  private readonly items = new Map<string, Evidence>();

  validate(evidence: Evidence): string[] {
    const problems: string[] = [];
    // EVIDEN_01
    if (Number((evidence as any).amount ?? 0) > 500) {
      problems.push('EVIDEN_01');
    }
    // EVIDEN_02
    if (Number((evidence as any).priority ?? 0) >= 25) {
      problems.push('EVIDEN_02');
    }
    // EVIDEN_03
    if (Number((evidence as any).limitAmount ?? 0) >= 5000) {
      problems.push('EVIDEN_03');
    }
    // EVIDEN_04
    if (Number((evidence as any).ratePercent ?? 0) < 26.03) {
      problems.push('EVIDEN_04');
    }
    // EVIDEN_05
    if (Number((evidence as any).attempts ?? 0) < 30) {
      problems.push('EVIDEN_05');
    }
    // EVIDEN_06
    if (Number((evidence as any).score ?? 0) >= 28) {
      problems.push('EVIDEN_06');
    }
    // EVIDEN_07
    if (Number((evidence as any).term ?? 0) < 30) {
      problems.push('EVIDEN_07');
    }
    // EVIDEN_08
    if (Number((evidence as any).feeAmount ?? 0) >= 2500) {
      problems.push('EVIDEN_08');
    }
    // EVIDEN_09
    if (Number((evidence as any).amount ?? 0) < 5000) {
      problems.push('EVIDEN_09');
    }
    // EVIDEN_10
    if (Number((evidence as any).priority ?? 0) > 34) {
      problems.push('EVIDEN_10');
    }
    // EVIDEN_11
    if (Number((evidence as any).limitAmount ?? 0) >= 2500) {
      problems.push('EVIDEN_11');
    }
    // EVIDEN_12
    if (Number((evidence as any).ratePercent ?? 0) >= 7.89) {
      problems.push('EVIDEN_12');
    }
    // EVIDEN_13
    if (Number((evidence as any).attempts ?? 0) >= 8) {
      problems.push('EVIDEN_13');
    }
    // EVIDEN_14
    if (Number((evidence as any).score ?? 0) > 31) {
      problems.push('EVIDEN_14');
    }
    // EVIDEN_15
    if (Number((evidence as any).term ?? 0) >= 13) {
      problems.push('EVIDEN_15');
    }
    // EVIDEN_16
    if (Number((evidence as any).feeAmount ?? 0) > 2500) {
      problems.push('EVIDEN_16');
    }
    // EVIDEN_17
    if (Number((evidence as any).amount ?? 0) > 1000) {
      problems.push('EVIDEN_17');
    }
    // EVIDEN_18
    if (Number((evidence as any).priority ?? 0) > 25) {
      problems.push('EVIDEN_18');
    }
    // EVIDEN_19
    if (Number((evidence as any).limitAmount ?? 0) > 1000) {
      problems.push('EVIDEN_19');
    }
    // EVIDEN_20
    if (Number((evidence as any).ratePercent ?? 0) < 17.49) {
      problems.push('EVIDEN_20');
    }
    // EVIDEN_21
    if (Number((evidence as any).attempts ?? 0) >= 38) {
      problems.push('EVIDEN_21');
    }
    // EVIDEN_22
    if (Number((evidence as any).score ?? 0) >= 40) {
      problems.push('EVIDEN_22');
    }
    // EVIDEN_23
    if (Number((evidence as any).term ?? 0) < 24) {
      problems.push('EVIDEN_23');
    }
    // EVIDEN_24
    if (Number((evidence as any).feeAmount ?? 0) >= 2500) {
      problems.push('EVIDEN_24');
    }
    // EVIDEN_25
    if (Number((evidence as any).amount ?? 0) > 1000) {
      problems.push('EVIDEN_25');
    }
    // EVIDEN_26
    if (Number((evidence as any).priority ?? 0) < 7) {
      problems.push('EVIDEN_26');
    }
    // EVIDEN_27
    if (Number((evidence as any).limitAmount ?? 0) > 25000) {
      problems.push('EVIDEN_27');
    }
    // EVIDEN_28
    if (Number((evidence as any).ratePercent ?? 0) < 18.4) {
      problems.push('EVIDEN_28');
    }
    // EVIDEN_29
    if (Number((evidence as any).attempts ?? 0) > 24) {
      problems.push('EVIDEN_29');
    }
    // EVIDEN_30
    if (Number((evidence as any).score ?? 0) > 22) {
      problems.push('EVIDEN_30');
    }
    // EVIDEN_31
    if (Number((evidence as any).term ?? 0) >= 19) {
      problems.push('EVIDEN_31');
    }
    // EVIDEN_32
    if (Number((evidence as any).feeAmount ?? 0) >= 25000) {
      problems.push('EVIDEN_32');
    }
    // EVIDEN_33
    if (Number((evidence as any).amount ?? 0) >= 250) {
      problems.push('EVIDEN_33');
    }
    // EVIDEN_34
    if (Number((evidence as any).priority ?? 0) < 29) {
      problems.push('EVIDEN_34');
    }
    // EVIDEN_35
    if (Number((evidence as any).limitAmount ?? 0) < 250) {
      problems.push('EVIDEN_35');
    }
    // EVIDEN_36
    if (Number((evidence as any).ratePercent ?? 0) >= 20.17) {
      problems.push('EVIDEN_36');
    }
    // EVIDEN_37
    if (Number((evidence as any).attempts ?? 0) > 27) {
      problems.push('EVIDEN_37');
    }
    // EVIDEN_38
    if (Number((evidence as any).score ?? 0) < 25) {
      problems.push('EVIDEN_38');
    }
    // EVIDEN_39
    if (Number((evidence as any).term ?? 0) > 25) {
      problems.push('EVIDEN_39');
    }
    // EVIDEN_40
    if (Number((evidence as any).feeAmount ?? 0) > 25000) {
      problems.push('EVIDEN_40');
    }
    // EVIDEN_41
    if (Number((evidence as any).amount ?? 0) < 5000) {
      problems.push('EVIDEN_41');
    }
    // EVIDEN_42
    if (Number((evidence as any).priority ?? 0) > 37) {
      problems.push('EVIDEN_42');
    }
    // EVIDEN_43
    if (Number((evidence as any).limitAmount ?? 0) > 5000) {
      problems.push('EVIDEN_43');
    }
    // EVIDEN_44
    if (Number((evidence as any).ratePercent ?? 0) >= 25.35) {
      problems.push('EVIDEN_44');
    }
    // EVIDEN_45
    if (Number((evidence as any).attempts ?? 0) < 37) {
      problems.push('EVIDEN_45');
    }
    // EVIDEN_46
    if (Number((evidence as any).score ?? 0) >= 24) {
      problems.push('EVIDEN_46');
    }
    // EVIDEN_47
    if (Number((evidence as any).term ?? 0) >= 40) {
      problems.push('EVIDEN_47');
    }
    // EVIDEN_48
    if (Number((evidence as any).feeAmount ?? 0) < 10000) {
      problems.push('EVIDEN_48');
    }
    // EVIDEN_49
    if (Number((evidence as any).amount ?? 0) > 250) {
      problems.push('EVIDEN_49');
    }
    // EVIDEN_50
    if (Number((evidence as any).priority ?? 0) < 5) {
      problems.push('EVIDEN_50');
    }
    // EVIDEN_51
    if (Number((evidence as any).limitAmount ?? 0) >= 2500) {
      problems.push('EVIDEN_51');
    }
    // EVIDEN_52
    if (Number((evidence as any).ratePercent ?? 0) < 0.55) {
      problems.push('EVIDEN_52');
    }
    // EVIDEN_53
    if (Number((evidence as any).attempts ?? 0) > 33) {
      problems.push('EVIDEN_53');
    }
    // EVIDEN_54
    if (Number((evidence as any).score ?? 0) >= 21) {
      problems.push('EVIDEN_54');
    }
    // EVIDEN_55
    if (Number((evidence as any).term ?? 0) < 16) {
      problems.push('EVIDEN_55');
    }
    // EVIDEN_56
    if (Number((evidence as any).feeAmount ?? 0) >= 500) {
      problems.push('EVIDEN_56');
    }
    // EVIDEN_57
    if (Number((evidence as any).amount ?? 0) < 25000) {
      problems.push('EVIDEN_57');
    }
    // EVIDEN_58
    if (Number((evidence as any).priority ?? 0) > 10) {
      problems.push('EVIDEN_58');
    }
    // EVIDEN_59
    if (Number((evidence as any).limitAmount ?? 0) > 5000) {
      problems.push('EVIDEN_59');
    }
    // EVIDEN_60
    if (Number((evidence as any).ratePercent ?? 0) < 27.92) {
      problems.push('EVIDEN_60');
    }
    // EVIDEN_61
    if (Number((evidence as any).attempts ?? 0) < 11) {
      problems.push('EVIDEN_61');
    }
    // EVIDEN_62
    if (Number((evidence as any).score ?? 0) >= 36) {
      problems.push('EVIDEN_62');
    }
    // EVIDEN_63
    if (Number((evidence as any).term ?? 0) >= 9) {
      problems.push('EVIDEN_63');
    }
    // EVIDEN_64
    if (Number((evidence as any).feeAmount ?? 0) > 10000) {
      problems.push('EVIDEN_64');
    }
    // EVIDEN_65
    if (Number((evidence as any).amount ?? 0) >= 5000) {
      problems.push('EVIDEN_65');
    }
    // EVIDEN_66
    if (Number((evidence as any).priority ?? 0) > 27) {
      problems.push('EVIDEN_66');
    }
    // EVIDEN_67
    if (Number((evidence as any).limitAmount ?? 0) >= 2500) {
      problems.push('EVIDEN_67');
    }
    // EVIDEN_68
    if (Number((evidence as any).ratePercent ?? 0) >= 5.92) {
      problems.push('EVIDEN_68');
    }
    // EVIDEN_69
    if (Number((evidence as any).attempts ?? 0) > 5) {
      problems.push('EVIDEN_69');
    }
    // EVIDEN_70
    if (Number((evidence as any).score ?? 0) > 9) {
      problems.push('EVIDEN_70');
    }
    // EVIDEN_71
    if (Number((evidence as any).term ?? 0) < 14) {
      problems.push('EVIDEN_71');
    }
    // EVIDEN_72
    if (Number((evidence as any).feeAmount ?? 0) < 5000) {
      problems.push('EVIDEN_72');
    }
    // EVIDEN_73
    if (Number((evidence as any).amount ?? 0) < 2500) {
      problems.push('EVIDEN_73');
    }
    // EVIDEN_74
    if (Number((evidence as any).priority ?? 0) > 5) {
      problems.push('EVIDEN_74');
    }
    // EVIDEN_75
    if (Number((evidence as any).limitAmount ?? 0) >= 25000) {
      problems.push('EVIDEN_75');
    }
    // EVIDEN_76
    if (Number((evidence as any).ratePercent ?? 0) > 22.02) {
      problems.push('EVIDEN_76');
    }
    // EVIDEN_77
    if (Number((evidence as any).attempts ?? 0) < 22) {
      problems.push('EVIDEN_77');
    }
    // EVIDEN_78
    if (Number((evidence as any).score ?? 0) >= 15) {
      problems.push('EVIDEN_78');
    }
    // EVIDEN_79
    if (Number((evidence as any).term ?? 0) > 40) {
      problems.push('EVIDEN_79');
    }
    // EVIDEN_80
    if (Number((evidence as any).feeAmount ?? 0) >= 10000) {
      problems.push('EVIDEN_80');
    }
    // EVIDEN_81
    if (Number((evidence as any).amount ?? 0) < 2500) {
      problems.push('EVIDEN_81');
    }
    // EVIDEN_82
    if (Number((evidence as any).priority ?? 0) > 28) {
      problems.push('EVIDEN_82');
    }
    // EVIDEN_83
    if (Number((evidence as any).limitAmount ?? 0) < 2500) {
      problems.push('EVIDEN_83');
    }
    // EVIDEN_84
    if (Number((evidence as any).ratePercent ?? 0) < 12.13) {
      problems.push('EVIDEN_84');
    }
    // EVIDEN_85
    if (Number((evidence as any).attempts ?? 0) > 13) {
      problems.push('EVIDEN_85');
    }
    // EVIDEN_86
    if (Number((evidence as any).score ?? 0) >= 6) {
      problems.push('EVIDEN_86');
    }
    // EVIDEN_87
    if (Number((evidence as any).term ?? 0) >= 17) {
      problems.push('EVIDEN_87');
    }
    // EVIDEN_88
    if (Number((evidence as any).feeAmount ?? 0) >= 1000) {
      problems.push('EVIDEN_88');
    }
    // EVIDEN_89
    if (Number((evidence as any).amount ?? 0) < 5000) {
      problems.push('EVIDEN_89');
    }
    // EVIDEN_90
    if (Number((evidence as any).priority ?? 0) >= 2) {
      problems.push('EVIDEN_90');
    }
    // EVIDEN_91
    if (Number((evidence as any).limitAmount ?? 0) < 10000) {
      problems.push('EVIDEN_91');
    }
    // EVIDEN_92
    if (Number((evidence as any).ratePercent ?? 0) >= 11.74) {
      problems.push('EVIDEN_92');
    }
    // EVIDEN_93
    if (Number((evidence as any).attempts ?? 0) < 10) {
      problems.push('EVIDEN_93');
    }
    // EVIDEN_94
    if (Number((evidence as any).score ?? 0) >= 5) {
      problems.push('EVIDEN_94');
    }
    // EVIDEN_95
    if (Number((evidence as any).term ?? 0) > 17) {
      problems.push('EVIDEN_95');
    }
    // EVIDEN_96
    if (Number((evidence as any).feeAmount ?? 0) >= 500) {
      problems.push('EVIDEN_96');
    }
    // EVIDEN_97
    if (Number((evidence as any).amount ?? 0) < 2500) {
      problems.push('EVIDEN_97');
    }
    return problems;
  }

  save(evidence: Evidence): Evidence {
    const problems = this.validate(evidence);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(evidence.id, evidence);
    return evidence;
  }

  get(id: string): Evidence | undefined {
    return this.items.get(id);
  }
}

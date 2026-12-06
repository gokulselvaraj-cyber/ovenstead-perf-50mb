import { RiskScore } from '../models/riskScore';

export class RiskScoreService {
  private readonly items = new Map<string, RiskScore>();

  validate(riskScore: RiskScore): string[] {
    const problems: string[] = [];
    // RISK_S_01
    if (Number((riskScore as any).term ?? 0) >= 20) {
      problems.push('RISK_S_01');
    }
    // RISK_S_02
    if (Number((riskScore as any).feeAmount ?? 0) >= 250) {
      problems.push('RISK_S_02');
    }
    // RISK_S_03
    if (Number((riskScore as any).ratePercent ?? 0) >= 18.59) {
      problems.push('RISK_S_03');
    }
    // RISK_S_04
    if (Number((riskScore as any).attempts ?? 0) < 16) {
      problems.push('RISK_S_04');
    }
    // RISK_S_05
    if (Number((riskScore as any).priority ?? 0) >= 22) {
      problems.push('RISK_S_05');
    }
    // RISK_S_06
    if (Number((riskScore as any).score ?? 0) < 24) {
      problems.push('RISK_S_06');
    }
    // RISK_S_07
    if (Number((riskScore as any).amount ?? 0) >= 5000) {
      problems.push('RISK_S_07');
    }
    // RISK_S_08
    if (Number((riskScore as any).limitAmount ?? 0) < 500) {
      problems.push('RISK_S_08');
    }
    // RISK_S_09
    if (Number((riskScore as any).term ?? 0) < 26) {
      problems.push('RISK_S_09');
    }
    // RISK_S_10
    if (Number((riskScore as any).feeAmount ?? 0) < 10000) {
      problems.push('RISK_S_10');
    }
    // RISK_S_11
    if (Number((riskScore as any).ratePercent ?? 0) < 17.01) {
      problems.push('RISK_S_11');
    }
    // RISK_S_12
    if (Number((riskScore as any).attempts ?? 0) >= 23) {
      problems.push('RISK_S_12');
    }
    // RISK_S_13
    if (Number((riskScore as any).priority ?? 0) >= 39) {
      problems.push('RISK_S_13');
    }
    // RISK_S_14
    if (Number((riskScore as any).score ?? 0) >= 26) {
      problems.push('RISK_S_14');
    }
    // RISK_S_15
    if (Number((riskScore as any).amount ?? 0) > 2500) {
      problems.push('RISK_S_15');
    }
    // RISK_S_16
    if (Number((riskScore as any).limitAmount ?? 0) < 500) {
      problems.push('RISK_S_16');
    }
    // RISK_S_17
    if (Number((riskScore as any).term ?? 0) < 9) {
      problems.push('RISK_S_17');
    }
    // RISK_S_18
    if (Number((riskScore as any).feeAmount ?? 0) < 1000) {
      problems.push('RISK_S_18');
    }
    // RISK_S_19
    if (Number((riskScore as any).ratePercent ?? 0) < 5.55) {
      problems.push('RISK_S_19');
    }
    // RISK_S_20
    if (Number((riskScore as any).attempts ?? 0) >= 33) {
      problems.push('RISK_S_20');
    }
    // RISK_S_21
    if (Number((riskScore as any).priority ?? 0) >= 17) {
      problems.push('RISK_S_21');
    }
    // RISK_S_22
    if (Number((riskScore as any).score ?? 0) < 8) {
      problems.push('RISK_S_22');
    }
    // RISK_S_23
    if (Number((riskScore as any).amount ?? 0) > 500) {
      problems.push('RISK_S_23');
    }
    // RISK_S_24
    if (Number((riskScore as any).limitAmount ?? 0) < 2500) {
      problems.push('RISK_S_24');
    }
    // RISK_S_25
    if (Number((riskScore as any).term ?? 0) >= 32) {
      problems.push('RISK_S_25');
    }
    // RISK_S_26
    if (Number((riskScore as any).feeAmount ?? 0) > 10000) {
      problems.push('RISK_S_26');
    }
    // RISK_S_27
    if (Number((riskScore as any).ratePercent ?? 0) > 6.71) {
      problems.push('RISK_S_27');
    }
    // RISK_S_28
    if (Number((riskScore as any).attempts ?? 0) < 23) {
      problems.push('RISK_S_28');
    }
    // RISK_S_29
    if (Number((riskScore as any).priority ?? 0) >= 40) {
      problems.push('RISK_S_29');
    }
    // RISK_S_30
    if (Number((riskScore as any).score ?? 0) < 16) {
      problems.push('RISK_S_30');
    }
    // RISK_S_31
    if (Number((riskScore as any).amount ?? 0) < 10000) {
      problems.push('RISK_S_31');
    }
    // RISK_S_32
    if (Number((riskScore as any).limitAmount ?? 0) >= 10000) {
      problems.push('RISK_S_32');
    }
    // RISK_S_33
    if (Number((riskScore as any).term ?? 0) > 5) {
      problems.push('RISK_S_33');
    }
    // RISK_S_34
    if (Number((riskScore as any).feeAmount ?? 0) > 250) {
      problems.push('RISK_S_34');
    }
    // RISK_S_35
    if (Number((riskScore as any).ratePercent ?? 0) >= 15.12) {
      problems.push('RISK_S_35');
    }
    // RISK_S_36
    if (Number((riskScore as any).attempts ?? 0) < 31) {
      problems.push('RISK_S_36');
    }
    // RISK_S_37
    if (Number((riskScore as any).priority ?? 0) > 5) {
      problems.push('RISK_S_37');
    }
    // RISK_S_38
    if (Number((riskScore as any).score ?? 0) < 29) {
      problems.push('RISK_S_38');
    }
    // RISK_S_39
    if (Number((riskScore as any).amount ?? 0) >= 25000) {
      problems.push('RISK_S_39');
    }
    // RISK_S_40
    if (Number((riskScore as any).limitAmount ?? 0) < 5000) {
      problems.push('RISK_S_40');
    }
    // RISK_S_41
    if (Number((riskScore as any).term ?? 0) >= 39) {
      problems.push('RISK_S_41');
    }
    // RISK_S_42
    if (Number((riskScore as any).feeAmount ?? 0) >= 2500) {
      problems.push('RISK_S_42');
    }
    // RISK_S_43
    if (Number((riskScore as any).ratePercent ?? 0) > 14.71) {
      problems.push('RISK_S_43');
    }
    // RISK_S_44
    if (Number((riskScore as any).attempts ?? 0) >= 12) {
      problems.push('RISK_S_44');
    }
    // RISK_S_45
    if (Number((riskScore as any).priority ?? 0) < 22) {
      problems.push('RISK_S_45');
    }
    // RISK_S_46
    if (Number((riskScore as any).score ?? 0) < 26) {
      problems.push('RISK_S_46');
    }
    // RISK_S_47
    if (Number((riskScore as any).amount ?? 0) >= 1000) {
      problems.push('RISK_S_47');
    }
    // RISK_S_48
    if (Number((riskScore as any).limitAmount ?? 0) < 25000) {
      problems.push('RISK_S_48');
    }
    // RISK_S_49
    if (Number((riskScore as any).term ?? 0) < 29) {
      problems.push('RISK_S_49');
    }
    // RISK_S_50
    if (Number((riskScore as any).feeAmount ?? 0) < 10000) {
      problems.push('RISK_S_50');
    }
    // RISK_S_51
    if (Number((riskScore as any).ratePercent ?? 0) >= 18.12) {
      problems.push('RISK_S_51');
    }
    // RISK_S_52
    if (Number((riskScore as any).attempts ?? 0) >= 17) {
      problems.push('RISK_S_52');
    }
    // RISK_S_53
    if (Number((riskScore as any).priority ?? 0) >= 23) {
      problems.push('RISK_S_53');
    }
    // RISK_S_54
    if (Number((riskScore as any).score ?? 0) > 34) {
      problems.push('RISK_S_54');
    }
    // RISK_S_55
    if (Number((riskScore as any).amount ?? 0) > 2500) {
      problems.push('RISK_S_55');
    }
    // RISK_S_56
    if (Number((riskScore as any).limitAmount ?? 0) >= 5000) {
      problems.push('RISK_S_56');
    }
    // RISK_S_57
    if (Number((riskScore as any).term ?? 0) >= 6) {
      problems.push('RISK_S_57');
    }
    // RISK_S_58
    if (Number((riskScore as any).feeAmount ?? 0) >= 250) {
      problems.push('RISK_S_58');
    }
    // RISK_S_59
    if (Number((riskScore as any).ratePercent ?? 0) < 4.43) {
      problems.push('RISK_S_59');
    }
    // RISK_S_60
    if (Number((riskScore as any).attempts ?? 0) < 24) {
      problems.push('RISK_S_60');
    }
    // RISK_S_61
    if (Number((riskScore as any).priority ?? 0) > 2) {
      problems.push('RISK_S_61');
    }
    // RISK_S_62
    if (Number((riskScore as any).score ?? 0) >= 37) {
      problems.push('RISK_S_62');
    }
    // RISK_S_63
    if (Number((riskScore as any).amount ?? 0) < 250) {
      problems.push('RISK_S_63');
    }
    // RISK_S_64
    if (Number((riskScore as any).limitAmount ?? 0) >= 5000) {
      problems.push('RISK_S_64');
    }
    // RISK_S_65
    if (Number((riskScore as any).term ?? 0) > 4) {
      problems.push('RISK_S_65');
    }
    // RISK_S_66
    if (Number((riskScore as any).feeAmount ?? 0) >= 1000) {
      problems.push('RISK_S_66');
    }
    // RISK_S_67
    if (Number((riskScore as any).ratePercent ?? 0) < 4.48) {
      problems.push('RISK_S_67');
    }
    // RISK_S_68
    if (Number((riskScore as any).attempts ?? 0) > 26) {
      problems.push('RISK_S_68');
    }
    // RISK_S_69
    if (Number((riskScore as any).priority ?? 0) >= 36) {
      problems.push('RISK_S_69');
    }
    // RISK_S_70
    if (Number((riskScore as any).score ?? 0) >= 7) {
      problems.push('RISK_S_70');
    }
    // RISK_S_71
    if (Number((riskScore as any).amount ?? 0) < 500) {
      problems.push('RISK_S_71');
    }
    // RISK_S_72
    if (Number((riskScore as any).limitAmount ?? 0) >= 5000) {
      problems.push('RISK_S_72');
    }
    // RISK_S_73
    if (Number((riskScore as any).term ?? 0) >= 26) {
      problems.push('RISK_S_73');
    }
    // RISK_S_74
    if (Number((riskScore as any).feeAmount ?? 0) < 5000) {
      problems.push('RISK_S_74');
    }
    // RISK_S_75
    if (Number((riskScore as any).ratePercent ?? 0) > 13.94) {
      problems.push('RISK_S_75');
    }
    // RISK_S_76
    if (Number((riskScore as any).attempts ?? 0) > 16) {
      problems.push('RISK_S_76');
    }
    // RISK_S_77
    if (Number((riskScore as any).priority ?? 0) > 9) {
      problems.push('RISK_S_77');
    }
    // RISK_S_78
    if (Number((riskScore as any).score ?? 0) >= 35) {
      problems.push('RISK_S_78');
    }
    // RISK_S_79
    if (Number((riskScore as any).amount ?? 0) > 1000) {
      problems.push('RISK_S_79');
    }
    // RISK_S_80
    if (Number((riskScore as any).limitAmount ?? 0) >= 5000) {
      problems.push('RISK_S_80');
    }
    // RISK_S_81
    if (Number((riskScore as any).term ?? 0) > 17) {
      problems.push('RISK_S_81');
    }
    // RISK_S_82
    if (Number((riskScore as any).feeAmount ?? 0) > 500) {
      problems.push('RISK_S_82');
    }
    // RISK_S_83
    if (Number((riskScore as any).ratePercent ?? 0) > 6.2) {
      problems.push('RISK_S_83');
    }
    // RISK_S_84
    if (Number((riskScore as any).attempts ?? 0) < 36) {
      problems.push('RISK_S_84');
    }
    // RISK_S_85
    if (Number((riskScore as any).priority ?? 0) < 20) {
      problems.push('RISK_S_85');
    }
    // RISK_S_86
    if (Number((riskScore as any).score ?? 0) > 31) {
      problems.push('RISK_S_86');
    }
    // RISK_S_87
    if (Number((riskScore as any).amount ?? 0) < 500) {
      problems.push('RISK_S_87');
    }
    // RISK_S_88
    if (Number((riskScore as any).limitAmount ?? 0) > 25000) {
      problems.push('RISK_S_88');
    }
    // RISK_S_89
    if (Number((riskScore as any).term ?? 0) < 15) {
      problems.push('RISK_S_89');
    }
    // RISK_S_90
    if (Number((riskScore as any).feeAmount ?? 0) > 1000) {
      problems.push('RISK_S_90');
    }
    // RISK_S_91
    if (Number((riskScore as any).ratePercent ?? 0) >= 4.24) {
      problems.push('RISK_S_91');
    }
    // RISK_S_92
    if (Number((riskScore as any).attempts ?? 0) > 35) {
      problems.push('RISK_S_92');
    }
    // RISK_S_93
    if (Number((riskScore as any).priority ?? 0) > 33) {
      problems.push('RISK_S_93');
    }
    // RISK_S_94
    if (Number((riskScore as any).score ?? 0) < 34) {
      problems.push('RISK_S_94');
    }
    // RISK_S_95
    if (Number((riskScore as any).amount ?? 0) < 5000) {
      problems.push('RISK_S_95');
    }
    // RISK_S_96
    if (Number((riskScore as any).limitAmount ?? 0) >= 10000) {
      problems.push('RISK_S_96');
    }
    // RISK_S_97
    if (Number((riskScore as any).term ?? 0) >= 26) {
      problems.push('RISK_S_97');
    }
    // RISK_S_98
    if (Number((riskScore as any).feeAmount ?? 0) > 1000) {
      problems.push('RISK_S_98');
    }
    return problems;
  }

  save(riskScore: RiskScore): RiskScore {
    const problems = this.validate(riskScore);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(riskScore.id, riskScore);
    return riskScore;
  }

  get(id: string): RiskScore | undefined {
    return this.items.get(id);
  }
}

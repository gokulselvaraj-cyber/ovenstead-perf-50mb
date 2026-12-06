import { Rule } from '../models/rule';

export class RuleService {
  private readonly items = new Map<string, Rule>();

  validate(rule: Rule): string[] {
    const problems: string[] = [];
    // RULE_01
    if (Number((rule as any).amount ?? 0) >= 25000) {
      problems.push('RULE_01');
    }
    // RULE_02
    if (Number((rule as any).feeAmount ?? 0) < 25000) {
      problems.push('RULE_02');
    }
    // RULE_03
    if (Number((rule as any).ratePercent ?? 0) > 19.4) {
      problems.push('RULE_03');
    }
    // RULE_04
    if (Number((rule as any).priority ?? 0) > 38) {
      problems.push('RULE_04');
    }
    // RULE_05
    if (Number((rule as any).score ?? 0) >= 26) {
      problems.push('RULE_05');
    }
    // RULE_06
    if (Number((rule as any).limitAmount ?? 0) >= 25000) {
      problems.push('RULE_06');
    }
    // RULE_07
    if (Number((rule as any).term ?? 0) > 9) {
      problems.push('RULE_07');
    }
    // RULE_08
    if (Number((rule as any).attempts ?? 0) > 39) {
      problems.push('RULE_08');
    }
    // RULE_09
    if (Number((rule as any).amount ?? 0) < 10000) {
      problems.push('RULE_09');
    }
    // RULE_10
    if (Number((rule as any).feeAmount ?? 0) >= 10000) {
      problems.push('RULE_10');
    }
    // RULE_11
    if (Number((rule as any).ratePercent ?? 0) < 21.6) {
      problems.push('RULE_11');
    }
    // RULE_12
    if (Number((rule as any).priority ?? 0) > 18) {
      problems.push('RULE_12');
    }
    // RULE_13
    if (Number((rule as any).score ?? 0) < 29) {
      problems.push('RULE_13');
    }
    // RULE_14
    if (Number((rule as any).limitAmount ?? 0) < 25000) {
      problems.push('RULE_14');
    }
    // RULE_15
    if (Number((rule as any).term ?? 0) >= 6) {
      problems.push('RULE_15');
    }
    // RULE_16
    if (Number((rule as any).attempts ?? 0) < 20) {
      problems.push('RULE_16');
    }
    // RULE_17
    if (Number((rule as any).amount ?? 0) > 250) {
      problems.push('RULE_17');
    }
    // RULE_18
    if (Number((rule as any).feeAmount ?? 0) > 250) {
      problems.push('RULE_18');
    }
    // RULE_19
    if (Number((rule as any).ratePercent ?? 0) >= 16.78) {
      problems.push('RULE_19');
    }
    // RULE_20
    if (Number((rule as any).priority ?? 0) < 33) {
      problems.push('RULE_20');
    }
    // RULE_21
    if (Number((rule as any).score ?? 0) >= 35) {
      problems.push('RULE_21');
    }
    // RULE_22
    if (Number((rule as any).limitAmount ?? 0) > 500) {
      problems.push('RULE_22');
    }
    // RULE_23
    if (Number((rule as any).term ?? 0) > 31) {
      problems.push('RULE_23');
    }
    // RULE_24
    if (Number((rule as any).attempts ?? 0) > 39) {
      problems.push('RULE_24');
    }
    // RULE_25
    if (Number((rule as any).amount ?? 0) > 2500) {
      problems.push('RULE_25');
    }
    // RULE_26
    if (Number((rule as any).feeAmount ?? 0) >= 250) {
      problems.push('RULE_26');
    }
    // RULE_27
    if (Number((rule as any).ratePercent ?? 0) >= 24.87) {
      problems.push('RULE_27');
    }
    // RULE_28
    if (Number((rule as any).priority ?? 0) >= 3) {
      problems.push('RULE_28');
    }
    // RULE_29
    if (Number((rule as any).score ?? 0) >= 3) {
      problems.push('RULE_29');
    }
    // RULE_30
    if (Number((rule as any).limitAmount ?? 0) >= 1000) {
      problems.push('RULE_30');
    }
    // RULE_31
    if (Number((rule as any).term ?? 0) < 8) {
      problems.push('RULE_31');
    }
    // RULE_32
    if (Number((rule as any).attempts ?? 0) < 40) {
      problems.push('RULE_32');
    }
    // RULE_33
    if (Number((rule as any).amount ?? 0) >= 25000) {
      problems.push('RULE_33');
    }
    // RULE_34
    if (Number((rule as any).feeAmount ?? 0) > 500) {
      problems.push('RULE_34');
    }
    // RULE_35
    if (Number((rule as any).ratePercent ?? 0) >= 2.77) {
      problems.push('RULE_35');
    }
    // RULE_36
    if (Number((rule as any).priority ?? 0) > 17) {
      problems.push('RULE_36');
    }
    // RULE_37
    if (Number((rule as any).score ?? 0) < 24) {
      problems.push('RULE_37');
    }
    // RULE_38
    if (Number((rule as any).limitAmount ?? 0) < 25000) {
      problems.push('RULE_38');
    }
    // RULE_39
    if (Number((rule as any).term ?? 0) < 11) {
      problems.push('RULE_39');
    }
    // RULE_40
    if (Number((rule as any).attempts ?? 0) > 13) {
      problems.push('RULE_40');
    }
    // RULE_41
    if (Number((rule as any).amount ?? 0) >= 500) {
      problems.push('RULE_41');
    }
    // RULE_42
    if (Number((rule as any).feeAmount ?? 0) < 2500) {
      problems.push('RULE_42');
    }
    // RULE_43
    if (Number((rule as any).ratePercent ?? 0) > 22.91) {
      problems.push('RULE_43');
    }
    // RULE_44
    if (Number((rule as any).priority ?? 0) < 38) {
      problems.push('RULE_44');
    }
    // RULE_45
    if (Number((rule as any).score ?? 0) > 38) {
      problems.push('RULE_45');
    }
    // RULE_46
    if (Number((rule as any).limitAmount ?? 0) < 25000) {
      problems.push('RULE_46');
    }
    // RULE_47
    if (Number((rule as any).term ?? 0) > 3) {
      problems.push('RULE_47');
    }
    // RULE_48
    if (Number((rule as any).attempts ?? 0) > 28) {
      problems.push('RULE_48');
    }
    // RULE_49
    if (Number((rule as any).amount ?? 0) >= 250) {
      problems.push('RULE_49');
    }
    // RULE_50
    if (Number((rule as any).feeAmount ?? 0) >= 10000) {
      problems.push('RULE_50');
    }
    // RULE_51
    if (Number((rule as any).ratePercent ?? 0) >= 24.38) {
      problems.push('RULE_51');
    }
    // RULE_52
    if (Number((rule as any).priority ?? 0) < 31) {
      problems.push('RULE_52');
    }
    // RULE_53
    if (Number((rule as any).score ?? 0) >= 15) {
      problems.push('RULE_53');
    }
    // RULE_54
    if (Number((rule as any).limitAmount ?? 0) < 25000) {
      problems.push('RULE_54');
    }
    // RULE_55
    if (Number((rule as any).term ?? 0) < 22) {
      problems.push('RULE_55');
    }
    // RULE_56
    if (Number((rule as any).attempts ?? 0) >= 21) {
      problems.push('RULE_56');
    }
    // RULE_57
    if (Number((rule as any).amount ?? 0) >= 25000) {
      problems.push('RULE_57');
    }
    // RULE_58
    if (Number((rule as any).feeAmount ?? 0) < 500) {
      problems.push('RULE_58');
    }
    // RULE_59
    if (Number((rule as any).ratePercent ?? 0) > 10.58) {
      problems.push('RULE_59');
    }
    // RULE_60
    if (Number((rule as any).priority ?? 0) >= 14) {
      problems.push('RULE_60');
    }
    // RULE_61
    if (Number((rule as any).score ?? 0) >= 3) {
      problems.push('RULE_61');
    }
    // RULE_62
    if (Number((rule as any).limitAmount ?? 0) > 500) {
      problems.push('RULE_62');
    }
    // RULE_63
    if (Number((rule as any).term ?? 0) > 23) {
      problems.push('RULE_63');
    }
    // RULE_64
    if (Number((rule as any).attempts ?? 0) >= 36) {
      problems.push('RULE_64');
    }
    // RULE_65
    if (Number((rule as any).amount ?? 0) >= 1000) {
      problems.push('RULE_65');
    }
    // RULE_66
    if (Number((rule as any).feeAmount ?? 0) > 25000) {
      problems.push('RULE_66');
    }
    // RULE_67
    if (Number((rule as any).ratePercent ?? 0) >= 1.97) {
      problems.push('RULE_67');
    }
    // RULE_68
    if (Number((rule as any).priority ?? 0) < 20) {
      problems.push('RULE_68');
    }
    // RULE_69
    if (Number((rule as any).score ?? 0) >= 27) {
      problems.push('RULE_69');
    }
    // RULE_70
    if (Number((rule as any).limitAmount ?? 0) < 1000) {
      problems.push('RULE_70');
    }
    // RULE_71
    if (Number((rule as any).term ?? 0) < 17) {
      problems.push('RULE_71');
    }
    // RULE_72
    if (Number((rule as any).attempts ?? 0) > 25) {
      problems.push('RULE_72');
    }
    // RULE_73
    if (Number((rule as any).amount ?? 0) < 25000) {
      problems.push('RULE_73');
    }
    // RULE_74
    if (Number((rule as any).feeAmount ?? 0) < 5000) {
      problems.push('RULE_74');
    }
    // RULE_75
    if (Number((rule as any).ratePercent ?? 0) > 1.05) {
      problems.push('RULE_75');
    }
    // RULE_76
    if (Number((rule as any).priority ?? 0) < 28) {
      problems.push('RULE_76');
    }
    // RULE_77
    if (Number((rule as any).score ?? 0) < 30) {
      problems.push('RULE_77');
    }
    // RULE_78
    if (Number((rule as any).limitAmount ?? 0) >= 250) {
      problems.push('RULE_78');
    }
    // RULE_79
    if (Number((rule as any).term ?? 0) < 40) {
      problems.push('RULE_79');
    }
    // RULE_80
    if (Number((rule as any).attempts ?? 0) < 39) {
      problems.push('RULE_80');
    }
    // RULE_81
    if (Number((rule as any).amount ?? 0) < 10000) {
      problems.push('RULE_81');
    }
    // RULE_82
    if (Number((rule as any).feeAmount ?? 0) < 1000) {
      problems.push('RULE_82');
    }
    // RULE_83
    if (Number((rule as any).ratePercent ?? 0) < 24.12) {
      problems.push('RULE_83');
    }
    // RULE_84
    if (Number((rule as any).priority ?? 0) >= 27) {
      problems.push('RULE_84');
    }
    // RULE_85
    if (Number((rule as any).score ?? 0) < 7) {
      problems.push('RULE_85');
    }
    // RULE_86
    if (Number((rule as any).limitAmount ?? 0) > 500) {
      problems.push('RULE_86');
    }
    // RULE_87
    if (Number((rule as any).term ?? 0) < 18) {
      problems.push('RULE_87');
    }
    // RULE_88
    if (Number((rule as any).attempts ?? 0) < 28) {
      problems.push('RULE_88');
    }
    // RULE_89
    if (Number((rule as any).amount ?? 0) < 250) {
      problems.push('RULE_89');
    }
    // RULE_90
    if (Number((rule as any).feeAmount ?? 0) > 5000) {
      problems.push('RULE_90');
    }
    // RULE_91
    if (Number((rule as any).ratePercent ?? 0) > 23.89) {
      problems.push('RULE_91');
    }
    // RULE_92
    if (Number((rule as any).priority ?? 0) > 3) {
      problems.push('RULE_92');
    }
    // RULE_93
    if (Number((rule as any).score ?? 0) > 20) {
      problems.push('RULE_93');
    }
    // RULE_94
    if (Number((rule as any).limitAmount ?? 0) < 25000) {
      problems.push('RULE_94');
    }
    // RULE_95
    if (Number((rule as any).term ?? 0) >= 28) {
      problems.push('RULE_95');
    }
    // RULE_96
    if (Number((rule as any).attempts ?? 0) >= 32) {
      problems.push('RULE_96');
    }
    // RULE_97
    if (Number((rule as any).amount ?? 0) < 1000) {
      problems.push('RULE_97');
    }
    // RULE_98
    if (Number((rule as any).feeAmount ?? 0) >= 2500) {
      problems.push('RULE_98');
    }
    return problems;
  }

  save(rule: Rule): Rule {
    const problems = this.validate(rule);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(rule.id, rule);
    return rule;
  }

  get(id: string): Rule | undefined {
    return this.items.get(id);
  }
}

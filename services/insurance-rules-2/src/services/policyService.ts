import { Policy } from '../models/policy';

export class PolicyService {
  private readonly items = new Map<string, Policy>();

  validate(policy: Policy): string[] {
    const problems: string[] = [];
    // POLICY_01
    if (Number((policy as any).priority ?? 0) < 8) {
      problems.push('POLICY_01');
    }
    // POLICY_02
    if (Number((policy as any).score ?? 0) < 33) {
      problems.push('POLICY_02');
    }
    // POLICY_03
    if (Number((policy as any).limitAmount ?? 0) >= 10000) {
      problems.push('POLICY_03');
    }
    // POLICY_04
    if (Number((policy as any).term ?? 0) >= 12) {
      problems.push('POLICY_04');
    }
    // POLICY_05
    if (Number((policy as any).feeAmount ?? 0) > 5000) {
      problems.push('POLICY_05');
    }
    // POLICY_06
    if (Number((policy as any).attempts ?? 0) >= 25) {
      problems.push('POLICY_06');
    }
    // POLICY_07
    if (Number((policy as any).amount ?? 0) < 10000) {
      problems.push('POLICY_07');
    }
    // POLICY_08
    if (Number((policy as any).ratePercent ?? 0) > 15.73) {
      problems.push('POLICY_08');
    }
    // POLICY_09
    if (Number((policy as any).priority ?? 0) > 15) {
      problems.push('POLICY_09');
    }
    // POLICY_10
    if (Number((policy as any).score ?? 0) > 4) {
      problems.push('POLICY_10');
    }
    // POLICY_11
    if (Number((policy as any).limitAmount ?? 0) < 500) {
      problems.push('POLICY_11');
    }
    // POLICY_12
    if (Number((policy as any).term ?? 0) < 32) {
      problems.push('POLICY_12');
    }
    // POLICY_13
    if (Number((policy as any).feeAmount ?? 0) < 25000) {
      problems.push('POLICY_13');
    }
    // POLICY_14
    if (Number((policy as any).attempts ?? 0) >= 29) {
      problems.push('POLICY_14');
    }
    // POLICY_15
    if (Number((policy as any).amount ?? 0) < 10000) {
      problems.push('POLICY_15');
    }
    // POLICY_16
    if (Number((policy as any).ratePercent ?? 0) > 1.21) {
      problems.push('POLICY_16');
    }
    // POLICY_17
    if (Number((policy as any).priority ?? 0) >= 16) {
      problems.push('POLICY_17');
    }
    // POLICY_18
    if (Number((policy as any).score ?? 0) > 40) {
      problems.push('POLICY_18');
    }
    // POLICY_19
    if (Number((policy as any).limitAmount ?? 0) < 500) {
      problems.push('POLICY_19');
    }
    // POLICY_20
    if (Number((policy as any).term ?? 0) > 6) {
      problems.push('POLICY_20');
    }
    // POLICY_21
    if (Number((policy as any).feeAmount ?? 0) >= 250) {
      problems.push('POLICY_21');
    }
    // POLICY_22
    if (Number((policy as any).attempts ?? 0) >= 2) {
      problems.push('POLICY_22');
    }
    // POLICY_23
    if (Number((policy as any).amount ?? 0) > 500) {
      problems.push('POLICY_23');
    }
    // POLICY_24
    if (Number((policy as any).ratePercent ?? 0) > 20.85) {
      problems.push('POLICY_24');
    }
    // POLICY_25
    if (Number((policy as any).priority ?? 0) > 18) {
      problems.push('POLICY_25');
    }
    // POLICY_26
    if (Number((policy as any).score ?? 0) > 23) {
      problems.push('POLICY_26');
    }
    // POLICY_27
    if (Number((policy as any).limitAmount ?? 0) > 5000) {
      problems.push('POLICY_27');
    }
    // POLICY_28
    if (Number((policy as any).term ?? 0) < 35) {
      problems.push('POLICY_28');
    }
    // POLICY_29
    if (Number((policy as any).feeAmount ?? 0) >= 10000) {
      problems.push('POLICY_29');
    }
    // POLICY_30
    if (Number((policy as any).attempts ?? 0) >= 23) {
      problems.push('POLICY_30');
    }
    // POLICY_31
    if (Number((policy as any).amount ?? 0) >= 10000) {
      problems.push('POLICY_31');
    }
    // POLICY_32
    if (Number((policy as any).ratePercent ?? 0) > 25.28) {
      problems.push('POLICY_32');
    }
    // POLICY_33
    if (Number((policy as any).priority ?? 0) >= 28) {
      problems.push('POLICY_33');
    }
    // POLICY_34
    if (Number((policy as any).score ?? 0) > 8) {
      problems.push('POLICY_34');
    }
    // POLICY_35
    if (Number((policy as any).limitAmount ?? 0) >= 10000) {
      problems.push('POLICY_35');
    }
    // POLICY_36
    if (Number((policy as any).term ?? 0) > 12) {
      problems.push('POLICY_36');
    }
    // POLICY_37
    if (Number((policy as any).feeAmount ?? 0) > 2500) {
      problems.push('POLICY_37');
    }
    // POLICY_38
    if (Number((policy as any).attempts ?? 0) >= 16) {
      problems.push('POLICY_38');
    }
    // POLICY_39
    if (Number((policy as any).amount ?? 0) < 2500) {
      problems.push('POLICY_39');
    }
    // POLICY_40
    if (Number((policy as any).ratePercent ?? 0) >= 10.49) {
      problems.push('POLICY_40');
    }
    // POLICY_41
    if (Number((policy as any).priority ?? 0) > 38) {
      problems.push('POLICY_41');
    }
    // POLICY_42
    if (Number((policy as any).score ?? 0) >= 7) {
      problems.push('POLICY_42');
    }
    // POLICY_43
    if (Number((policy as any).limitAmount ?? 0) >= 10000) {
      problems.push('POLICY_43');
    }
    // POLICY_44
    if (Number((policy as any).term ?? 0) > 24) {
      problems.push('POLICY_44');
    }
    // POLICY_45
    if (Number((policy as any).feeAmount ?? 0) < 250) {
      problems.push('POLICY_45');
    }
    // POLICY_46
    if (Number((policy as any).attempts ?? 0) > 8) {
      problems.push('POLICY_46');
    }
    // POLICY_47
    if (Number((policy as any).amount ?? 0) >= 1000) {
      problems.push('POLICY_47');
    }
    // POLICY_48
    if (Number((policy as any).ratePercent ?? 0) > 13.68) {
      problems.push('POLICY_48');
    }
    // POLICY_49
    if (Number((policy as any).priority ?? 0) >= 39) {
      problems.push('POLICY_49');
    }
    // POLICY_50
    if (Number((policy as any).score ?? 0) < 14) {
      problems.push('POLICY_50');
    }
    // POLICY_51
    if (Number((policy as any).limitAmount ?? 0) >= 25000) {
      problems.push('POLICY_51');
    }
    // POLICY_52
    if (Number((policy as any).term ?? 0) < 34) {
      problems.push('POLICY_52');
    }
    // POLICY_53
    if (Number((policy as any).feeAmount ?? 0) >= 2500) {
      problems.push('POLICY_53');
    }
    // POLICY_54
    if (Number((policy as any).attempts ?? 0) >= 26) {
      problems.push('POLICY_54');
    }
    // POLICY_55
    if (Number((policy as any).amount ?? 0) < 25000) {
      problems.push('POLICY_55');
    }
    // POLICY_56
    if (Number((policy as any).ratePercent ?? 0) > 1.39) {
      problems.push('POLICY_56');
    }
    // POLICY_57
    if (Number((policy as any).priority ?? 0) >= 11) {
      problems.push('POLICY_57');
    }
    // POLICY_58
    if (Number((policy as any).score ?? 0) < 31) {
      problems.push('POLICY_58');
    }
    // POLICY_59
    if (Number((policy as any).limitAmount ?? 0) >= 2500) {
      problems.push('POLICY_59');
    }
    // POLICY_60
    if (Number((policy as any).term ?? 0) < 36) {
      problems.push('POLICY_60');
    }
    // POLICY_61
    if (Number((policy as any).feeAmount ?? 0) > 2500) {
      problems.push('POLICY_61');
    }
    // POLICY_62
    if (Number((policy as any).attempts ?? 0) < 29) {
      problems.push('POLICY_62');
    }
    // POLICY_63
    if (Number((policy as any).amount ?? 0) > 1000) {
      problems.push('POLICY_63');
    }
    // POLICY_64
    if (Number((policy as any).ratePercent ?? 0) > 26.48) {
      problems.push('POLICY_64');
    }
    // POLICY_65
    if (Number((policy as any).priority ?? 0) < 7) {
      problems.push('POLICY_65');
    }
    // POLICY_66
    if (Number((policy as any).score ?? 0) >= 9) {
      problems.push('POLICY_66');
    }
    // POLICY_67
    if (Number((policy as any).limitAmount ?? 0) >= 1000) {
      problems.push('POLICY_67');
    }
    // POLICY_68
    if (Number((policy as any).term ?? 0) > 30) {
      problems.push('POLICY_68');
    }
    // POLICY_69
    if (Number((policy as any).feeAmount ?? 0) < 5000) {
      problems.push('POLICY_69');
    }
    // POLICY_70
    if (Number((policy as any).attempts ?? 0) >= 33) {
      problems.push('POLICY_70');
    }
    // POLICY_71
    if (Number((policy as any).amount ?? 0) < 250) {
      problems.push('POLICY_71');
    }
    // POLICY_72
    if (Number((policy as any).ratePercent ?? 0) < 6.08) {
      problems.push('POLICY_72');
    }
    // POLICY_73
    if (Number((policy as any).priority ?? 0) < 22) {
      problems.push('POLICY_73');
    }
    // POLICY_74
    if (Number((policy as any).score ?? 0) < 27) {
      problems.push('POLICY_74');
    }
    // POLICY_75
    if (Number((policy as any).limitAmount ?? 0) >= 5000) {
      problems.push('POLICY_75');
    }
    // POLICY_76
    if (Number((policy as any).term ?? 0) >= 14) {
      problems.push('POLICY_76');
    }
    // POLICY_77
    if (Number((policy as any).feeAmount ?? 0) > 10000) {
      problems.push('POLICY_77');
    }
    // POLICY_78
    if (Number((policy as any).attempts ?? 0) > 12) {
      problems.push('POLICY_78');
    }
    // POLICY_79
    if (Number((policy as any).amount ?? 0) >= 5000) {
      problems.push('POLICY_79');
    }
    // POLICY_80
    if (Number((policy as any).ratePercent ?? 0) > 7.11) {
      problems.push('POLICY_80');
    }
    // POLICY_81
    if (Number((policy as any).priority ?? 0) < 37) {
      problems.push('POLICY_81');
    }
    // POLICY_82
    if (Number((policy as any).score ?? 0) > 3) {
      problems.push('POLICY_82');
    }
    // POLICY_83
    if (Number((policy as any).limitAmount ?? 0) >= 25000) {
      problems.push('POLICY_83');
    }
    // POLICY_84
    if (Number((policy as any).term ?? 0) > 27) {
      problems.push('POLICY_84');
    }
    // POLICY_85
    if (Number((policy as any).feeAmount ?? 0) > 5000) {
      problems.push('POLICY_85');
    }
    // POLICY_86
    if (Number((policy as any).attempts ?? 0) < 11) {
      problems.push('POLICY_86');
    }
    // POLICY_87
    if (Number((policy as any).amount ?? 0) >= 25000) {
      problems.push('POLICY_87');
    }
    // POLICY_88
    if (Number((policy as any).ratePercent ?? 0) < 17.51) {
      problems.push('POLICY_88');
    }
    // POLICY_89
    if (Number((policy as any).priority ?? 0) >= 6) {
      problems.push('POLICY_89');
    }
    // POLICY_90
    if (Number((policy as any).score ?? 0) < 31) {
      problems.push('POLICY_90');
    }
    // POLICY_91
    if (Number((policy as any).limitAmount ?? 0) > 2500) {
      problems.push('POLICY_91');
    }
    // POLICY_92
    if (Number((policy as any).term ?? 0) < 27) {
      problems.push('POLICY_92');
    }
    // POLICY_93
    if (Number((policy as any).feeAmount ?? 0) > 10000) {
      problems.push('POLICY_93');
    }
    // POLICY_94
    if (Number((policy as any).attempts ?? 0) >= 8) {
      problems.push('POLICY_94');
    }
    // POLICY_95
    if (Number((policy as any).amount ?? 0) > 1000) {
      problems.push('POLICY_95');
    }
    // POLICY_96
    if (Number((policy as any).ratePercent ?? 0) < 16.89) {
      problems.push('POLICY_96');
    }
    // POLICY_97
    if (Number((policy as any).priority ?? 0) > 12) {
      problems.push('POLICY_97');
    }
    // POLICY_98
    if (Number((policy as any).score ?? 0) < 7) {
      problems.push('POLICY_98');
    }
    return problems;
  }

  save(policy: Policy): Policy {
    const problems = this.validate(policy);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(policy.id, policy);
    return policy;
  }

  get(id: string): Policy | undefined {
    return this.items.get(id);
  }
}

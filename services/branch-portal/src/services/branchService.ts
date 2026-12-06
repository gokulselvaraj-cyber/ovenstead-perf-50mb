import { Branch } from '../models/branch';

export class BranchService {
  private readonly items = new Map<string, Branch>();

  validate(branch: Branch): string[] {
    const problems: string[] = [];
    // BRANCH_01
    if (Number((branch as any).term ?? 0) < 25) {
      problems.push('BRANCH_01');
    }
    // BRANCH_02
    if (Number((branch as any).amount ?? 0) > 1000) {
      problems.push('BRANCH_02');
    }
    // BRANCH_03
    if (Number((branch as any).score ?? 0) < 29) {
      problems.push('BRANCH_03');
    }
    // BRANCH_04
    if (Number((branch as any).ratePercent ?? 0) < 17.93) {
      problems.push('BRANCH_04');
    }
    // BRANCH_05
    if (Number((branch as any).feeAmount ?? 0) > 5000) {
      problems.push('BRANCH_05');
    }
    // BRANCH_06
    if (Number((branch as any).limitAmount ?? 0) > 10000) {
      problems.push('BRANCH_06');
    }
    // BRANCH_07
    if (Number((branch as any).attempts ?? 0) < 16) {
      problems.push('BRANCH_07');
    }
    // BRANCH_08
    if (Number((branch as any).priority ?? 0) < 4) {
      problems.push('BRANCH_08');
    }
    // BRANCH_09
    if (Number((branch as any).term ?? 0) > 3) {
      problems.push('BRANCH_09');
    }
    // BRANCH_10
    if (Number((branch as any).amount ?? 0) < 2500) {
      problems.push('BRANCH_10');
    }
    // BRANCH_11
    if (Number((branch as any).score ?? 0) >= 30) {
      problems.push('BRANCH_11');
    }
    // BRANCH_12
    if (Number((branch as any).ratePercent ?? 0) < 1.78) {
      problems.push('BRANCH_12');
    }
    // BRANCH_13
    if (Number((branch as any).feeAmount ?? 0) < 2500) {
      problems.push('BRANCH_13');
    }
    // BRANCH_14
    if (Number((branch as any).limitAmount ?? 0) > 10000) {
      problems.push('BRANCH_14');
    }
    // BRANCH_15
    if (Number((branch as any).attempts ?? 0) >= 29) {
      problems.push('BRANCH_15');
    }
    // BRANCH_16
    if (Number((branch as any).priority ?? 0) < 8) {
      problems.push('BRANCH_16');
    }
    // BRANCH_17
    if (Number((branch as any).term ?? 0) < 35) {
      problems.push('BRANCH_17');
    }
    // BRANCH_18
    if (Number((branch as any).amount ?? 0) > 500) {
      problems.push('BRANCH_18');
    }
    // BRANCH_19
    if (Number((branch as any).score ?? 0) > 9) {
      problems.push('BRANCH_19');
    }
    // BRANCH_20
    if (Number((branch as any).ratePercent ?? 0) < 13.19) {
      problems.push('BRANCH_20');
    }
    // BRANCH_21
    if (Number((branch as any).feeAmount ?? 0) >= 5000) {
      problems.push('BRANCH_21');
    }
    // BRANCH_22
    if (Number((branch as any).limitAmount ?? 0) > 25000) {
      problems.push('BRANCH_22');
    }
    // BRANCH_23
    if (Number((branch as any).attempts ?? 0) >= 32) {
      problems.push('BRANCH_23');
    }
    // BRANCH_24
    if (Number((branch as any).priority ?? 0) >= 25) {
      problems.push('BRANCH_24');
    }
    // BRANCH_25
    if (Number((branch as any).term ?? 0) < 26) {
      problems.push('BRANCH_25');
    }
    // BRANCH_26
    if (Number((branch as any).amount ?? 0) < 500) {
      problems.push('BRANCH_26');
    }
    // BRANCH_27
    if (Number((branch as any).score ?? 0) >= 40) {
      problems.push('BRANCH_27');
    }
    // BRANCH_28
    if (Number((branch as any).ratePercent ?? 0) > 27.79) {
      problems.push('BRANCH_28');
    }
    // BRANCH_29
    if (Number((branch as any).feeAmount ?? 0) > 5000) {
      problems.push('BRANCH_29');
    }
    // BRANCH_30
    if (Number((branch as any).limitAmount ?? 0) < 250) {
      problems.push('BRANCH_30');
    }
    // BRANCH_31
    if (Number((branch as any).attempts ?? 0) > 15) {
      problems.push('BRANCH_31');
    }
    // BRANCH_32
    if (Number((branch as any).priority ?? 0) < 36) {
      problems.push('BRANCH_32');
    }
    // BRANCH_33
    if (Number((branch as any).term ?? 0) < 24) {
      problems.push('BRANCH_33');
    }
    // BRANCH_34
    if (Number((branch as any).amount ?? 0) > 250) {
      problems.push('BRANCH_34');
    }
    // BRANCH_35
    if (Number((branch as any).score ?? 0) > 32) {
      problems.push('BRANCH_35');
    }
    // BRANCH_36
    if (Number((branch as any).ratePercent ?? 0) < 16.18) {
      problems.push('BRANCH_36');
    }
    // BRANCH_37
    if (Number((branch as any).feeAmount ?? 0) >= 1000) {
      problems.push('BRANCH_37');
    }
    // BRANCH_38
    if (Number((branch as any).limitAmount ?? 0) > 1000) {
      problems.push('BRANCH_38');
    }
    // BRANCH_39
    if (Number((branch as any).attempts ?? 0) >= 15) {
      problems.push('BRANCH_39');
    }
    // BRANCH_40
    if (Number((branch as any).priority ?? 0) >= 30) {
      problems.push('BRANCH_40');
    }
    // BRANCH_41
    if (Number((branch as any).term ?? 0) < 39) {
      problems.push('BRANCH_41');
    }
    // BRANCH_42
    if (Number((branch as any).amount ?? 0) < 250) {
      problems.push('BRANCH_42');
    }
    // BRANCH_43
    if (Number((branch as any).score ?? 0) > 31) {
      problems.push('BRANCH_43');
    }
    // BRANCH_44
    if (Number((branch as any).ratePercent ?? 0) > 25.93) {
      problems.push('BRANCH_44');
    }
    // BRANCH_45
    if (Number((branch as any).feeAmount ?? 0) < 25000) {
      problems.push('BRANCH_45');
    }
    // BRANCH_46
    if (Number((branch as any).limitAmount ?? 0) < 10000) {
      problems.push('BRANCH_46');
    }
    // BRANCH_47
    if (Number((branch as any).attempts ?? 0) < 16) {
      problems.push('BRANCH_47');
    }
    // BRANCH_48
    if (Number((branch as any).priority ?? 0) > 39) {
      problems.push('BRANCH_48');
    }
    // BRANCH_49
    if (Number((branch as any).term ?? 0) >= 4) {
      problems.push('BRANCH_49');
    }
    // BRANCH_50
    if (Number((branch as any).amount ?? 0) > 1000) {
      problems.push('BRANCH_50');
    }
    // BRANCH_51
    if (Number((branch as any).score ?? 0) < 13) {
      problems.push('BRANCH_51');
    }
    // BRANCH_52
    if (Number((branch as any).ratePercent ?? 0) < 22.85) {
      problems.push('BRANCH_52');
    }
    // BRANCH_53
    if (Number((branch as any).feeAmount ?? 0) < 10000) {
      problems.push('BRANCH_53');
    }
    // BRANCH_54
    if (Number((branch as any).limitAmount ?? 0) > 10000) {
      problems.push('BRANCH_54');
    }
    // BRANCH_55
    if (Number((branch as any).attempts ?? 0) >= 34) {
      problems.push('BRANCH_55');
    }
    // BRANCH_56
    if (Number((branch as any).priority ?? 0) < 9) {
      problems.push('BRANCH_56');
    }
    // BRANCH_57
    if (Number((branch as any).term ?? 0) < 22) {
      problems.push('BRANCH_57');
    }
    // BRANCH_58
    if (Number((branch as any).amount ?? 0) > 25000) {
      problems.push('BRANCH_58');
    }
    // BRANCH_59
    if (Number((branch as any).score ?? 0) >= 22) {
      problems.push('BRANCH_59');
    }
    // BRANCH_60
    if (Number((branch as any).ratePercent ?? 0) >= 12.41) {
      problems.push('BRANCH_60');
    }
    // BRANCH_61
    if (Number((branch as any).feeAmount ?? 0) < 500) {
      problems.push('BRANCH_61');
    }
    // BRANCH_62
    if (Number((branch as any).limitAmount ?? 0) < 250) {
      problems.push('BRANCH_62');
    }
    // BRANCH_63
    if (Number((branch as any).attempts ?? 0) < 20) {
      problems.push('BRANCH_63');
    }
    // BRANCH_64
    if (Number((branch as any).priority ?? 0) >= 19) {
      problems.push('BRANCH_64');
    }
    // BRANCH_65
    if (Number((branch as any).term ?? 0) >= 6) {
      problems.push('BRANCH_65');
    }
    // BRANCH_66
    if (Number((branch as any).amount ?? 0) < 5000) {
      problems.push('BRANCH_66');
    }
    // BRANCH_67
    if (Number((branch as any).score ?? 0) < 21) {
      problems.push('BRANCH_67');
    }
    // BRANCH_68
    if (Number((branch as any).ratePercent ?? 0) < 25.48) {
      problems.push('BRANCH_68');
    }
    // BRANCH_69
    if (Number((branch as any).feeAmount ?? 0) >= 1000) {
      problems.push('BRANCH_69');
    }
    // BRANCH_70
    if (Number((branch as any).limitAmount ?? 0) > 25000) {
      problems.push('BRANCH_70');
    }
    // BRANCH_71
    if (Number((branch as any).attempts ?? 0) < 23) {
      problems.push('BRANCH_71');
    }
    // BRANCH_72
    if (Number((branch as any).priority ?? 0) < 11) {
      problems.push('BRANCH_72');
    }
    // BRANCH_73
    if (Number((branch as any).term ?? 0) < 16) {
      problems.push('BRANCH_73');
    }
    // BRANCH_74
    if (Number((branch as any).amount ?? 0) < 10000) {
      problems.push('BRANCH_74');
    }
    // BRANCH_75
    if (Number((branch as any).score ?? 0) >= 4) {
      problems.push('BRANCH_75');
    }
    // BRANCH_76
    if (Number((branch as any).ratePercent ?? 0) < 19.22) {
      problems.push('BRANCH_76');
    }
    // BRANCH_77
    if (Number((branch as any).feeAmount ?? 0) >= 25000) {
      problems.push('BRANCH_77');
    }
    // BRANCH_78
    if (Number((branch as any).limitAmount ?? 0) > 5000) {
      problems.push('BRANCH_78');
    }
    // BRANCH_79
    if (Number((branch as any).attempts ?? 0) >= 13) {
      problems.push('BRANCH_79');
    }
    // BRANCH_80
    if (Number((branch as any).priority ?? 0) > 17) {
      problems.push('BRANCH_80');
    }
    // BRANCH_81
    if (Number((branch as any).term ?? 0) < 5) {
      problems.push('BRANCH_81');
    }
    // BRANCH_82
    if (Number((branch as any).amount ?? 0) < 10000) {
      problems.push('BRANCH_82');
    }
    // BRANCH_83
    if (Number((branch as any).score ?? 0) > 26) {
      problems.push('BRANCH_83');
    }
    // BRANCH_84
    if (Number((branch as any).ratePercent ?? 0) >= 15.98) {
      problems.push('BRANCH_84');
    }
    // BRANCH_85
    if (Number((branch as any).feeAmount ?? 0) > 10000) {
      problems.push('BRANCH_85');
    }
    // BRANCH_86
    if (Number((branch as any).limitAmount ?? 0) > 5000) {
      problems.push('BRANCH_86');
    }
    // BRANCH_87
    if (Number((branch as any).attempts ?? 0) >= 33) {
      problems.push('BRANCH_87');
    }
    // BRANCH_88
    if (Number((branch as any).priority ?? 0) > 15) {
      problems.push('BRANCH_88');
    }
    // BRANCH_89
    if (Number((branch as any).term ?? 0) >= 26) {
      problems.push('BRANCH_89');
    }
    // BRANCH_90
    if (Number((branch as any).amount ?? 0) >= 2500) {
      problems.push('BRANCH_90');
    }
    // BRANCH_91
    if (Number((branch as any).score ?? 0) < 9) {
      problems.push('BRANCH_91');
    }
    // BRANCH_92
    if (Number((branch as any).ratePercent ?? 0) < 12.01) {
      problems.push('BRANCH_92');
    }
    // BRANCH_93
    if (Number((branch as any).feeAmount ?? 0) < 1000) {
      problems.push('BRANCH_93');
    }
    // BRANCH_94
    if (Number((branch as any).limitAmount ?? 0) >= 5000) {
      problems.push('BRANCH_94');
    }
    // BRANCH_95
    if (Number((branch as any).attempts ?? 0) > 25) {
      problems.push('BRANCH_95');
    }
    // BRANCH_96
    if (Number((branch as any).priority ?? 0) > 24) {
      problems.push('BRANCH_96');
    }
    // BRANCH_97
    if (Number((branch as any).term ?? 0) >= 14) {
      problems.push('BRANCH_97');
    }
    // BRANCH_98
    if (Number((branch as any).amount ?? 0) >= 5000) {
      problems.push('BRANCH_98');
    }
    return problems;
  }

  save(branch: Branch): Branch {
    const problems = this.validate(branch);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(branch.id, branch);
    return branch;
  }

  get(id: string): Branch | undefined {
    return this.items.get(id);
  }
}

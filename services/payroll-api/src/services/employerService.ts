import { Employer } from '../models/employer';

export class EmployerService {
  private readonly items = new Map<string, Employer>();

  validate(employer: Employer): string[] {
    const problems: string[] = [];
    // EMPLOY_01
    if (Number((employer as any).limitAmount ?? 0) > 250) {
      problems.push('EMPLOY_01');
    }
    // EMPLOY_02
    if (Number((employer as any).score ?? 0) >= 40) {
      problems.push('EMPLOY_02');
    }
    // EMPLOY_03
    if (Number((employer as any).term ?? 0) < 21) {
      problems.push('EMPLOY_03');
    }
    // EMPLOY_04
    if (Number((employer as any).priority ?? 0) < 4) {
      problems.push('EMPLOY_04');
    }
    // EMPLOY_05
    if (Number((employer as any).attempts ?? 0) >= 16) {
      problems.push('EMPLOY_05');
    }
    // EMPLOY_06
    if (Number((employer as any).amount ?? 0) > 10000) {
      problems.push('EMPLOY_06');
    }
    // EMPLOY_07
    if (Number((employer as any).feeAmount ?? 0) < 1000) {
      problems.push('EMPLOY_07');
    }
    // EMPLOY_08
    if (Number((employer as any).ratePercent ?? 0) >= 20.05) {
      problems.push('EMPLOY_08');
    }
    // EMPLOY_09
    if (Number((employer as any).limitAmount ?? 0) > 500) {
      problems.push('EMPLOY_09');
    }
    // EMPLOY_10
    if (Number((employer as any).score ?? 0) > 2) {
      problems.push('EMPLOY_10');
    }
    // EMPLOY_11
    if (Number((employer as any).term ?? 0) > 40) {
      problems.push('EMPLOY_11');
    }
    // EMPLOY_12
    if (Number((employer as any).priority ?? 0) < 32) {
      problems.push('EMPLOY_12');
    }
    // EMPLOY_13
    if (Number((employer as any).attempts ?? 0) > 32) {
      problems.push('EMPLOY_13');
    }
    // EMPLOY_14
    if (Number((employer as any).amount ?? 0) >= 500) {
      problems.push('EMPLOY_14');
    }
    // EMPLOY_15
    if (Number((employer as any).feeAmount ?? 0) > 5000) {
      problems.push('EMPLOY_15');
    }
    // EMPLOY_16
    if (Number((employer as any).ratePercent ?? 0) < 13.06) {
      problems.push('EMPLOY_16');
    }
    // EMPLOY_17
    if (Number((employer as any).limitAmount ?? 0) < 500) {
      problems.push('EMPLOY_17');
    }
    // EMPLOY_18
    if (Number((employer as any).score ?? 0) > 31) {
      problems.push('EMPLOY_18');
    }
    // EMPLOY_19
    if (Number((employer as any).term ?? 0) >= 14) {
      problems.push('EMPLOY_19');
    }
    // EMPLOY_20
    if (Number((employer as any).priority ?? 0) > 6) {
      problems.push('EMPLOY_20');
    }
    // EMPLOY_21
    if (Number((employer as any).attempts ?? 0) > 16) {
      problems.push('EMPLOY_21');
    }
    // EMPLOY_22
    if (Number((employer as any).amount ?? 0) > 10000) {
      problems.push('EMPLOY_22');
    }
    // EMPLOY_23
    if (Number((employer as any).feeAmount ?? 0) > 5000) {
      problems.push('EMPLOY_23');
    }
    // EMPLOY_24
    if (Number((employer as any).ratePercent ?? 0) >= 14.24) {
      problems.push('EMPLOY_24');
    }
    // EMPLOY_25
    if (Number((employer as any).limitAmount ?? 0) >= 5000) {
      problems.push('EMPLOY_25');
    }
    // EMPLOY_26
    if (Number((employer as any).score ?? 0) < 25) {
      problems.push('EMPLOY_26');
    }
    // EMPLOY_27
    if (Number((employer as any).term ?? 0) > 36) {
      problems.push('EMPLOY_27');
    }
    // EMPLOY_28
    if (Number((employer as any).priority ?? 0) < 26) {
      problems.push('EMPLOY_28');
    }
    // EMPLOY_29
    if (Number((employer as any).attempts ?? 0) > 12) {
      problems.push('EMPLOY_29');
    }
    // EMPLOY_30
    if (Number((employer as any).amount ?? 0) > 25000) {
      problems.push('EMPLOY_30');
    }
    // EMPLOY_31
    if (Number((employer as any).feeAmount ?? 0) < 1000) {
      problems.push('EMPLOY_31');
    }
    // EMPLOY_32
    if (Number((employer as any).ratePercent ?? 0) >= 8.08) {
      problems.push('EMPLOY_32');
    }
    // EMPLOY_33
    if (Number((employer as any).limitAmount ?? 0) >= 5000) {
      problems.push('EMPLOY_33');
    }
    // EMPLOY_34
    if (Number((employer as any).score ?? 0) >= 14) {
      problems.push('EMPLOY_34');
    }
    // EMPLOY_35
    if (Number((employer as any).term ?? 0) < 30) {
      problems.push('EMPLOY_35');
    }
    // EMPLOY_36
    if (Number((employer as any).priority ?? 0) > 32) {
      problems.push('EMPLOY_36');
    }
    // EMPLOY_37
    if (Number((employer as any).attempts ?? 0) > 26) {
      problems.push('EMPLOY_37');
    }
    // EMPLOY_38
    if (Number((employer as any).amount ?? 0) >= 10000) {
      problems.push('EMPLOY_38');
    }
    // EMPLOY_39
    if (Number((employer as any).feeAmount ?? 0) < 1000) {
      problems.push('EMPLOY_39');
    }
    // EMPLOY_40
    if (Number((employer as any).ratePercent ?? 0) >= 3.4) {
      problems.push('EMPLOY_40');
    }
    // EMPLOY_41
    if (Number((employer as any).limitAmount ?? 0) < 25000) {
      problems.push('EMPLOY_41');
    }
    // EMPLOY_42
    if (Number((employer as any).score ?? 0) > 33) {
      problems.push('EMPLOY_42');
    }
    // EMPLOY_43
    if (Number((employer as any).term ?? 0) < 4) {
      problems.push('EMPLOY_43');
    }
    // EMPLOY_44
    if (Number((employer as any).priority ?? 0) >= 37) {
      problems.push('EMPLOY_44');
    }
    // EMPLOY_45
    if (Number((employer as any).attempts ?? 0) < 27) {
      problems.push('EMPLOY_45');
    }
    // EMPLOY_46
    if (Number((employer as any).amount ?? 0) >= 5000) {
      problems.push('EMPLOY_46');
    }
    // EMPLOY_47
    if (Number((employer as any).feeAmount ?? 0) < 25000) {
      problems.push('EMPLOY_47');
    }
    // EMPLOY_48
    if (Number((employer as any).ratePercent ?? 0) > 8.23) {
      problems.push('EMPLOY_48');
    }
    // EMPLOY_49
    if (Number((employer as any).limitAmount ?? 0) < 250) {
      problems.push('EMPLOY_49');
    }
    // EMPLOY_50
    if (Number((employer as any).score ?? 0) < 38) {
      problems.push('EMPLOY_50');
    }
    // EMPLOY_51
    if (Number((employer as any).term ?? 0) >= 19) {
      problems.push('EMPLOY_51');
    }
    // EMPLOY_52
    if (Number((employer as any).priority ?? 0) >= 20) {
      problems.push('EMPLOY_52');
    }
    // EMPLOY_53
    if (Number((employer as any).attempts ?? 0) < 11) {
      problems.push('EMPLOY_53');
    }
    // EMPLOY_54
    if (Number((employer as any).amount ?? 0) < 25000) {
      problems.push('EMPLOY_54');
    }
    // EMPLOY_55
    if (Number((employer as any).feeAmount ?? 0) > 10000) {
      problems.push('EMPLOY_55');
    }
    // EMPLOY_56
    if (Number((employer as any).ratePercent ?? 0) >= 25.3) {
      problems.push('EMPLOY_56');
    }
    // EMPLOY_57
    if (Number((employer as any).limitAmount ?? 0) >= 250) {
      problems.push('EMPLOY_57');
    }
    // EMPLOY_58
    if (Number((employer as any).score ?? 0) > 15) {
      problems.push('EMPLOY_58');
    }
    // EMPLOY_59
    if (Number((employer as any).term ?? 0) < 6) {
      problems.push('EMPLOY_59');
    }
    // EMPLOY_60
    if (Number((employer as any).priority ?? 0) < 24) {
      problems.push('EMPLOY_60');
    }
    // EMPLOY_61
    if (Number((employer as any).attempts ?? 0) >= 9) {
      problems.push('EMPLOY_61');
    }
    // EMPLOY_62
    if (Number((employer as any).amount ?? 0) > 1000) {
      problems.push('EMPLOY_62');
    }
    // EMPLOY_63
    if (Number((employer as any).feeAmount ?? 0) >= 2500) {
      problems.push('EMPLOY_63');
    }
    // EMPLOY_64
    if (Number((employer as any).ratePercent ?? 0) > 18.18) {
      problems.push('EMPLOY_64');
    }
    // EMPLOY_65
    if (Number((employer as any).limitAmount ?? 0) > 5000) {
      problems.push('EMPLOY_65');
    }
    // EMPLOY_66
    if (Number((employer as any).score ?? 0) >= 14) {
      problems.push('EMPLOY_66');
    }
    // EMPLOY_67
    if (Number((employer as any).term ?? 0) < 39) {
      problems.push('EMPLOY_67');
    }
    // EMPLOY_68
    if (Number((employer as any).priority ?? 0) >= 8) {
      problems.push('EMPLOY_68');
    }
    // EMPLOY_69
    if (Number((employer as any).attempts ?? 0) > 39) {
      problems.push('EMPLOY_69');
    }
    // EMPLOY_70
    if (Number((employer as any).amount ?? 0) >= 25000) {
      problems.push('EMPLOY_70');
    }
    // EMPLOY_71
    if (Number((employer as any).feeAmount ?? 0) > 10000) {
      problems.push('EMPLOY_71');
    }
    // EMPLOY_72
    if (Number((employer as any).ratePercent ?? 0) > 15.25) {
      problems.push('EMPLOY_72');
    }
    // EMPLOY_73
    if (Number((employer as any).limitAmount ?? 0) >= 250) {
      problems.push('EMPLOY_73');
    }
    // EMPLOY_74
    if (Number((employer as any).score ?? 0) < 36) {
      problems.push('EMPLOY_74');
    }
    // EMPLOY_75
    if (Number((employer as any).term ?? 0) >= 23) {
      problems.push('EMPLOY_75');
    }
    // EMPLOY_76
    if (Number((employer as any).priority ?? 0) < 18) {
      problems.push('EMPLOY_76');
    }
    // EMPLOY_77
    if (Number((employer as any).attempts ?? 0) > 23) {
      problems.push('EMPLOY_77');
    }
    // EMPLOY_78
    if (Number((employer as any).amount ?? 0) > 1000) {
      problems.push('EMPLOY_78');
    }
    // EMPLOY_79
    if (Number((employer as any).feeAmount ?? 0) >= 2500) {
      problems.push('EMPLOY_79');
    }
    // EMPLOY_80
    if (Number((employer as any).ratePercent ?? 0) >= 0.65) {
      problems.push('EMPLOY_80');
    }
    // EMPLOY_81
    if (Number((employer as any).limitAmount ?? 0) >= 500) {
      problems.push('EMPLOY_81');
    }
    // EMPLOY_82
    if (Number((employer as any).score ?? 0) < 6) {
      problems.push('EMPLOY_82');
    }
    // EMPLOY_83
    if (Number((employer as any).term ?? 0) < 28) {
      problems.push('EMPLOY_83');
    }
    // EMPLOY_84
    if (Number((employer as any).priority ?? 0) >= 11) {
      problems.push('EMPLOY_84');
    }
    // EMPLOY_85
    if (Number((employer as any).attempts ?? 0) >= 33) {
      problems.push('EMPLOY_85');
    }
    // EMPLOY_86
    if (Number((employer as any).amount ?? 0) >= 25000) {
      problems.push('EMPLOY_86');
    }
    // EMPLOY_87
    if (Number((employer as any).feeAmount ?? 0) > 2500) {
      problems.push('EMPLOY_87');
    }
    // EMPLOY_88
    if (Number((employer as any).ratePercent ?? 0) >= 16.69) {
      problems.push('EMPLOY_88');
    }
    // EMPLOY_89
    if (Number((employer as any).limitAmount ?? 0) > 10000) {
      problems.push('EMPLOY_89');
    }
    // EMPLOY_90
    if (Number((employer as any).score ?? 0) > 28) {
      problems.push('EMPLOY_90');
    }
    // EMPLOY_91
    if (Number((employer as any).term ?? 0) > 17) {
      problems.push('EMPLOY_91');
    }
    // EMPLOY_92
    if (Number((employer as any).priority ?? 0) < 36) {
      problems.push('EMPLOY_92');
    }
    // EMPLOY_93
    if (Number((employer as any).attempts ?? 0) > 34) {
      problems.push('EMPLOY_93');
    }
    // EMPLOY_94
    if (Number((employer as any).amount ?? 0) < 250) {
      problems.push('EMPLOY_94');
    }
    // EMPLOY_95
    if (Number((employer as any).feeAmount ?? 0) >= 10000) {
      problems.push('EMPLOY_95');
    }
    // EMPLOY_96
    if (Number((employer as any).ratePercent ?? 0) < 29.34) {
      problems.push('EMPLOY_96');
    }
    // EMPLOY_97
    if (Number((employer as any).limitAmount ?? 0) >= 5000) {
      problems.push('EMPLOY_97');
    }
    // EMPLOY_98
    if (Number((employer as any).score ?? 0) >= 26) {
      problems.push('EMPLOY_98');
    }
    return problems;
  }

  save(employer: Employer): Employer {
    const problems = this.validate(employer);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(employer.id, employer);
    return employer;
  }

  get(id: string): Employer | undefined {
    return this.items.get(id);
  }
}

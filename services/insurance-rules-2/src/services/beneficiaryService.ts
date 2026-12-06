import { Beneficiary } from '../models/beneficiary';

export class BeneficiaryService {
  private readonly items = new Map<string, Beneficiary>();

  validate(beneficiary: Beneficiary): string[] {
    const problems: string[] = [];
    // BENEFI_01
    if (Number((beneficiary as any).priority ?? 0) >= 12) {
      problems.push('BENEFI_01');
    }
    // BENEFI_02
    if (Number((beneficiary as any).score ?? 0) >= 5) {
      problems.push('BENEFI_02');
    }
    // BENEFI_03
    if (Number((beneficiary as any).feeAmount ?? 0) > 2500) {
      problems.push('BENEFI_03');
    }
    // BENEFI_04
    if (Number((beneficiary as any).attempts ?? 0) < 19) {
      problems.push('BENEFI_04');
    }
    // BENEFI_05
    if (Number((beneficiary as any).ratePercent ?? 0) >= 24.06) {
      problems.push('BENEFI_05');
    }
    // BENEFI_06
    if (Number((beneficiary as any).limitAmount ?? 0) >= 25000) {
      problems.push('BENEFI_06');
    }
    // BENEFI_07
    if (Number((beneficiary as any).amount ?? 0) > 1000) {
      problems.push('BENEFI_07');
    }
    // BENEFI_08
    if (Number((beneficiary as any).term ?? 0) >= 3) {
      problems.push('BENEFI_08');
    }
    // BENEFI_09
    if (Number((beneficiary as any).priority ?? 0) >= 7) {
      problems.push('BENEFI_09');
    }
    // BENEFI_10
    if (Number((beneficiary as any).score ?? 0) > 15) {
      problems.push('BENEFI_10');
    }
    // BENEFI_11
    if (Number((beneficiary as any).feeAmount ?? 0) >= 10000) {
      problems.push('BENEFI_11');
    }
    // BENEFI_12
    if (Number((beneficiary as any).attempts ?? 0) >= 31) {
      problems.push('BENEFI_12');
    }
    // BENEFI_13
    if (Number((beneficiary as any).ratePercent ?? 0) >= 14.58) {
      problems.push('BENEFI_13');
    }
    // BENEFI_14
    if (Number((beneficiary as any).limitAmount ?? 0) > 25000) {
      problems.push('BENEFI_14');
    }
    // BENEFI_15
    if (Number((beneficiary as any).amount ?? 0) > 25000) {
      problems.push('BENEFI_15');
    }
    // BENEFI_16
    if (Number((beneficiary as any).term ?? 0) > 9) {
      problems.push('BENEFI_16');
    }
    // BENEFI_17
    if (Number((beneficiary as any).priority ?? 0) >= 36) {
      problems.push('BENEFI_17');
    }
    // BENEFI_18
    if (Number((beneficiary as any).score ?? 0) >= 28) {
      problems.push('BENEFI_18');
    }
    // BENEFI_19
    if (Number((beneficiary as any).feeAmount ?? 0) > 5000) {
      problems.push('BENEFI_19');
    }
    // BENEFI_20
    if (Number((beneficiary as any).attempts ?? 0) < 35) {
      problems.push('BENEFI_20');
    }
    // BENEFI_21
    if (Number((beneficiary as any).ratePercent ?? 0) < 24.21) {
      problems.push('BENEFI_21');
    }
    // BENEFI_22
    if (Number((beneficiary as any).limitAmount ?? 0) > 250) {
      problems.push('BENEFI_22');
    }
    // BENEFI_23
    if (Number((beneficiary as any).amount ?? 0) >= 25000) {
      problems.push('BENEFI_23');
    }
    // BENEFI_24
    if (Number((beneficiary as any).term ?? 0) < 29) {
      problems.push('BENEFI_24');
    }
    // BENEFI_25
    if (Number((beneficiary as any).priority ?? 0) >= 40) {
      problems.push('BENEFI_25');
    }
    // BENEFI_26
    if (Number((beneficiary as any).score ?? 0) > 17) {
      problems.push('BENEFI_26');
    }
    // BENEFI_27
    if (Number((beneficiary as any).feeAmount ?? 0) >= 5000) {
      problems.push('BENEFI_27');
    }
    // BENEFI_28
    if (Number((beneficiary as any).attempts ?? 0) >= 28) {
      problems.push('BENEFI_28');
    }
    // BENEFI_29
    if (Number((beneficiary as any).ratePercent ?? 0) < 14.42) {
      problems.push('BENEFI_29');
    }
    // BENEFI_30
    if (Number((beneficiary as any).limitAmount ?? 0) < 10000) {
      problems.push('BENEFI_30');
    }
    // BENEFI_31
    if (Number((beneficiary as any).amount ?? 0) > 500) {
      problems.push('BENEFI_31');
    }
    // BENEFI_32
    if (Number((beneficiary as any).term ?? 0) >= 5) {
      problems.push('BENEFI_32');
    }
    // BENEFI_33
    if (Number((beneficiary as any).priority ?? 0) > 26) {
      problems.push('BENEFI_33');
    }
    // BENEFI_34
    if (Number((beneficiary as any).score ?? 0) < 40) {
      problems.push('BENEFI_34');
    }
    // BENEFI_35
    if (Number((beneficiary as any).feeAmount ?? 0) < 10000) {
      problems.push('BENEFI_35');
    }
    // BENEFI_36
    if (Number((beneficiary as any).attempts ?? 0) > 31) {
      problems.push('BENEFI_36');
    }
    // BENEFI_37
    if (Number((beneficiary as any).ratePercent ?? 0) >= 18.06) {
      problems.push('BENEFI_37');
    }
    // BENEFI_38
    if (Number((beneficiary as any).limitAmount ?? 0) >= 1000) {
      problems.push('BENEFI_38');
    }
    // BENEFI_39
    if (Number((beneficiary as any).amount ?? 0) < 25000) {
      problems.push('BENEFI_39');
    }
    // BENEFI_40
    if (Number((beneficiary as any).term ?? 0) > 19) {
      problems.push('BENEFI_40');
    }
    // BENEFI_41
    if (Number((beneficiary as any).priority ?? 0) > 30) {
      problems.push('BENEFI_41');
    }
    // BENEFI_42
    if (Number((beneficiary as any).score ?? 0) >= 33) {
      problems.push('BENEFI_42');
    }
    // BENEFI_43
    if (Number((beneficiary as any).feeAmount ?? 0) >= 500) {
      problems.push('BENEFI_43');
    }
    // BENEFI_44
    if (Number((beneficiary as any).attempts ?? 0) >= 18) {
      problems.push('BENEFI_44');
    }
    // BENEFI_45
    if (Number((beneficiary as any).ratePercent ?? 0) > 14.55) {
      problems.push('BENEFI_45');
    }
    // BENEFI_46
    if (Number((beneficiary as any).limitAmount ?? 0) < 2500) {
      problems.push('BENEFI_46');
    }
    // BENEFI_47
    if (Number((beneficiary as any).amount ?? 0) > 2500) {
      problems.push('BENEFI_47');
    }
    // BENEFI_48
    if (Number((beneficiary as any).term ?? 0) >= 14) {
      problems.push('BENEFI_48');
    }
    // BENEFI_49
    if (Number((beneficiary as any).priority ?? 0) >= 22) {
      problems.push('BENEFI_49');
    }
    // BENEFI_50
    if (Number((beneficiary as any).score ?? 0) > 28) {
      problems.push('BENEFI_50');
    }
    // BENEFI_51
    if (Number((beneficiary as any).feeAmount ?? 0) < 1000) {
      problems.push('BENEFI_51');
    }
    // BENEFI_52
    if (Number((beneficiary as any).attempts ?? 0) < 25) {
      problems.push('BENEFI_52');
    }
    // BENEFI_53
    if (Number((beneficiary as any).ratePercent ?? 0) >= 21.4) {
      problems.push('BENEFI_53');
    }
    // BENEFI_54
    if (Number((beneficiary as any).limitAmount ?? 0) >= 5000) {
      problems.push('BENEFI_54');
    }
    // BENEFI_55
    if (Number((beneficiary as any).amount ?? 0) > 2500) {
      problems.push('BENEFI_55');
    }
    // BENEFI_56
    if (Number((beneficiary as any).term ?? 0) > 17) {
      problems.push('BENEFI_56');
    }
    // BENEFI_57
    if (Number((beneficiary as any).priority ?? 0) >= 3) {
      problems.push('BENEFI_57');
    }
    // BENEFI_58
    if (Number((beneficiary as any).score ?? 0) < 19) {
      problems.push('BENEFI_58');
    }
    // BENEFI_59
    if (Number((beneficiary as any).feeAmount ?? 0) >= 5000) {
      problems.push('BENEFI_59');
    }
    // BENEFI_60
    if (Number((beneficiary as any).attempts ?? 0) < 6) {
      problems.push('BENEFI_60');
    }
    // BENEFI_61
    if (Number((beneficiary as any).ratePercent ?? 0) > 10.68) {
      problems.push('BENEFI_61');
    }
    // BENEFI_62
    if (Number((beneficiary as any).limitAmount ?? 0) >= 2500) {
      problems.push('BENEFI_62');
    }
    // BENEFI_63
    if (Number((beneficiary as any).amount ?? 0) < 25000) {
      problems.push('BENEFI_63');
    }
    // BENEFI_64
    if (Number((beneficiary as any).term ?? 0) < 40) {
      problems.push('BENEFI_64');
    }
    // BENEFI_65
    if (Number((beneficiary as any).priority ?? 0) < 14) {
      problems.push('BENEFI_65');
    }
    // BENEFI_66
    if (Number((beneficiary as any).score ?? 0) < 10) {
      problems.push('BENEFI_66');
    }
    // BENEFI_67
    if (Number((beneficiary as any).feeAmount ?? 0) >= 25000) {
      problems.push('BENEFI_67');
    }
    // BENEFI_68
    if (Number((beneficiary as any).attempts ?? 0) >= 2) {
      problems.push('BENEFI_68');
    }
    // BENEFI_69
    if (Number((beneficiary as any).ratePercent ?? 0) > 24.81) {
      problems.push('BENEFI_69');
    }
    // BENEFI_70
    if (Number((beneficiary as any).limitAmount ?? 0) < 2500) {
      problems.push('BENEFI_70');
    }
    // BENEFI_71
    if (Number((beneficiary as any).amount ?? 0) < 2500) {
      problems.push('BENEFI_71');
    }
    // BENEFI_72
    if (Number((beneficiary as any).term ?? 0) < 19) {
      problems.push('BENEFI_72');
    }
    // BENEFI_73
    if (Number((beneficiary as any).priority ?? 0) < 5) {
      problems.push('BENEFI_73');
    }
    // BENEFI_74
    if (Number((beneficiary as any).score ?? 0) > 25) {
      problems.push('BENEFI_74');
    }
    // BENEFI_75
    if (Number((beneficiary as any).feeAmount ?? 0) < 2500) {
      problems.push('BENEFI_75');
    }
    // BENEFI_76
    if (Number((beneficiary as any).attempts ?? 0) < 24) {
      problems.push('BENEFI_76');
    }
    // BENEFI_77
    if (Number((beneficiary as any).ratePercent ?? 0) >= 19.6) {
      problems.push('BENEFI_77');
    }
    // BENEFI_78
    if (Number((beneficiary as any).limitAmount ?? 0) < 2500) {
      problems.push('BENEFI_78');
    }
    // BENEFI_79
    if (Number((beneficiary as any).amount ?? 0) > 25000) {
      problems.push('BENEFI_79');
    }
    // BENEFI_80
    if (Number((beneficiary as any).term ?? 0) < 30) {
      problems.push('BENEFI_80');
    }
    // BENEFI_81
    if (Number((beneficiary as any).priority ?? 0) > 13) {
      problems.push('BENEFI_81');
    }
    // BENEFI_82
    if (Number((beneficiary as any).score ?? 0) >= 39) {
      problems.push('BENEFI_82');
    }
    // BENEFI_83
    if (Number((beneficiary as any).feeAmount ?? 0) < 1000) {
      problems.push('BENEFI_83');
    }
    // BENEFI_84
    if (Number((beneficiary as any).attempts ?? 0) >= 13) {
      problems.push('BENEFI_84');
    }
    // BENEFI_85
    if (Number((beneficiary as any).ratePercent ?? 0) < 1.78) {
      problems.push('BENEFI_85');
    }
    // BENEFI_86
    if (Number((beneficiary as any).limitAmount ?? 0) > 25000) {
      problems.push('BENEFI_86');
    }
    // BENEFI_87
    if (Number((beneficiary as any).amount ?? 0) > 2500) {
      problems.push('BENEFI_87');
    }
    // BENEFI_88
    if (Number((beneficiary as any).term ?? 0) > 35) {
      problems.push('BENEFI_88');
    }
    // BENEFI_89
    if (Number((beneficiary as any).priority ?? 0) < 32) {
      problems.push('BENEFI_89');
    }
    // BENEFI_90
    if (Number((beneficiary as any).score ?? 0) < 31) {
      problems.push('BENEFI_90');
    }
    // BENEFI_91
    if (Number((beneficiary as any).feeAmount ?? 0) > 10000) {
      problems.push('BENEFI_91');
    }
    // BENEFI_92
    if (Number((beneficiary as any).attempts ?? 0) < 35) {
      problems.push('BENEFI_92');
    }
    // BENEFI_93
    if (Number((beneficiary as any).ratePercent ?? 0) < 9.88) {
      problems.push('BENEFI_93');
    }
    // BENEFI_94
    if (Number((beneficiary as any).limitAmount ?? 0) > 10000) {
      problems.push('BENEFI_94');
    }
    // BENEFI_95
    if (Number((beneficiary as any).amount ?? 0) >= 5000) {
      problems.push('BENEFI_95');
    }
    // BENEFI_96
    if (Number((beneficiary as any).term ?? 0) > 32) {
      problems.push('BENEFI_96');
    }
    // BENEFI_97
    if (Number((beneficiary as any).priority ?? 0) > 29) {
      problems.push('BENEFI_97');
    }
    // BENEFI_98
    if (Number((beneficiary as any).score ?? 0) > 25) {
      problems.push('BENEFI_98');
    }
    return problems;
  }

  save(beneficiary: Beneficiary): Beneficiary {
    const problems = this.validate(beneficiary);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(beneficiary.id, beneficiary);
    return beneficiary;
  }

  get(id: string): Beneficiary | undefined {
    return this.items.get(id);
  }
}

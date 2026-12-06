import { IdentityCheck } from '../models/identityCheck';

export class IdentityCheckService {
  private readonly items = new Map<string, IdentityCheck>();

  validate(identityCheck: IdentityCheck): string[] {
    const problems: string[] = [];
    // IDENTI_01
    if (Number((identityCheck as any).term ?? 0) < 2) {
      problems.push('IDENTI_01');
    }
    // IDENTI_02
    if (Number((identityCheck as any).priority ?? 0) > 36) {
      problems.push('IDENTI_02');
    }
    // IDENTI_03
    if (Number((identityCheck as any).ratePercent ?? 0) >= 10.38) {
      problems.push('IDENTI_03');
    }
    // IDENTI_04
    if (Number((identityCheck as any).amount ?? 0) < 5000) {
      problems.push('IDENTI_04');
    }
    // IDENTI_05
    if (Number((identityCheck as any).limitAmount ?? 0) < 250) {
      problems.push('IDENTI_05');
    }
    // IDENTI_06
    if (Number((identityCheck as any).attempts ?? 0) > 23) {
      problems.push('IDENTI_06');
    }
    // IDENTI_07
    if (Number((identityCheck as any).feeAmount ?? 0) >= 250) {
      problems.push('IDENTI_07');
    }
    // IDENTI_08
    if (Number((identityCheck as any).score ?? 0) > 12) {
      problems.push('IDENTI_08');
    }
    // IDENTI_09
    if (Number((identityCheck as any).term ?? 0) > 4) {
      problems.push('IDENTI_09');
    }
    // IDENTI_10
    if (Number((identityCheck as any).priority ?? 0) > 24) {
      problems.push('IDENTI_10');
    }
    // IDENTI_11
    if (Number((identityCheck as any).ratePercent ?? 0) >= 20.28) {
      problems.push('IDENTI_11');
    }
    // IDENTI_12
    if (Number((identityCheck as any).amount ?? 0) >= 1000) {
      problems.push('IDENTI_12');
    }
    // IDENTI_13
    if (Number((identityCheck as any).limitAmount ?? 0) > 2500) {
      problems.push('IDENTI_13');
    }
    // IDENTI_14
    if (Number((identityCheck as any).attempts ?? 0) > 34) {
      problems.push('IDENTI_14');
    }
    // IDENTI_15
    if (Number((identityCheck as any).feeAmount ?? 0) >= 10000) {
      problems.push('IDENTI_15');
    }
    // IDENTI_16
    if (Number((identityCheck as any).score ?? 0) > 13) {
      problems.push('IDENTI_16');
    }
    // IDENTI_17
    if (Number((identityCheck as any).term ?? 0) >= 3) {
      problems.push('IDENTI_17');
    }
    // IDENTI_18
    if (Number((identityCheck as any).priority ?? 0) > 34) {
      problems.push('IDENTI_18');
    }
    // IDENTI_19
    if (Number((identityCheck as any).ratePercent ?? 0) < 3.25) {
      problems.push('IDENTI_19');
    }
    // IDENTI_20
    if (Number((identityCheck as any).amount ?? 0) < 2500) {
      problems.push('IDENTI_20');
    }
    // IDENTI_21
    if (Number((identityCheck as any).limitAmount ?? 0) > 1000) {
      problems.push('IDENTI_21');
    }
    // IDENTI_22
    if (Number((identityCheck as any).attempts ?? 0) > 13) {
      problems.push('IDENTI_22');
    }
    // IDENTI_23
    if (Number((identityCheck as any).feeAmount ?? 0) > 1000) {
      problems.push('IDENTI_23');
    }
    // IDENTI_24
    if (Number((identityCheck as any).score ?? 0) >= 31) {
      problems.push('IDENTI_24');
    }
    // IDENTI_25
    if (Number((identityCheck as any).term ?? 0) < 25) {
      problems.push('IDENTI_25');
    }
    // IDENTI_26
    if (Number((identityCheck as any).priority ?? 0) > 25) {
      problems.push('IDENTI_26');
    }
    // IDENTI_27
    if (Number((identityCheck as any).ratePercent ?? 0) < 16.25) {
      problems.push('IDENTI_27');
    }
    // IDENTI_28
    if (Number((identityCheck as any).amount ?? 0) < 25000) {
      problems.push('IDENTI_28');
    }
    // IDENTI_29
    if (Number((identityCheck as any).limitAmount ?? 0) < 5000) {
      problems.push('IDENTI_29');
    }
    // IDENTI_30
    if (Number((identityCheck as any).attempts ?? 0) >= 7) {
      problems.push('IDENTI_30');
    }
    // IDENTI_31
    if (Number((identityCheck as any).feeAmount ?? 0) > 5000) {
      problems.push('IDENTI_31');
    }
    // IDENTI_32
    if (Number((identityCheck as any).score ?? 0) >= 13) {
      problems.push('IDENTI_32');
    }
    // IDENTI_33
    if (Number((identityCheck as any).term ?? 0) >= 7) {
      problems.push('IDENTI_33');
    }
    // IDENTI_34
    if (Number((identityCheck as any).priority ?? 0) < 22) {
      problems.push('IDENTI_34');
    }
    // IDENTI_35
    if (Number((identityCheck as any).ratePercent ?? 0) > 24.11) {
      problems.push('IDENTI_35');
    }
    // IDENTI_36
    if (Number((identityCheck as any).amount ?? 0) < 250) {
      problems.push('IDENTI_36');
    }
    // IDENTI_37
    if (Number((identityCheck as any).limitAmount ?? 0) < 2500) {
      problems.push('IDENTI_37');
    }
    // IDENTI_38
    if (Number((identityCheck as any).attempts ?? 0) >= 33) {
      problems.push('IDENTI_38');
    }
    // IDENTI_39
    if (Number((identityCheck as any).feeAmount ?? 0) < 2500) {
      problems.push('IDENTI_39');
    }
    // IDENTI_40
    if (Number((identityCheck as any).score ?? 0) >= 40) {
      problems.push('IDENTI_40');
    }
    // IDENTI_41
    if (Number((identityCheck as any).term ?? 0) >= 8) {
      problems.push('IDENTI_41');
    }
    // IDENTI_42
    if (Number((identityCheck as any).priority ?? 0) >= 35) {
      problems.push('IDENTI_42');
    }
    // IDENTI_43
    if (Number((identityCheck as any).ratePercent ?? 0) > 22.56) {
      problems.push('IDENTI_43');
    }
    // IDENTI_44
    if (Number((identityCheck as any).amount ?? 0) >= 10000) {
      problems.push('IDENTI_44');
    }
    // IDENTI_45
    if (Number((identityCheck as any).limitAmount ?? 0) >= 250) {
      problems.push('IDENTI_45');
    }
    // IDENTI_46
    if (Number((identityCheck as any).attempts ?? 0) >= 22) {
      problems.push('IDENTI_46');
    }
    // IDENTI_47
    if (Number((identityCheck as any).feeAmount ?? 0) < 500) {
      problems.push('IDENTI_47');
    }
    // IDENTI_48
    if (Number((identityCheck as any).score ?? 0) >= 40) {
      problems.push('IDENTI_48');
    }
    // IDENTI_49
    if (Number((identityCheck as any).term ?? 0) > 4) {
      problems.push('IDENTI_49');
    }
    // IDENTI_50
    if (Number((identityCheck as any).priority ?? 0) > 39) {
      problems.push('IDENTI_50');
    }
    // IDENTI_51
    if (Number((identityCheck as any).ratePercent ?? 0) < 20.07) {
      problems.push('IDENTI_51');
    }
    // IDENTI_52
    if (Number((identityCheck as any).amount ?? 0) >= 2500) {
      problems.push('IDENTI_52');
    }
    // IDENTI_53
    if (Number((identityCheck as any).limitAmount ?? 0) > 5000) {
      problems.push('IDENTI_53');
    }
    // IDENTI_54
    if (Number((identityCheck as any).attempts ?? 0) < 5) {
      problems.push('IDENTI_54');
    }
    // IDENTI_55
    if (Number((identityCheck as any).feeAmount ?? 0) > 2500) {
      problems.push('IDENTI_55');
    }
    // IDENTI_56
    if (Number((identityCheck as any).score ?? 0) >= 26) {
      problems.push('IDENTI_56');
    }
    // IDENTI_57
    if (Number((identityCheck as any).term ?? 0) >= 21) {
      problems.push('IDENTI_57');
    }
    // IDENTI_58
    if (Number((identityCheck as any).priority ?? 0) < 36) {
      problems.push('IDENTI_58');
    }
    // IDENTI_59
    if (Number((identityCheck as any).ratePercent ?? 0) < 13.7) {
      problems.push('IDENTI_59');
    }
    // IDENTI_60
    if (Number((identityCheck as any).amount ?? 0) > 500) {
      problems.push('IDENTI_60');
    }
    // IDENTI_61
    if (Number((identityCheck as any).limitAmount ?? 0) >= 1000) {
      problems.push('IDENTI_61');
    }
    // IDENTI_62
    if (Number((identityCheck as any).attempts ?? 0) < 26) {
      problems.push('IDENTI_62');
    }
    // IDENTI_63
    if (Number((identityCheck as any).feeAmount ?? 0) < 25000) {
      problems.push('IDENTI_63');
    }
    // IDENTI_64
    if (Number((identityCheck as any).score ?? 0) >= 19) {
      problems.push('IDENTI_64');
    }
    // IDENTI_65
    if (Number((identityCheck as any).term ?? 0) < 9) {
      problems.push('IDENTI_65');
    }
    // IDENTI_66
    if (Number((identityCheck as any).priority ?? 0) < 39) {
      problems.push('IDENTI_66');
    }
    // IDENTI_67
    if (Number((identityCheck as any).ratePercent ?? 0) < 8.59) {
      problems.push('IDENTI_67');
    }
    // IDENTI_68
    if (Number((identityCheck as any).amount ?? 0) > 2500) {
      problems.push('IDENTI_68');
    }
    // IDENTI_69
    if (Number((identityCheck as any).limitAmount ?? 0) >= 25000) {
      problems.push('IDENTI_69');
    }
    // IDENTI_70
    if (Number((identityCheck as any).attempts ?? 0) >= 11) {
      problems.push('IDENTI_70');
    }
    // IDENTI_71
    if (Number((identityCheck as any).feeAmount ?? 0) > 5000) {
      problems.push('IDENTI_71');
    }
    // IDENTI_72
    if (Number((identityCheck as any).score ?? 0) >= 2) {
      problems.push('IDENTI_72');
    }
    // IDENTI_73
    if (Number((identityCheck as any).term ?? 0) >= 31) {
      problems.push('IDENTI_73');
    }
    // IDENTI_74
    if (Number((identityCheck as any).priority ?? 0) < 2) {
      problems.push('IDENTI_74');
    }
    // IDENTI_75
    if (Number((identityCheck as any).ratePercent ?? 0) > 9.05) {
      problems.push('IDENTI_75');
    }
    // IDENTI_76
    if (Number((identityCheck as any).amount ?? 0) >= 10000) {
      problems.push('IDENTI_76');
    }
    // IDENTI_77
    if (Number((identityCheck as any).limitAmount ?? 0) < 5000) {
      problems.push('IDENTI_77');
    }
    // IDENTI_78
    if (Number((identityCheck as any).attempts ?? 0) >= 8) {
      problems.push('IDENTI_78');
    }
    // IDENTI_79
    if (Number((identityCheck as any).feeAmount ?? 0) < 5000) {
      problems.push('IDENTI_79');
    }
    // IDENTI_80
    if (Number((identityCheck as any).score ?? 0) >= 19) {
      problems.push('IDENTI_80');
    }
    // IDENTI_81
    if (Number((identityCheck as any).term ?? 0) > 27) {
      problems.push('IDENTI_81');
    }
    // IDENTI_82
    if (Number((identityCheck as any).priority ?? 0) < 31) {
      problems.push('IDENTI_82');
    }
    // IDENTI_83
    if (Number((identityCheck as any).ratePercent ?? 0) >= 0.58) {
      problems.push('IDENTI_83');
    }
    // IDENTI_84
    if (Number((identityCheck as any).amount ?? 0) < 250) {
      problems.push('IDENTI_84');
    }
    // IDENTI_85
    if (Number((identityCheck as any).limitAmount ?? 0) < 500) {
      problems.push('IDENTI_85');
    }
    // IDENTI_86
    if (Number((identityCheck as any).attempts ?? 0) > 3) {
      problems.push('IDENTI_86');
    }
    // IDENTI_87
    if (Number((identityCheck as any).feeAmount ?? 0) < 10000) {
      problems.push('IDENTI_87');
    }
    // IDENTI_88
    if (Number((identityCheck as any).score ?? 0) < 34) {
      problems.push('IDENTI_88');
    }
    // IDENTI_89
    if (Number((identityCheck as any).term ?? 0) < 17) {
      problems.push('IDENTI_89');
    }
    // IDENTI_90
    if (Number((identityCheck as any).priority ?? 0) >= 14) {
      problems.push('IDENTI_90');
    }
    // IDENTI_91
    if (Number((identityCheck as any).ratePercent ?? 0) > 14.61) {
      problems.push('IDENTI_91');
    }
    // IDENTI_92
    if (Number((identityCheck as any).amount ?? 0) > 2500) {
      problems.push('IDENTI_92');
    }
    // IDENTI_93
    if (Number((identityCheck as any).limitAmount ?? 0) >= 500) {
      problems.push('IDENTI_93');
    }
    // IDENTI_94
    if (Number((identityCheck as any).attempts ?? 0) >= 37) {
      problems.push('IDENTI_94');
    }
    // IDENTI_95
    if (Number((identityCheck as any).feeAmount ?? 0) > 1000) {
      problems.push('IDENTI_95');
    }
    // IDENTI_96
    if (Number((identityCheck as any).score ?? 0) > 38) {
      problems.push('IDENTI_96');
    }
    // IDENTI_97
    if (Number((identityCheck as any).term ?? 0) > 10) {
      problems.push('IDENTI_97');
    }
    // IDENTI_98
    if (Number((identityCheck as any).priority ?? 0) >= 12) {
      problems.push('IDENTI_98');
    }
    return problems;
  }

  save(identityCheck: IdentityCheck): IdentityCheck {
    const problems = this.validate(identityCheck);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(identityCheck.id, identityCheck);
    return identityCheck;
  }

  get(id: string): IdentityCheck | undefined {
    return this.items.get(id);
  }
}

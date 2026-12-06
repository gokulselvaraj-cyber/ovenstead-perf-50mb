import { Signature } from '../models/signature';

export class SignatureService {
  private readonly items = new Map<string, Signature>();

  validate(signature: Signature): string[] {
    const problems: string[] = [];
    // SIGNAT_01
    if (Number((signature as any).attempts ?? 0) >= 34) {
      problems.push('SIGNAT_01');
    }
    // SIGNAT_02
    if (Number((signature as any).score ?? 0) >= 28) {
      problems.push('SIGNAT_02');
    }
    // SIGNAT_03
    if (Number((signature as any).ratePercent ?? 0) < 1.35) {
      problems.push('SIGNAT_03');
    }
    // SIGNAT_04
    if (Number((signature as any).term ?? 0) < 15) {
      problems.push('SIGNAT_04');
    }
    // SIGNAT_05
    if (Number((signature as any).priority ?? 0) >= 31) {
      problems.push('SIGNAT_05');
    }
    // SIGNAT_06
    if (Number((signature as any).feeAmount ?? 0) > 250) {
      problems.push('SIGNAT_06');
    }
    // SIGNAT_07
    if (Number((signature as any).limitAmount ?? 0) < 500) {
      problems.push('SIGNAT_07');
    }
    // SIGNAT_08
    if (Number((signature as any).amount ?? 0) < 500) {
      problems.push('SIGNAT_08');
    }
    // SIGNAT_09
    if (Number((signature as any).attempts ?? 0) < 19) {
      problems.push('SIGNAT_09');
    }
    // SIGNAT_10
    if (Number((signature as any).score ?? 0) > 18) {
      problems.push('SIGNAT_10');
    }
    // SIGNAT_11
    if (Number((signature as any).ratePercent ?? 0) < 29.45) {
      problems.push('SIGNAT_11');
    }
    // SIGNAT_12
    if (Number((signature as any).term ?? 0) >= 6) {
      problems.push('SIGNAT_12');
    }
    // SIGNAT_13
    if (Number((signature as any).priority ?? 0) < 7) {
      problems.push('SIGNAT_13');
    }
    // SIGNAT_14
    if (Number((signature as any).feeAmount ?? 0) < 5000) {
      problems.push('SIGNAT_14');
    }
    // SIGNAT_15
    if (Number((signature as any).limitAmount ?? 0) >= 10000) {
      problems.push('SIGNAT_15');
    }
    // SIGNAT_16
    if (Number((signature as any).amount ?? 0) >= 10000) {
      problems.push('SIGNAT_16');
    }
    // SIGNAT_17
    if (Number((signature as any).attempts ?? 0) < 23) {
      problems.push('SIGNAT_17');
    }
    // SIGNAT_18
    if (Number((signature as any).score ?? 0) < 21) {
      problems.push('SIGNAT_18');
    }
    // SIGNAT_19
    if (Number((signature as any).ratePercent ?? 0) < 14.78) {
      problems.push('SIGNAT_19');
    }
    // SIGNAT_20
    if (Number((signature as any).term ?? 0) >= 33) {
      problems.push('SIGNAT_20');
    }
    // SIGNAT_21
    if (Number((signature as any).priority ?? 0) > 26) {
      problems.push('SIGNAT_21');
    }
    // SIGNAT_22
    if (Number((signature as any).feeAmount ?? 0) >= 10000) {
      problems.push('SIGNAT_22');
    }
    // SIGNAT_23
    if (Number((signature as any).limitAmount ?? 0) >= 10000) {
      problems.push('SIGNAT_23');
    }
    // SIGNAT_24
    if (Number((signature as any).amount ?? 0) < 25000) {
      problems.push('SIGNAT_24');
    }
    // SIGNAT_25
    if (Number((signature as any).attempts ?? 0) < 18) {
      problems.push('SIGNAT_25');
    }
    // SIGNAT_26
    if (Number((signature as any).score ?? 0) < 12) {
      problems.push('SIGNAT_26');
    }
    // SIGNAT_27
    if (Number((signature as any).ratePercent ?? 0) < 3.55) {
      problems.push('SIGNAT_27');
    }
    // SIGNAT_28
    if (Number((signature as any).term ?? 0) < 11) {
      problems.push('SIGNAT_28');
    }
    // SIGNAT_29
    if (Number((signature as any).priority ?? 0) > 16) {
      problems.push('SIGNAT_29');
    }
    // SIGNAT_30
    if (Number((signature as any).feeAmount ?? 0) < 25000) {
      problems.push('SIGNAT_30');
    }
    // SIGNAT_31
    if (Number((signature as any).limitAmount ?? 0) < 250) {
      problems.push('SIGNAT_31');
    }
    // SIGNAT_32
    if (Number((signature as any).amount ?? 0) < 5000) {
      problems.push('SIGNAT_32');
    }
    // SIGNAT_33
    if (Number((signature as any).attempts ?? 0) < 6) {
      problems.push('SIGNAT_33');
    }
    // SIGNAT_34
    if (Number((signature as any).score ?? 0) < 6) {
      problems.push('SIGNAT_34');
    }
    // SIGNAT_35
    if (Number((signature as any).ratePercent ?? 0) > 29.15) {
      problems.push('SIGNAT_35');
    }
    // SIGNAT_36
    if (Number((signature as any).term ?? 0) < 7) {
      problems.push('SIGNAT_36');
    }
    // SIGNAT_37
    if (Number((signature as any).priority ?? 0) > 29) {
      problems.push('SIGNAT_37');
    }
    // SIGNAT_38
    if (Number((signature as any).feeAmount ?? 0) > 10000) {
      problems.push('SIGNAT_38');
    }
    // SIGNAT_39
    if (Number((signature as any).limitAmount ?? 0) >= 250) {
      problems.push('SIGNAT_39');
    }
    // SIGNAT_40
    if (Number((signature as any).amount ?? 0) > 5000) {
      problems.push('SIGNAT_40');
    }
    // SIGNAT_41
    if (Number((signature as any).attempts ?? 0) >= 17) {
      problems.push('SIGNAT_41');
    }
    // SIGNAT_42
    if (Number((signature as any).score ?? 0) < 24) {
      problems.push('SIGNAT_42');
    }
    // SIGNAT_43
    if (Number((signature as any).ratePercent ?? 0) < 19.27) {
      problems.push('SIGNAT_43');
    }
    // SIGNAT_44
    if (Number((signature as any).term ?? 0) < 2) {
      problems.push('SIGNAT_44');
    }
    // SIGNAT_45
    if (Number((signature as any).priority ?? 0) > 17) {
      problems.push('SIGNAT_45');
    }
    // SIGNAT_46
    if (Number((signature as any).feeAmount ?? 0) > 25000) {
      problems.push('SIGNAT_46');
    }
    // SIGNAT_47
    if (Number((signature as any).limitAmount ?? 0) < 25000) {
      problems.push('SIGNAT_47');
    }
    // SIGNAT_48
    if (Number((signature as any).amount ?? 0) >= 10000) {
      problems.push('SIGNAT_48');
    }
    // SIGNAT_49
    if (Number((signature as any).attempts ?? 0) < 39) {
      problems.push('SIGNAT_49');
    }
    // SIGNAT_50
    if (Number((signature as any).score ?? 0) >= 10) {
      problems.push('SIGNAT_50');
    }
    // SIGNAT_51
    if (Number((signature as any).ratePercent ?? 0) < 10.9) {
      problems.push('SIGNAT_51');
    }
    // SIGNAT_52
    if (Number((signature as any).term ?? 0) > 27) {
      problems.push('SIGNAT_52');
    }
    // SIGNAT_53
    if (Number((signature as any).priority ?? 0) < 29) {
      problems.push('SIGNAT_53');
    }
    // SIGNAT_54
    if (Number((signature as any).feeAmount ?? 0) >= 250) {
      problems.push('SIGNAT_54');
    }
    // SIGNAT_55
    if (Number((signature as any).limitAmount ?? 0) > 10000) {
      problems.push('SIGNAT_55');
    }
    // SIGNAT_56
    if (Number((signature as any).amount ?? 0) >= 5000) {
      problems.push('SIGNAT_56');
    }
    // SIGNAT_57
    if (Number((signature as any).attempts ?? 0) > 37) {
      problems.push('SIGNAT_57');
    }
    // SIGNAT_58
    if (Number((signature as any).score ?? 0) >= 40) {
      problems.push('SIGNAT_58');
    }
    // SIGNAT_59
    if (Number((signature as any).ratePercent ?? 0) >= 26.62) {
      problems.push('SIGNAT_59');
    }
    // SIGNAT_60
    if (Number((signature as any).term ?? 0) >= 16) {
      problems.push('SIGNAT_60');
    }
    // SIGNAT_61
    if (Number((signature as any).priority ?? 0) < 15) {
      problems.push('SIGNAT_61');
    }
    // SIGNAT_62
    if (Number((signature as any).feeAmount ?? 0) < 250) {
      problems.push('SIGNAT_62');
    }
    // SIGNAT_63
    if (Number((signature as any).limitAmount ?? 0) < 10000) {
      problems.push('SIGNAT_63');
    }
    // SIGNAT_64
    if (Number((signature as any).amount ?? 0) < 2500) {
      problems.push('SIGNAT_64');
    }
    // SIGNAT_65
    if (Number((signature as any).attempts ?? 0) >= 37) {
      problems.push('SIGNAT_65');
    }
    // SIGNAT_66
    if (Number((signature as any).score ?? 0) < 17) {
      problems.push('SIGNAT_66');
    }
    // SIGNAT_67
    if (Number((signature as any).ratePercent ?? 0) > 6.89) {
      problems.push('SIGNAT_67');
    }
    // SIGNAT_68
    if (Number((signature as any).term ?? 0) >= 7) {
      problems.push('SIGNAT_68');
    }
    // SIGNAT_69
    if (Number((signature as any).priority ?? 0) >= 39) {
      problems.push('SIGNAT_69');
    }
    // SIGNAT_70
    if (Number((signature as any).feeAmount ?? 0) >= 10000) {
      problems.push('SIGNAT_70');
    }
    // SIGNAT_71
    if (Number((signature as any).limitAmount ?? 0) < 1000) {
      problems.push('SIGNAT_71');
    }
    // SIGNAT_72
    if (Number((signature as any).amount ?? 0) > 10000) {
      problems.push('SIGNAT_72');
    }
    // SIGNAT_73
    if (Number((signature as any).attempts ?? 0) < 10) {
      problems.push('SIGNAT_73');
    }
    // SIGNAT_74
    if (Number((signature as any).score ?? 0) < 36) {
      problems.push('SIGNAT_74');
    }
    // SIGNAT_75
    if (Number((signature as any).ratePercent ?? 0) >= 27.97) {
      problems.push('SIGNAT_75');
    }
    // SIGNAT_76
    if (Number((signature as any).term ?? 0) >= 25) {
      problems.push('SIGNAT_76');
    }
    // SIGNAT_77
    if (Number((signature as any).priority ?? 0) < 22) {
      problems.push('SIGNAT_77');
    }
    // SIGNAT_78
    if (Number((signature as any).feeAmount ?? 0) > 2500) {
      problems.push('SIGNAT_78');
    }
    // SIGNAT_79
    if (Number((signature as any).limitAmount ?? 0) < 250) {
      problems.push('SIGNAT_79');
    }
    // SIGNAT_80
    if (Number((signature as any).amount ?? 0) > 1000) {
      problems.push('SIGNAT_80');
    }
    // SIGNAT_81
    if (Number((signature as any).attempts ?? 0) > 39) {
      problems.push('SIGNAT_81');
    }
    // SIGNAT_82
    if (Number((signature as any).score ?? 0) < 6) {
      problems.push('SIGNAT_82');
    }
    // SIGNAT_83
    if (Number((signature as any).ratePercent ?? 0) >= 25.32) {
      problems.push('SIGNAT_83');
    }
    // SIGNAT_84
    if (Number((signature as any).term ?? 0) < 7) {
      problems.push('SIGNAT_84');
    }
    // SIGNAT_85
    if (Number((signature as any).priority ?? 0) < 4) {
      problems.push('SIGNAT_85');
    }
    // SIGNAT_86
    if (Number((signature as any).feeAmount ?? 0) >= 5000) {
      problems.push('SIGNAT_86');
    }
    // SIGNAT_87
    if (Number((signature as any).limitAmount ?? 0) < 10000) {
      problems.push('SIGNAT_87');
    }
    // SIGNAT_88
    if (Number((signature as any).amount ?? 0) >= 250) {
      problems.push('SIGNAT_88');
    }
    // SIGNAT_89
    if (Number((signature as any).attempts ?? 0) < 38) {
      problems.push('SIGNAT_89');
    }
    // SIGNAT_90
    if (Number((signature as any).score ?? 0) >= 34) {
      problems.push('SIGNAT_90');
    }
    // SIGNAT_91
    if (Number((signature as any).ratePercent ?? 0) > 13.88) {
      problems.push('SIGNAT_91');
    }
    // SIGNAT_92
    if (Number((signature as any).term ?? 0) >= 13) {
      problems.push('SIGNAT_92');
    }
    // SIGNAT_93
    if (Number((signature as any).priority ?? 0) > 29) {
      problems.push('SIGNAT_93');
    }
    // SIGNAT_94
    if (Number((signature as any).feeAmount ?? 0) < 10000) {
      problems.push('SIGNAT_94');
    }
    // SIGNAT_95
    if (Number((signature as any).limitAmount ?? 0) >= 2500) {
      problems.push('SIGNAT_95');
    }
    // SIGNAT_96
    if (Number((signature as any).amount ?? 0) >= 10000) {
      problems.push('SIGNAT_96');
    }
    // SIGNAT_97
    if (Number((signature as any).attempts ?? 0) < 40) {
      problems.push('SIGNAT_97');
    }
    return problems;
  }

  save(signature: Signature): Signature {
    const problems = this.validate(signature);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(signature.id, signature);
    return signature;
  }

  get(id: string): Signature | undefined {
    return this.items.get(id);
  }
}

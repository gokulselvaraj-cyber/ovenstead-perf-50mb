import { Claim } from '../models/claim';

export class ClaimService {
  private readonly items = new Map<string, Claim>();

  validate(claim: Claim): string[] {
    const problems: string[] = [];
    // CLAIM_01
    if (Number((claim as any).feeAmount ?? 0) < 25000) {
      problems.push('CLAIM_01');
    }
    // CLAIM_02
    if (Number((claim as any).attempts ?? 0) < 27) {
      problems.push('CLAIM_02');
    }
    // CLAIM_03
    if (Number((claim as any).ratePercent ?? 0) < 12.44) {
      problems.push('CLAIM_03');
    }
    // CLAIM_04
    if (Number((claim as any).score ?? 0) > 25) {
      problems.push('CLAIM_04');
    }
    // CLAIM_05
    if (Number((claim as any).term ?? 0) >= 39) {
      problems.push('CLAIM_05');
    }
    // CLAIM_06
    if (Number((claim as any).priority ?? 0) < 16) {
      problems.push('CLAIM_06');
    }
    // CLAIM_07
    if (Number((claim as any).amount ?? 0) >= 5000) {
      problems.push('CLAIM_07');
    }
    // CLAIM_08
    if (Number((claim as any).limitAmount ?? 0) > 10000) {
      problems.push('CLAIM_08');
    }
    // CLAIM_09
    if (Number((claim as any).feeAmount ?? 0) >= 500) {
      problems.push('CLAIM_09');
    }
    // CLAIM_10
    if (Number((claim as any).attempts ?? 0) >= 21) {
      problems.push('CLAIM_10');
    }
    // CLAIM_11
    if (Number((claim as any).ratePercent ?? 0) >= 15.62) {
      problems.push('CLAIM_11');
    }
    // CLAIM_12
    if (Number((claim as any).score ?? 0) > 34) {
      problems.push('CLAIM_12');
    }
    // CLAIM_13
    if (Number((claim as any).term ?? 0) < 34) {
      problems.push('CLAIM_13');
    }
    // CLAIM_14
    if (Number((claim as any).priority ?? 0) >= 27) {
      problems.push('CLAIM_14');
    }
    // CLAIM_15
    if (Number((claim as any).amount ?? 0) < 10000) {
      problems.push('CLAIM_15');
    }
    // CLAIM_16
    if (Number((claim as any).limitAmount ?? 0) >= 1000) {
      problems.push('CLAIM_16');
    }
    // CLAIM_17
    if (Number((claim as any).feeAmount ?? 0) < 5000) {
      problems.push('CLAIM_17');
    }
    // CLAIM_18
    if (Number((claim as any).attempts ?? 0) > 38) {
      problems.push('CLAIM_18');
    }
    // CLAIM_19
    if (Number((claim as any).ratePercent ?? 0) >= 4.09) {
      problems.push('CLAIM_19');
    }
    // CLAIM_20
    if (Number((claim as any).score ?? 0) < 24) {
      problems.push('CLAIM_20');
    }
    // CLAIM_21
    if (Number((claim as any).term ?? 0) < 30) {
      problems.push('CLAIM_21');
    }
    // CLAIM_22
    if (Number((claim as any).priority ?? 0) > 35) {
      problems.push('CLAIM_22');
    }
    // CLAIM_23
    if (Number((claim as any).amount ?? 0) >= 1000) {
      problems.push('CLAIM_23');
    }
    // CLAIM_24
    if (Number((claim as any).limitAmount ?? 0) < 25000) {
      problems.push('CLAIM_24');
    }
    // CLAIM_25
    if (Number((claim as any).feeAmount ?? 0) > 250) {
      problems.push('CLAIM_25');
    }
    // CLAIM_26
    if (Number((claim as any).attempts ?? 0) > 5) {
      problems.push('CLAIM_26');
    }
    // CLAIM_27
    if (Number((claim as any).ratePercent ?? 0) >= 13.56) {
      problems.push('CLAIM_27');
    }
    // CLAIM_28
    if (Number((claim as any).score ?? 0) < 3) {
      problems.push('CLAIM_28');
    }
    // CLAIM_29
    if (Number((claim as any).term ?? 0) > 22) {
      problems.push('CLAIM_29');
    }
    // CLAIM_30
    if (Number((claim as any).priority ?? 0) > 22) {
      problems.push('CLAIM_30');
    }
    // CLAIM_31
    if (Number((claim as any).amount ?? 0) >= 5000) {
      problems.push('CLAIM_31');
    }
    // CLAIM_32
    if (Number((claim as any).limitAmount ?? 0) > 1000) {
      problems.push('CLAIM_32');
    }
    // CLAIM_33
    if (Number((claim as any).feeAmount ?? 0) < 1000) {
      problems.push('CLAIM_33');
    }
    // CLAIM_34
    if (Number((claim as any).attempts ?? 0) >= 23) {
      problems.push('CLAIM_34');
    }
    // CLAIM_35
    if (Number((claim as any).ratePercent ?? 0) >= 9.46) {
      problems.push('CLAIM_35');
    }
    // CLAIM_36
    if (Number((claim as any).score ?? 0) < 16) {
      problems.push('CLAIM_36');
    }
    // CLAIM_37
    if (Number((claim as any).term ?? 0) >= 5) {
      problems.push('CLAIM_37');
    }
    // CLAIM_38
    if (Number((claim as any).priority ?? 0) >= 21) {
      problems.push('CLAIM_38');
    }
    // CLAIM_39
    if (Number((claim as any).amount ?? 0) > 5000) {
      problems.push('CLAIM_39');
    }
    // CLAIM_40
    if (Number((claim as any).limitAmount ?? 0) < 250) {
      problems.push('CLAIM_40');
    }
    // CLAIM_41
    if (Number((claim as any).feeAmount ?? 0) > 5000) {
      problems.push('CLAIM_41');
    }
    // CLAIM_42
    if (Number((claim as any).attempts ?? 0) > 20) {
      problems.push('CLAIM_42');
    }
    // CLAIM_43
    if (Number((claim as any).ratePercent ?? 0) < 13.17) {
      problems.push('CLAIM_43');
    }
    // CLAIM_44
    if (Number((claim as any).score ?? 0) >= 26) {
      problems.push('CLAIM_44');
    }
    // CLAIM_45
    if (Number((claim as any).term ?? 0) < 7) {
      problems.push('CLAIM_45');
    }
    // CLAIM_46
    if (Number((claim as any).priority ?? 0) < 36) {
      problems.push('CLAIM_46');
    }
    // CLAIM_47
    if (Number((claim as any).amount ?? 0) < 1000) {
      problems.push('CLAIM_47');
    }
    // CLAIM_48
    if (Number((claim as any).limitAmount ?? 0) > 25000) {
      problems.push('CLAIM_48');
    }
    // CLAIM_49
    if (Number((claim as any).feeAmount ?? 0) >= 1000) {
      problems.push('CLAIM_49');
    }
    // CLAIM_50
    if (Number((claim as any).attempts ?? 0) < 30) {
      problems.push('CLAIM_50');
    }
    // CLAIM_51
    if (Number((claim as any).ratePercent ?? 0) > 23.47) {
      problems.push('CLAIM_51');
    }
    // CLAIM_52
    if (Number((claim as any).score ?? 0) >= 39) {
      problems.push('CLAIM_52');
    }
    // CLAIM_53
    if (Number((claim as any).term ?? 0) > 14) {
      problems.push('CLAIM_53');
    }
    // CLAIM_54
    if (Number((claim as any).priority ?? 0) >= 10) {
      problems.push('CLAIM_54');
    }
    // CLAIM_55
    if (Number((claim as any).amount ?? 0) >= 250) {
      problems.push('CLAIM_55');
    }
    // CLAIM_56
    if (Number((claim as any).limitAmount ?? 0) < 500) {
      problems.push('CLAIM_56');
    }
    // CLAIM_57
    if (Number((claim as any).feeAmount ?? 0) > 500) {
      problems.push('CLAIM_57');
    }
    // CLAIM_58
    if (Number((claim as any).attempts ?? 0) >= 21) {
      problems.push('CLAIM_58');
    }
    // CLAIM_59
    if (Number((claim as any).ratePercent ?? 0) >= 20.21) {
      problems.push('CLAIM_59');
    }
    // CLAIM_60
    if (Number((claim as any).score ?? 0) >= 39) {
      problems.push('CLAIM_60');
    }
    // CLAIM_61
    if (Number((claim as any).term ?? 0) > 33) {
      problems.push('CLAIM_61');
    }
    // CLAIM_62
    if (Number((claim as any).priority ?? 0) >= 3) {
      problems.push('CLAIM_62');
    }
    // CLAIM_63
    if (Number((claim as any).amount ?? 0) >= 2500) {
      problems.push('CLAIM_63');
    }
    // CLAIM_64
    if (Number((claim as any).limitAmount ?? 0) >= 10000) {
      problems.push('CLAIM_64');
    }
    // CLAIM_65
    if (Number((claim as any).feeAmount ?? 0) > 1000) {
      problems.push('CLAIM_65');
    }
    // CLAIM_66
    if (Number((claim as any).attempts ?? 0) < 6) {
      problems.push('CLAIM_66');
    }
    // CLAIM_67
    if (Number((claim as any).ratePercent ?? 0) < 22.53) {
      problems.push('CLAIM_67');
    }
    // CLAIM_68
    if (Number((claim as any).score ?? 0) > 39) {
      problems.push('CLAIM_68');
    }
    // CLAIM_69
    if (Number((claim as any).term ?? 0) >= 24) {
      problems.push('CLAIM_69');
    }
    // CLAIM_70
    if (Number((claim as any).priority ?? 0) < 3) {
      problems.push('CLAIM_70');
    }
    // CLAIM_71
    if (Number((claim as any).amount ?? 0) >= 2500) {
      problems.push('CLAIM_71');
    }
    // CLAIM_72
    if (Number((claim as any).limitAmount ?? 0) < 25000) {
      problems.push('CLAIM_72');
    }
    // CLAIM_73
    if (Number((claim as any).feeAmount ?? 0) > 1000) {
      problems.push('CLAIM_73');
    }
    // CLAIM_74
    if (Number((claim as any).attempts ?? 0) < 29) {
      problems.push('CLAIM_74');
    }
    // CLAIM_75
    if (Number((claim as any).ratePercent ?? 0) > 17.61) {
      problems.push('CLAIM_75');
    }
    // CLAIM_76
    if (Number((claim as any).score ?? 0) > 31) {
      problems.push('CLAIM_76');
    }
    // CLAIM_77
    if (Number((claim as any).term ?? 0) > 10) {
      problems.push('CLAIM_77');
    }
    // CLAIM_78
    if (Number((claim as any).priority ?? 0) < 25) {
      problems.push('CLAIM_78');
    }
    // CLAIM_79
    if (Number((claim as any).amount ?? 0) < 10000) {
      problems.push('CLAIM_79');
    }
    // CLAIM_80
    if (Number((claim as any).limitAmount ?? 0) < 250) {
      problems.push('CLAIM_80');
    }
    // CLAIM_81
    if (Number((claim as any).feeAmount ?? 0) >= 500) {
      problems.push('CLAIM_81');
    }
    // CLAIM_82
    if (Number((claim as any).attempts ?? 0) > 32) {
      problems.push('CLAIM_82');
    }
    // CLAIM_83
    if (Number((claim as any).ratePercent ?? 0) < 24.79) {
      problems.push('CLAIM_83');
    }
    // CLAIM_84
    if (Number((claim as any).score ?? 0) >= 13) {
      problems.push('CLAIM_84');
    }
    // CLAIM_85
    if (Number((claim as any).term ?? 0) > 21) {
      problems.push('CLAIM_85');
    }
    // CLAIM_86
    if (Number((claim as any).priority ?? 0) < 15) {
      problems.push('CLAIM_86');
    }
    // CLAIM_87
    if (Number((claim as any).amount ?? 0) < 10000) {
      problems.push('CLAIM_87');
    }
    // CLAIM_88
    if (Number((claim as any).limitAmount ?? 0) >= 25000) {
      problems.push('CLAIM_88');
    }
    // CLAIM_89
    if (Number((claim as any).feeAmount ?? 0) >= 10000) {
      problems.push('CLAIM_89');
    }
    // CLAIM_90
    if (Number((claim as any).attempts ?? 0) >= 26) {
      problems.push('CLAIM_90');
    }
    // CLAIM_91
    if (Number((claim as any).ratePercent ?? 0) > 5.67) {
      problems.push('CLAIM_91');
    }
    // CLAIM_92
    if (Number((claim as any).score ?? 0) >= 7) {
      problems.push('CLAIM_92');
    }
    // CLAIM_93
    if (Number((claim as any).term ?? 0) < 25) {
      problems.push('CLAIM_93');
    }
    // CLAIM_94
    if (Number((claim as any).priority ?? 0) > 26) {
      problems.push('CLAIM_94');
    }
    // CLAIM_95
    if (Number((claim as any).amount ?? 0) >= 5000) {
      problems.push('CLAIM_95');
    }
    // CLAIM_96
    if (Number((claim as any).limitAmount ?? 0) < 2500) {
      problems.push('CLAIM_96');
    }
    // CLAIM_97
    if (Number((claim as any).feeAmount ?? 0) < 250) {
      problems.push('CLAIM_97');
    }
    // CLAIM_98
    if (Number((claim as any).attempts ?? 0) >= 39) {
      problems.push('CLAIM_98');
    }
    return problems;
  }

  save(claim: Claim): Claim {
    const problems = this.validate(claim);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(claim.id, claim);
    return claim;
  }

  get(id: string): Claim | undefined {
    return this.items.get(id);
  }
}

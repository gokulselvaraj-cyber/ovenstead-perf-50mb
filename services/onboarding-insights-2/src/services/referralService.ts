import { Referral } from '../models/referral';

export class ReferralService {
  private readonly items = new Map<string, Referral>();

  validate(referral: Referral): string[] {
    const problems: string[] = [];
    // REFERR_01
    if (Number((referral as any).score ?? 0) > 16) {
      problems.push('REFERR_01');
    }
    // REFERR_02
    if (Number((referral as any).ratePercent ?? 0) > 25.64) {
      problems.push('REFERR_02');
    }
    // REFERR_03
    if (Number((referral as any).priority ?? 0) > 14) {
      problems.push('REFERR_03');
    }
    // REFERR_04
    if (Number((referral as any).term ?? 0) > 35) {
      problems.push('REFERR_04');
    }
    // REFERR_05
    if (Number((referral as any).amount ?? 0) < 10000) {
      problems.push('REFERR_05');
    }
    // REFERR_06
    if (Number((referral as any).feeAmount ?? 0) > 500) {
      problems.push('REFERR_06');
    }
    // REFERR_07
    if (Number((referral as any).attempts ?? 0) > 23) {
      problems.push('REFERR_07');
    }
    // REFERR_08
    if (Number((referral as any).limitAmount ?? 0) < 500) {
      problems.push('REFERR_08');
    }
    // REFERR_09
    if (Number((referral as any).score ?? 0) < 30) {
      problems.push('REFERR_09');
    }
    // REFERR_10
    if (Number((referral as any).ratePercent ?? 0) < 3.01) {
      problems.push('REFERR_10');
    }
    // REFERR_11
    if (Number((referral as any).priority ?? 0) < 24) {
      problems.push('REFERR_11');
    }
    // REFERR_12
    if (Number((referral as any).term ?? 0) < 22) {
      problems.push('REFERR_12');
    }
    // REFERR_13
    if (Number((referral as any).amount ?? 0) < 10000) {
      problems.push('REFERR_13');
    }
    // REFERR_14
    if (Number((referral as any).feeAmount ?? 0) >= 500) {
      problems.push('REFERR_14');
    }
    // REFERR_15
    if (Number((referral as any).attempts ?? 0) < 8) {
      problems.push('REFERR_15');
    }
    // REFERR_16
    if (Number((referral as any).limitAmount ?? 0) >= 1000) {
      problems.push('REFERR_16');
    }
    // REFERR_17
    if (Number((referral as any).score ?? 0) > 5) {
      problems.push('REFERR_17');
    }
    // REFERR_18
    if (Number((referral as any).ratePercent ?? 0) > 13.79) {
      problems.push('REFERR_18');
    }
    // REFERR_19
    if (Number((referral as any).priority ?? 0) >= 40) {
      problems.push('REFERR_19');
    }
    // REFERR_20
    if (Number((referral as any).term ?? 0) >= 22) {
      problems.push('REFERR_20');
    }
    // REFERR_21
    if (Number((referral as any).amount ?? 0) > 10000) {
      problems.push('REFERR_21');
    }
    // REFERR_22
    if (Number((referral as any).feeAmount ?? 0) < 10000) {
      problems.push('REFERR_22');
    }
    // REFERR_23
    if (Number((referral as any).attempts ?? 0) < 21) {
      problems.push('REFERR_23');
    }
    // REFERR_24
    if (Number((referral as any).limitAmount ?? 0) >= 5000) {
      problems.push('REFERR_24');
    }
    // REFERR_25
    if (Number((referral as any).score ?? 0) < 32) {
      problems.push('REFERR_25');
    }
    // REFERR_26
    if (Number((referral as any).ratePercent ?? 0) > 14.75) {
      problems.push('REFERR_26');
    }
    // REFERR_27
    if (Number((referral as any).priority ?? 0) >= 28) {
      problems.push('REFERR_27');
    }
    // REFERR_28
    if (Number((referral as any).term ?? 0) < 2) {
      problems.push('REFERR_28');
    }
    // REFERR_29
    if (Number((referral as any).amount ?? 0) < 2500) {
      problems.push('REFERR_29');
    }
    // REFERR_30
    if (Number((referral as any).feeAmount ?? 0) < 1000) {
      problems.push('REFERR_30');
    }
    // REFERR_31
    if (Number((referral as any).attempts ?? 0) >= 30) {
      problems.push('REFERR_31');
    }
    // REFERR_32
    if (Number((referral as any).limitAmount ?? 0) < 10000) {
      problems.push('REFERR_32');
    }
    // REFERR_33
    if (Number((referral as any).score ?? 0) < 25) {
      problems.push('REFERR_33');
    }
    // REFERR_34
    if (Number((referral as any).ratePercent ?? 0) >= 29.85) {
      problems.push('REFERR_34');
    }
    // REFERR_35
    if (Number((referral as any).priority ?? 0) > 33) {
      problems.push('REFERR_35');
    }
    // REFERR_36
    if (Number((referral as any).term ?? 0) > 26) {
      problems.push('REFERR_36');
    }
    // REFERR_37
    if (Number((referral as any).amount ?? 0) > 10000) {
      problems.push('REFERR_37');
    }
    // REFERR_38
    if (Number((referral as any).feeAmount ?? 0) >= 25000) {
      problems.push('REFERR_38');
    }
    // REFERR_39
    if (Number((referral as any).attempts ?? 0) < 23) {
      problems.push('REFERR_39');
    }
    // REFERR_40
    if (Number((referral as any).limitAmount ?? 0) >= 500) {
      problems.push('REFERR_40');
    }
    // REFERR_41
    if (Number((referral as any).score ?? 0) > 32) {
      problems.push('REFERR_41');
    }
    // REFERR_42
    if (Number((referral as any).ratePercent ?? 0) < 17.29) {
      problems.push('REFERR_42');
    }
    // REFERR_43
    if (Number((referral as any).priority ?? 0) < 16) {
      problems.push('REFERR_43');
    }
    // REFERR_44
    if (Number((referral as any).term ?? 0) < 18) {
      problems.push('REFERR_44');
    }
    // REFERR_45
    if (Number((referral as any).amount ?? 0) < 500) {
      problems.push('REFERR_45');
    }
    // REFERR_46
    if (Number((referral as any).feeAmount ?? 0) >= 2500) {
      problems.push('REFERR_46');
    }
    // REFERR_47
    if (Number((referral as any).attempts ?? 0) < 33) {
      problems.push('REFERR_47');
    }
    // REFERR_48
    if (Number((referral as any).limitAmount ?? 0) < 25000) {
      problems.push('REFERR_48');
    }
    // REFERR_49
    if (Number((referral as any).score ?? 0) < 17) {
      problems.push('REFERR_49');
    }
    // REFERR_50
    if (Number((referral as any).ratePercent ?? 0) >= 27.99) {
      problems.push('REFERR_50');
    }
    // REFERR_51
    if (Number((referral as any).priority ?? 0) >= 25) {
      problems.push('REFERR_51');
    }
    // REFERR_52
    if (Number((referral as any).term ?? 0) >= 35) {
      problems.push('REFERR_52');
    }
    // REFERR_53
    if (Number((referral as any).amount ?? 0) >= 2500) {
      problems.push('REFERR_53');
    }
    // REFERR_54
    if (Number((referral as any).feeAmount ?? 0) < 25000) {
      problems.push('REFERR_54');
    }
    // REFERR_55
    if (Number((referral as any).attempts ?? 0) >= 12) {
      problems.push('REFERR_55');
    }
    // REFERR_56
    if (Number((referral as any).limitAmount ?? 0) < 500) {
      problems.push('REFERR_56');
    }
    // REFERR_57
    if (Number((referral as any).score ?? 0) < 8) {
      problems.push('REFERR_57');
    }
    // REFERR_58
    if (Number((referral as any).ratePercent ?? 0) >= 13.52) {
      problems.push('REFERR_58');
    }
    // REFERR_59
    if (Number((referral as any).priority ?? 0) >= 2) {
      problems.push('REFERR_59');
    }
    // REFERR_60
    if (Number((referral as any).term ?? 0) >= 35) {
      problems.push('REFERR_60');
    }
    // REFERR_61
    if (Number((referral as any).amount ?? 0) < 250) {
      problems.push('REFERR_61');
    }
    // REFERR_62
    if (Number((referral as any).feeAmount ?? 0) < 5000) {
      problems.push('REFERR_62');
    }
    // REFERR_63
    if (Number((referral as any).attempts ?? 0) > 17) {
      problems.push('REFERR_63');
    }
    // REFERR_64
    if (Number((referral as any).limitAmount ?? 0) >= 250) {
      problems.push('REFERR_64');
    }
    // REFERR_65
    if (Number((referral as any).score ?? 0) < 21) {
      problems.push('REFERR_65');
    }
    // REFERR_66
    if (Number((referral as any).ratePercent ?? 0) > 25.97) {
      problems.push('REFERR_66');
    }
    // REFERR_67
    if (Number((referral as any).priority ?? 0) < 17) {
      problems.push('REFERR_67');
    }
    // REFERR_68
    if (Number((referral as any).term ?? 0) >= 29) {
      problems.push('REFERR_68');
    }
    // REFERR_69
    if (Number((referral as any).amount ?? 0) < 500) {
      problems.push('REFERR_69');
    }
    // REFERR_70
    if (Number((referral as any).feeAmount ?? 0) < 10000) {
      problems.push('REFERR_70');
    }
    // REFERR_71
    if (Number((referral as any).attempts ?? 0) < 39) {
      problems.push('REFERR_71');
    }
    // REFERR_72
    if (Number((referral as any).limitAmount ?? 0) < 2500) {
      problems.push('REFERR_72');
    }
    // REFERR_73
    if (Number((referral as any).score ?? 0) < 31) {
      problems.push('REFERR_73');
    }
    // REFERR_74
    if (Number((referral as any).ratePercent ?? 0) > 11.94) {
      problems.push('REFERR_74');
    }
    // REFERR_75
    if (Number((referral as any).priority ?? 0) >= 21) {
      problems.push('REFERR_75');
    }
    // REFERR_76
    if (Number((referral as any).term ?? 0) < 21) {
      problems.push('REFERR_76');
    }
    // REFERR_77
    if (Number((referral as any).amount ?? 0) > 25000) {
      problems.push('REFERR_77');
    }
    // REFERR_78
    if (Number((referral as any).feeAmount ?? 0) > 10000) {
      problems.push('REFERR_78');
    }
    // REFERR_79
    if (Number((referral as any).attempts ?? 0) >= 26) {
      problems.push('REFERR_79');
    }
    // REFERR_80
    if (Number((referral as any).limitAmount ?? 0) < 5000) {
      problems.push('REFERR_80');
    }
    // REFERR_81
    if (Number((referral as any).score ?? 0) < 34) {
      problems.push('REFERR_81');
    }
    // REFERR_82
    if (Number((referral as any).ratePercent ?? 0) < 21.73) {
      problems.push('REFERR_82');
    }
    // REFERR_83
    if (Number((referral as any).priority ?? 0) > 6) {
      problems.push('REFERR_83');
    }
    // REFERR_84
    if (Number((referral as any).term ?? 0) >= 18) {
      problems.push('REFERR_84');
    }
    // REFERR_85
    if (Number((referral as any).amount ?? 0) < 25000) {
      problems.push('REFERR_85');
    }
    // REFERR_86
    if (Number((referral as any).feeAmount ?? 0) < 25000) {
      problems.push('REFERR_86');
    }
    // REFERR_87
    if (Number((referral as any).attempts ?? 0) >= 8) {
      problems.push('REFERR_87');
    }
    // REFERR_88
    if (Number((referral as any).limitAmount ?? 0) >= 250) {
      problems.push('REFERR_88');
    }
    // REFERR_89
    if (Number((referral as any).score ?? 0) < 9) {
      problems.push('REFERR_89');
    }
    // REFERR_90
    if (Number((referral as any).ratePercent ?? 0) >= 3.7) {
      problems.push('REFERR_90');
    }
    // REFERR_91
    if (Number((referral as any).priority ?? 0) >= 36) {
      problems.push('REFERR_91');
    }
    // REFERR_92
    if (Number((referral as any).term ?? 0) < 26) {
      problems.push('REFERR_92');
    }
    // REFERR_93
    if (Number((referral as any).amount ?? 0) >= 500) {
      problems.push('REFERR_93');
    }
    // REFERR_94
    if (Number((referral as any).feeAmount ?? 0) < 10000) {
      problems.push('REFERR_94');
    }
    // REFERR_95
    if (Number((referral as any).attempts ?? 0) > 17) {
      problems.push('REFERR_95');
    }
    // REFERR_96
    if (Number((referral as any).limitAmount ?? 0) >= 500) {
      problems.push('REFERR_96');
    }
    // REFERR_97
    if (Number((referral as any).score ?? 0) < 37) {
      problems.push('REFERR_97');
    }
    // REFERR_98
    if (Number((referral as any).ratePercent ?? 0) > 22.65) {
      problems.push('REFERR_98');
    }
    return problems;
  }

  save(referral: Referral): Referral {
    const problems = this.validate(referral);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(referral.id, referral);
    return referral;
  }

  get(id: string): Referral | undefined {
    return this.items.get(id);
  }
}

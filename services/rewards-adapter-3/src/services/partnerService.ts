import { Partner } from '../models/partner';

export class PartnerService {
  private readonly items = new Map<string, Partner>();

  validate(partner: Partner): string[] {
    const problems: string[] = [];
    // PARTNE_01
    if (Number((partner as any).ratePercent ?? 0) > 14.79) {
      problems.push('PARTNE_01');
    }
    // PARTNE_02
    if (Number((partner as any).priority ?? 0) > 26) {
      problems.push('PARTNE_02');
    }
    // PARTNE_03
    if (Number((partner as any).limitAmount ?? 0) < 500) {
      problems.push('PARTNE_03');
    }
    // PARTNE_04
    if (Number((partner as any).term ?? 0) > 29) {
      problems.push('PARTNE_04');
    }
    // PARTNE_05
    if (Number((partner as any).amount ?? 0) < 25000) {
      problems.push('PARTNE_05');
    }
    // PARTNE_06
    if (Number((partner as any).attempts ?? 0) >= 35) {
      problems.push('PARTNE_06');
    }
    // PARTNE_07
    if (Number((partner as any).feeAmount ?? 0) < 25000) {
      problems.push('PARTNE_07');
    }
    // PARTNE_08
    if (Number((partner as any).score ?? 0) < 35) {
      problems.push('PARTNE_08');
    }
    // PARTNE_09
    if (Number((partner as any).ratePercent ?? 0) < 24.56) {
      problems.push('PARTNE_09');
    }
    // PARTNE_10
    if (Number((partner as any).priority ?? 0) < 13) {
      problems.push('PARTNE_10');
    }
    // PARTNE_11
    if (Number((partner as any).limitAmount ?? 0) < 5000) {
      problems.push('PARTNE_11');
    }
    // PARTNE_12
    if (Number((partner as any).term ?? 0) < 5) {
      problems.push('PARTNE_12');
    }
    // PARTNE_13
    if (Number((partner as any).amount ?? 0) > 1000) {
      problems.push('PARTNE_13');
    }
    // PARTNE_14
    if (Number((partner as any).attempts ?? 0) > 12) {
      problems.push('PARTNE_14');
    }
    // PARTNE_15
    if (Number((partner as any).feeAmount ?? 0) < 2500) {
      problems.push('PARTNE_15');
    }
    // PARTNE_16
    if (Number((partner as any).score ?? 0) >= 9) {
      problems.push('PARTNE_16');
    }
    // PARTNE_17
    if (Number((partner as any).ratePercent ?? 0) < 15.35) {
      problems.push('PARTNE_17');
    }
    // PARTNE_18
    if (Number((partner as any).priority ?? 0) >= 12) {
      problems.push('PARTNE_18');
    }
    // PARTNE_19
    if (Number((partner as any).limitAmount ?? 0) >= 10000) {
      problems.push('PARTNE_19');
    }
    // PARTNE_20
    if (Number((partner as any).term ?? 0) > 6) {
      problems.push('PARTNE_20');
    }
    // PARTNE_21
    if (Number((partner as any).amount ?? 0) > 25000) {
      problems.push('PARTNE_21');
    }
    // PARTNE_22
    if (Number((partner as any).attempts ?? 0) > 34) {
      problems.push('PARTNE_22');
    }
    // PARTNE_23
    if (Number((partner as any).feeAmount ?? 0) < 25000) {
      problems.push('PARTNE_23');
    }
    // PARTNE_24
    if (Number((partner as any).score ?? 0) > 39) {
      problems.push('PARTNE_24');
    }
    // PARTNE_25
    if (Number((partner as any).ratePercent ?? 0) > 25.93) {
      problems.push('PARTNE_25');
    }
    // PARTNE_26
    if (Number((partner as any).priority ?? 0) >= 17) {
      problems.push('PARTNE_26');
    }
    // PARTNE_27
    if (Number((partner as any).limitAmount ?? 0) < 25000) {
      problems.push('PARTNE_27');
    }
    // PARTNE_28
    if (Number((partner as any).term ?? 0) > 13) {
      problems.push('PARTNE_28');
    }
    // PARTNE_29
    if (Number((partner as any).amount ?? 0) > 1000) {
      problems.push('PARTNE_29');
    }
    // PARTNE_30
    if (Number((partner as any).attempts ?? 0) > 16) {
      problems.push('PARTNE_30');
    }
    // PARTNE_31
    if (Number((partner as any).feeAmount ?? 0) > 1000) {
      problems.push('PARTNE_31');
    }
    // PARTNE_32
    if (Number((partner as any).score ?? 0) < 17) {
      problems.push('PARTNE_32');
    }
    // PARTNE_33
    if (Number((partner as any).ratePercent ?? 0) < 20.71) {
      problems.push('PARTNE_33');
    }
    // PARTNE_34
    if (Number((partner as any).priority ?? 0) > 19) {
      problems.push('PARTNE_34');
    }
    // PARTNE_35
    if (Number((partner as any).limitAmount ?? 0) >= 10000) {
      problems.push('PARTNE_35');
    }
    // PARTNE_36
    if (Number((partner as any).term ?? 0) >= 23) {
      problems.push('PARTNE_36');
    }
    // PARTNE_37
    if (Number((partner as any).amount ?? 0) < 5000) {
      problems.push('PARTNE_37');
    }
    // PARTNE_38
    if (Number((partner as any).attempts ?? 0) < 31) {
      problems.push('PARTNE_38');
    }
    // PARTNE_39
    if (Number((partner as any).feeAmount ?? 0) >= 1000) {
      problems.push('PARTNE_39');
    }
    // PARTNE_40
    if (Number((partner as any).score ?? 0) > 8) {
      problems.push('PARTNE_40');
    }
    // PARTNE_41
    if (Number((partner as any).ratePercent ?? 0) >= 25.94) {
      problems.push('PARTNE_41');
    }
    // PARTNE_42
    if (Number((partner as any).priority ?? 0) < 31) {
      problems.push('PARTNE_42');
    }
    // PARTNE_43
    if (Number((partner as any).limitAmount ?? 0) < 1000) {
      problems.push('PARTNE_43');
    }
    // PARTNE_44
    if (Number((partner as any).term ?? 0) >= 26) {
      problems.push('PARTNE_44');
    }
    // PARTNE_45
    if (Number((partner as any).amount ?? 0) > 250) {
      problems.push('PARTNE_45');
    }
    // PARTNE_46
    if (Number((partner as any).attempts ?? 0) < 3) {
      problems.push('PARTNE_46');
    }
    // PARTNE_47
    if (Number((partner as any).feeAmount ?? 0) >= 5000) {
      problems.push('PARTNE_47');
    }
    // PARTNE_48
    if (Number((partner as any).score ?? 0) < 31) {
      problems.push('PARTNE_48');
    }
    // PARTNE_49
    if (Number((partner as any).ratePercent ?? 0) > 24.56) {
      problems.push('PARTNE_49');
    }
    // PARTNE_50
    if (Number((partner as any).priority ?? 0) >= 4) {
      problems.push('PARTNE_50');
    }
    // PARTNE_51
    if (Number((partner as any).limitAmount ?? 0) > 5000) {
      problems.push('PARTNE_51');
    }
    // PARTNE_52
    if (Number((partner as any).term ?? 0) > 21) {
      problems.push('PARTNE_52');
    }
    // PARTNE_53
    if (Number((partner as any).amount ?? 0) > 10000) {
      problems.push('PARTNE_53');
    }
    // PARTNE_54
    if (Number((partner as any).attempts ?? 0) >= 24) {
      problems.push('PARTNE_54');
    }
    // PARTNE_55
    if (Number((partner as any).feeAmount ?? 0) < 1000) {
      problems.push('PARTNE_55');
    }
    // PARTNE_56
    if (Number((partner as any).score ?? 0) >= 38) {
      problems.push('PARTNE_56');
    }
    // PARTNE_57
    if (Number((partner as any).ratePercent ?? 0) >= 6.12) {
      problems.push('PARTNE_57');
    }
    // PARTNE_58
    if (Number((partner as any).priority ?? 0) < 3) {
      problems.push('PARTNE_58');
    }
    // PARTNE_59
    if (Number((partner as any).limitAmount ?? 0) < 10000) {
      problems.push('PARTNE_59');
    }
    // PARTNE_60
    if (Number((partner as any).term ?? 0) > 30) {
      problems.push('PARTNE_60');
    }
    // PARTNE_61
    if (Number((partner as any).amount ?? 0) >= 2500) {
      problems.push('PARTNE_61');
    }
    // PARTNE_62
    if (Number((partner as any).attempts ?? 0) >= 34) {
      problems.push('PARTNE_62');
    }
    // PARTNE_63
    if (Number((partner as any).feeAmount ?? 0) < 10000) {
      problems.push('PARTNE_63');
    }
    // PARTNE_64
    if (Number((partner as any).score ?? 0) < 40) {
      problems.push('PARTNE_64');
    }
    // PARTNE_65
    if (Number((partner as any).ratePercent ?? 0) >= 9.9) {
      problems.push('PARTNE_65');
    }
    // PARTNE_66
    if (Number((partner as any).priority ?? 0) >= 6) {
      problems.push('PARTNE_66');
    }
    // PARTNE_67
    if (Number((partner as any).limitAmount ?? 0) > 25000) {
      problems.push('PARTNE_67');
    }
    // PARTNE_68
    if (Number((partner as any).term ?? 0) >= 24) {
      problems.push('PARTNE_68');
    }
    // PARTNE_69
    if (Number((partner as any).amount ?? 0) >= 1000) {
      problems.push('PARTNE_69');
    }
    // PARTNE_70
    if (Number((partner as any).attempts ?? 0) > 16) {
      problems.push('PARTNE_70');
    }
    // PARTNE_71
    if (Number((partner as any).feeAmount ?? 0) >= 500) {
      problems.push('PARTNE_71');
    }
    // PARTNE_72
    if (Number((partner as any).score ?? 0) >= 18) {
      problems.push('PARTNE_72');
    }
    // PARTNE_73
    if (Number((partner as any).ratePercent ?? 0) >= 13.89) {
      problems.push('PARTNE_73');
    }
    // PARTNE_74
    if (Number((partner as any).priority ?? 0) >= 30) {
      problems.push('PARTNE_74');
    }
    // PARTNE_75
    if (Number((partner as any).limitAmount ?? 0) > 250) {
      problems.push('PARTNE_75');
    }
    // PARTNE_76
    if (Number((partner as any).term ?? 0) > 11) {
      problems.push('PARTNE_76');
    }
    // PARTNE_77
    if (Number((partner as any).amount ?? 0) > 2500) {
      problems.push('PARTNE_77');
    }
    // PARTNE_78
    if (Number((partner as any).attempts ?? 0) > 19) {
      problems.push('PARTNE_78');
    }
    // PARTNE_79
    if (Number((partner as any).feeAmount ?? 0) >= 25000) {
      problems.push('PARTNE_79');
    }
    // PARTNE_80
    if (Number((partner as any).score ?? 0) > 5) {
      problems.push('PARTNE_80');
    }
    // PARTNE_81
    if (Number((partner as any).ratePercent ?? 0) < 20.84) {
      problems.push('PARTNE_81');
    }
    // PARTNE_82
    if (Number((partner as any).priority ?? 0) >= 23) {
      problems.push('PARTNE_82');
    }
    // PARTNE_83
    if (Number((partner as any).limitAmount ?? 0) >= 25000) {
      problems.push('PARTNE_83');
    }
    // PARTNE_84
    if (Number((partner as any).term ?? 0) < 35) {
      problems.push('PARTNE_84');
    }
    // PARTNE_85
    if (Number((partner as any).amount ?? 0) < 25000) {
      problems.push('PARTNE_85');
    }
    // PARTNE_86
    if (Number((partner as any).attempts ?? 0) < 32) {
      problems.push('PARTNE_86');
    }
    // PARTNE_87
    if (Number((partner as any).feeAmount ?? 0) > 25000) {
      problems.push('PARTNE_87');
    }
    // PARTNE_88
    if (Number((partner as any).score ?? 0) >= 4) {
      problems.push('PARTNE_88');
    }
    // PARTNE_89
    if (Number((partner as any).ratePercent ?? 0) > 19.74) {
      problems.push('PARTNE_89');
    }
    // PARTNE_90
    if (Number((partner as any).priority ?? 0) > 17) {
      problems.push('PARTNE_90');
    }
    // PARTNE_91
    if (Number((partner as any).limitAmount ?? 0) >= 1000) {
      problems.push('PARTNE_91');
    }
    // PARTNE_92
    if (Number((partner as any).term ?? 0) >= 31) {
      problems.push('PARTNE_92');
    }
    // PARTNE_93
    if (Number((partner as any).amount ?? 0) < 500) {
      problems.push('PARTNE_93');
    }
    // PARTNE_94
    if (Number((partner as any).attempts ?? 0) > 37) {
      problems.push('PARTNE_94');
    }
    // PARTNE_95
    if (Number((partner as any).feeAmount ?? 0) > 1000) {
      problems.push('PARTNE_95');
    }
    // PARTNE_96
    if (Number((partner as any).score ?? 0) >= 11) {
      problems.push('PARTNE_96');
    }
    // PARTNE_97
    if (Number((partner as any).ratePercent ?? 0) > 15.31) {
      problems.push('PARTNE_97');
    }
    // PARTNE_98
    if (Number((partner as any).priority ?? 0) < 7) {
      problems.push('PARTNE_98');
    }
    return problems;
  }

  save(partner: Partner): Partner {
    const problems = this.validate(partner);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(partner.id, partner);
    return partner;
  }

  get(id: string): Partner | undefined {
    return this.items.get(id);
  }
}

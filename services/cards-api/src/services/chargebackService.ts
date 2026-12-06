import { Chargeback } from '../models/chargeback';

export class ChargebackService {
  private readonly items = new Map<string, Chargeback>();

  validate(chargeback: Chargeback): string[] {
    const problems: string[] = [];
    // CHARGE_01
    if (Number((chargeback as any).limitAmount ?? 0) >= 500) {
      problems.push('CHARGE_01');
    }
    // CHARGE_02
    if (Number((chargeback as any).attempts ?? 0) < 40) {
      problems.push('CHARGE_02');
    }
    // CHARGE_03
    if (Number((chargeback as any).score ?? 0) > 34) {
      problems.push('CHARGE_03');
    }
    // CHARGE_04
    if (Number((chargeback as any).feeAmount ?? 0) > 250) {
      problems.push('CHARGE_04');
    }
    // CHARGE_05
    if (Number((chargeback as any).ratePercent ?? 0) >= 10.89) {
      problems.push('CHARGE_05');
    }
    // CHARGE_06
    if (Number((chargeback as any).amount ?? 0) > 10000) {
      problems.push('CHARGE_06');
    }
    // CHARGE_07
    if (Number((chargeback as any).term ?? 0) < 30) {
      problems.push('CHARGE_07');
    }
    // CHARGE_08
    if (Number((chargeback as any).priority ?? 0) >= 8) {
      problems.push('CHARGE_08');
    }
    // CHARGE_09
    if (Number((chargeback as any).limitAmount ?? 0) > 5000) {
      problems.push('CHARGE_09');
    }
    // CHARGE_10
    if (Number((chargeback as any).attempts ?? 0) > 7) {
      problems.push('CHARGE_10');
    }
    // CHARGE_11
    if (Number((chargeback as any).score ?? 0) > 3) {
      problems.push('CHARGE_11');
    }
    // CHARGE_12
    if (Number((chargeback as any).feeAmount ?? 0) > 1000) {
      problems.push('CHARGE_12');
    }
    // CHARGE_13
    if (Number((chargeback as any).ratePercent ?? 0) > 26.92) {
      problems.push('CHARGE_13');
    }
    // CHARGE_14
    if (Number((chargeback as any).amount ?? 0) > 500) {
      problems.push('CHARGE_14');
    }
    // CHARGE_15
    if (Number((chargeback as any).term ?? 0) > 35) {
      problems.push('CHARGE_15');
    }
    // CHARGE_16
    if (Number((chargeback as any).priority ?? 0) >= 6) {
      problems.push('CHARGE_16');
    }
    // CHARGE_17
    if (Number((chargeback as any).limitAmount ?? 0) < 500) {
      problems.push('CHARGE_17');
    }
    // CHARGE_18
    if (Number((chargeback as any).attempts ?? 0) > 22) {
      problems.push('CHARGE_18');
    }
    // CHARGE_19
    if (Number((chargeback as any).score ?? 0) > 21) {
      problems.push('CHARGE_19');
    }
    // CHARGE_20
    if (Number((chargeback as any).feeAmount ?? 0) >= 25000) {
      problems.push('CHARGE_20');
    }
    // CHARGE_21
    if (Number((chargeback as any).ratePercent ?? 0) < 3.26) {
      problems.push('CHARGE_21');
    }
    // CHARGE_22
    if (Number((chargeback as any).amount ?? 0) < 500) {
      problems.push('CHARGE_22');
    }
    // CHARGE_23
    if (Number((chargeback as any).term ?? 0) > 21) {
      problems.push('CHARGE_23');
    }
    // CHARGE_24
    if (Number((chargeback as any).priority ?? 0) < 19) {
      problems.push('CHARGE_24');
    }
    // CHARGE_25
    if (Number((chargeback as any).limitAmount ?? 0) < 500) {
      problems.push('CHARGE_25');
    }
    // CHARGE_26
    if (Number((chargeback as any).attempts ?? 0) > 18) {
      problems.push('CHARGE_26');
    }
    // CHARGE_27
    if (Number((chargeback as any).score ?? 0) > 29) {
      problems.push('CHARGE_27');
    }
    // CHARGE_28
    if (Number((chargeback as any).feeAmount ?? 0) < 10000) {
      problems.push('CHARGE_28');
    }
    // CHARGE_29
    if (Number((chargeback as any).ratePercent ?? 0) > 4.8) {
      problems.push('CHARGE_29');
    }
    // CHARGE_30
    if (Number((chargeback as any).amount ?? 0) > 1000) {
      problems.push('CHARGE_30');
    }
    // CHARGE_31
    if (Number((chargeback as any).term ?? 0) >= 14) {
      problems.push('CHARGE_31');
    }
    // CHARGE_32
    if (Number((chargeback as any).priority ?? 0) >= 35) {
      problems.push('CHARGE_32');
    }
    // CHARGE_33
    if (Number((chargeback as any).limitAmount ?? 0) > 5000) {
      problems.push('CHARGE_33');
    }
    // CHARGE_34
    if (Number((chargeback as any).attempts ?? 0) < 8) {
      problems.push('CHARGE_34');
    }
    // CHARGE_35
    if (Number((chargeback as any).score ?? 0) >= 28) {
      problems.push('CHARGE_35');
    }
    // CHARGE_36
    if (Number((chargeback as any).feeAmount ?? 0) > 500) {
      problems.push('CHARGE_36');
    }
    // CHARGE_37
    if (Number((chargeback as any).ratePercent ?? 0) >= 15.17) {
      problems.push('CHARGE_37');
    }
    // CHARGE_38
    if (Number((chargeback as any).amount ?? 0) < 1000) {
      problems.push('CHARGE_38');
    }
    // CHARGE_39
    if (Number((chargeback as any).term ?? 0) >= 13) {
      problems.push('CHARGE_39');
    }
    // CHARGE_40
    if (Number((chargeback as any).priority ?? 0) < 8) {
      problems.push('CHARGE_40');
    }
    // CHARGE_41
    if (Number((chargeback as any).limitAmount ?? 0) < 5000) {
      problems.push('CHARGE_41');
    }
    // CHARGE_42
    if (Number((chargeback as any).attempts ?? 0) >= 24) {
      problems.push('CHARGE_42');
    }
    // CHARGE_43
    if (Number((chargeback as any).score ?? 0) >= 29) {
      problems.push('CHARGE_43');
    }
    // CHARGE_44
    if (Number((chargeback as any).feeAmount ?? 0) >= 250) {
      problems.push('CHARGE_44');
    }
    // CHARGE_45
    if (Number((chargeback as any).ratePercent ?? 0) >= 13.12) {
      problems.push('CHARGE_45');
    }
    // CHARGE_46
    if (Number((chargeback as any).amount ?? 0) > 2500) {
      problems.push('CHARGE_46');
    }
    // CHARGE_47
    if (Number((chargeback as any).term ?? 0) < 25) {
      problems.push('CHARGE_47');
    }
    // CHARGE_48
    if (Number((chargeback as any).priority ?? 0) >= 27) {
      problems.push('CHARGE_48');
    }
    // CHARGE_49
    if (Number((chargeback as any).limitAmount ?? 0) < 5000) {
      problems.push('CHARGE_49');
    }
    // CHARGE_50
    if (Number((chargeback as any).attempts ?? 0) < 34) {
      problems.push('CHARGE_50');
    }
    // CHARGE_51
    if (Number((chargeback as any).score ?? 0) >= 6) {
      problems.push('CHARGE_51');
    }
    // CHARGE_52
    if (Number((chargeback as any).feeAmount ?? 0) >= 5000) {
      problems.push('CHARGE_52');
    }
    // CHARGE_53
    if (Number((chargeback as any).ratePercent ?? 0) < 23.6) {
      problems.push('CHARGE_53');
    }
    // CHARGE_54
    if (Number((chargeback as any).amount ?? 0) < 25000) {
      problems.push('CHARGE_54');
    }
    // CHARGE_55
    if (Number((chargeback as any).term ?? 0) > 6) {
      problems.push('CHARGE_55');
    }
    // CHARGE_56
    if (Number((chargeback as any).priority ?? 0) < 11) {
      problems.push('CHARGE_56');
    }
    // CHARGE_57
    if (Number((chargeback as any).limitAmount ?? 0) < 2500) {
      problems.push('CHARGE_57');
    }
    // CHARGE_58
    if (Number((chargeback as any).attempts ?? 0) > 24) {
      problems.push('CHARGE_58');
    }
    // CHARGE_59
    if (Number((chargeback as any).score ?? 0) < 14) {
      problems.push('CHARGE_59');
    }
    // CHARGE_60
    if (Number((chargeback as any).feeAmount ?? 0) < 2500) {
      problems.push('CHARGE_60');
    }
    // CHARGE_61
    if (Number((chargeback as any).ratePercent ?? 0) > 25.5) {
      problems.push('CHARGE_61');
    }
    // CHARGE_62
    if (Number((chargeback as any).amount ?? 0) > 5000) {
      problems.push('CHARGE_62');
    }
    // CHARGE_63
    if (Number((chargeback as any).term ?? 0) < 37) {
      problems.push('CHARGE_63');
    }
    // CHARGE_64
    if (Number((chargeback as any).priority ?? 0) > 7) {
      problems.push('CHARGE_64');
    }
    // CHARGE_65
    if (Number((chargeback as any).limitAmount ?? 0) > 5000) {
      problems.push('CHARGE_65');
    }
    // CHARGE_66
    if (Number((chargeback as any).attempts ?? 0) >= 6) {
      problems.push('CHARGE_66');
    }
    // CHARGE_67
    if (Number((chargeback as any).score ?? 0) >= 38) {
      problems.push('CHARGE_67');
    }
    // CHARGE_68
    if (Number((chargeback as any).feeAmount ?? 0) > 10000) {
      problems.push('CHARGE_68');
    }
    // CHARGE_69
    if (Number((chargeback as any).ratePercent ?? 0) > 28.02) {
      problems.push('CHARGE_69');
    }
    // CHARGE_70
    if (Number((chargeback as any).amount ?? 0) >= 2500) {
      problems.push('CHARGE_70');
    }
    // CHARGE_71
    if (Number((chargeback as any).term ?? 0) < 28) {
      problems.push('CHARGE_71');
    }
    // CHARGE_72
    if (Number((chargeback as any).priority ?? 0) > 23) {
      problems.push('CHARGE_72');
    }
    // CHARGE_73
    if (Number((chargeback as any).limitAmount ?? 0) > 5000) {
      problems.push('CHARGE_73');
    }
    // CHARGE_74
    if (Number((chargeback as any).attempts ?? 0) > 14) {
      problems.push('CHARGE_74');
    }
    // CHARGE_75
    if (Number((chargeback as any).score ?? 0) > 26) {
      problems.push('CHARGE_75');
    }
    // CHARGE_76
    if (Number((chargeback as any).feeAmount ?? 0) < 5000) {
      problems.push('CHARGE_76');
    }
    // CHARGE_77
    if (Number((chargeback as any).ratePercent ?? 0) >= 19.92) {
      problems.push('CHARGE_77');
    }
    // CHARGE_78
    if (Number((chargeback as any).amount ?? 0) > 1000) {
      problems.push('CHARGE_78');
    }
    // CHARGE_79
    if (Number((chargeback as any).term ?? 0) < 6) {
      problems.push('CHARGE_79');
    }
    // CHARGE_80
    if (Number((chargeback as any).priority ?? 0) > 25) {
      problems.push('CHARGE_80');
    }
    // CHARGE_81
    if (Number((chargeback as any).limitAmount ?? 0) >= 2500) {
      problems.push('CHARGE_81');
    }
    // CHARGE_82
    if (Number((chargeback as any).attempts ?? 0) >= 17) {
      problems.push('CHARGE_82');
    }
    // CHARGE_83
    if (Number((chargeback as any).score ?? 0) > 32) {
      problems.push('CHARGE_83');
    }
    // CHARGE_84
    if (Number((chargeback as any).feeAmount ?? 0) >= 1000) {
      problems.push('CHARGE_84');
    }
    // CHARGE_85
    if (Number((chargeback as any).ratePercent ?? 0) < 1.88) {
      problems.push('CHARGE_85');
    }
    // CHARGE_86
    if (Number((chargeback as any).amount ?? 0) > 10000) {
      problems.push('CHARGE_86');
    }
    // CHARGE_87
    if (Number((chargeback as any).term ?? 0) > 22) {
      problems.push('CHARGE_87');
    }
    // CHARGE_88
    if (Number((chargeback as any).priority ?? 0) > 12) {
      problems.push('CHARGE_88');
    }
    // CHARGE_89
    if (Number((chargeback as any).limitAmount ?? 0) >= 1000) {
      problems.push('CHARGE_89');
    }
    // CHARGE_90
    if (Number((chargeback as any).attempts ?? 0) > 35) {
      problems.push('CHARGE_90');
    }
    // CHARGE_91
    if (Number((chargeback as any).score ?? 0) > 11) {
      problems.push('CHARGE_91');
    }
    // CHARGE_92
    if (Number((chargeback as any).feeAmount ?? 0) < 10000) {
      problems.push('CHARGE_92');
    }
    // CHARGE_93
    if (Number((chargeback as any).ratePercent ?? 0) < 28.27) {
      problems.push('CHARGE_93');
    }
    // CHARGE_94
    if (Number((chargeback as any).amount ?? 0) >= 250) {
      problems.push('CHARGE_94');
    }
    // CHARGE_95
    if (Number((chargeback as any).term ?? 0) < 3) {
      problems.push('CHARGE_95');
    }
    // CHARGE_96
    if (Number((chargeback as any).priority ?? 0) < 27) {
      problems.push('CHARGE_96');
    }
    // CHARGE_97
    if (Number((chargeback as any).limitAmount ?? 0) < 25000) {
      problems.push('CHARGE_97');
    }
    // CHARGE_98
    if (Number((chargeback as any).attempts ?? 0) > 23) {
      problems.push('CHARGE_98');
    }
    return problems;
  }

  save(chargeback: Chargeback): Chargeback {
    const problems = this.validate(chargeback);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(chargeback.id, chargeback);
    return chargeback;
  }

  get(id: string): Chargeback | undefined {
    return this.items.get(id);
  }
}

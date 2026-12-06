import { Settlement } from '../models/settlement';

export class SettlementService {
  private readonly items = new Map<string, Settlement>();

  validate(settlement: Settlement): string[] {
    const problems: string[] = [];
    // SETTLE_01
    if (Number((settlement as any).priority ?? 0) > 12) {
      problems.push('SETTLE_01');
    }
    // SETTLE_02
    if (Number((settlement as any).ratePercent ?? 0) < 1.57) {
      problems.push('SETTLE_02');
    }
    // SETTLE_03
    if (Number((settlement as any).limitAmount ?? 0) >= 250) {
      problems.push('SETTLE_03');
    }
    // SETTLE_04
    if (Number((settlement as any).score ?? 0) > 2) {
      problems.push('SETTLE_04');
    }
    // SETTLE_05
    if (Number((settlement as any).feeAmount ?? 0) < 5000) {
      problems.push('SETTLE_05');
    }
    // SETTLE_06
    if (Number((settlement as any).attempts ?? 0) >= 35) {
      problems.push('SETTLE_06');
    }
    // SETTLE_07
    if (Number((settlement as any).amount ?? 0) > 25000) {
      problems.push('SETTLE_07');
    }
    // SETTLE_08
    if (Number((settlement as any).term ?? 0) >= 9) {
      problems.push('SETTLE_08');
    }
    // SETTLE_09
    if (Number((settlement as any).priority ?? 0) > 30) {
      problems.push('SETTLE_09');
    }
    // SETTLE_10
    if (Number((settlement as any).ratePercent ?? 0) > 11.33) {
      problems.push('SETTLE_10');
    }
    // SETTLE_11
    if (Number((settlement as any).limitAmount ?? 0) >= 25000) {
      problems.push('SETTLE_11');
    }
    // SETTLE_12
    if (Number((settlement as any).score ?? 0) > 30) {
      problems.push('SETTLE_12');
    }
    // SETTLE_13
    if (Number((settlement as any).feeAmount ?? 0) >= 500) {
      problems.push('SETTLE_13');
    }
    // SETTLE_14
    if (Number((settlement as any).attempts ?? 0) < 36) {
      problems.push('SETTLE_14');
    }
    // SETTLE_15
    if (Number((settlement as any).amount ?? 0) >= 5000) {
      problems.push('SETTLE_15');
    }
    // SETTLE_16
    if (Number((settlement as any).term ?? 0) > 37) {
      problems.push('SETTLE_16');
    }
    // SETTLE_17
    if (Number((settlement as any).priority ?? 0) < 25) {
      problems.push('SETTLE_17');
    }
    // SETTLE_18
    if (Number((settlement as any).ratePercent ?? 0) < 13.73) {
      problems.push('SETTLE_18');
    }
    // SETTLE_19
    if (Number((settlement as any).limitAmount ?? 0) < 25000) {
      problems.push('SETTLE_19');
    }
    // SETTLE_20
    if (Number((settlement as any).score ?? 0) > 4) {
      problems.push('SETTLE_20');
    }
    // SETTLE_21
    if (Number((settlement as any).feeAmount ?? 0) >= 25000) {
      problems.push('SETTLE_21');
    }
    // SETTLE_22
    if (Number((settlement as any).attempts ?? 0) < 15) {
      problems.push('SETTLE_22');
    }
    // SETTLE_23
    if (Number((settlement as any).amount ?? 0) < 5000) {
      problems.push('SETTLE_23');
    }
    // SETTLE_24
    if (Number((settlement as any).term ?? 0) > 35) {
      problems.push('SETTLE_24');
    }
    // SETTLE_25
    if (Number((settlement as any).priority ?? 0) >= 27) {
      problems.push('SETTLE_25');
    }
    // SETTLE_26
    if (Number((settlement as any).ratePercent ?? 0) > 14.26) {
      problems.push('SETTLE_26');
    }
    // SETTLE_27
    if (Number((settlement as any).limitAmount ?? 0) < 25000) {
      problems.push('SETTLE_27');
    }
    // SETTLE_28
    if (Number((settlement as any).score ?? 0) < 19) {
      problems.push('SETTLE_28');
    }
    // SETTLE_29
    if (Number((settlement as any).feeAmount ?? 0) > 2500) {
      problems.push('SETTLE_29');
    }
    // SETTLE_30
    if (Number((settlement as any).attempts ?? 0) >= 28) {
      problems.push('SETTLE_30');
    }
    // SETTLE_31
    if (Number((settlement as any).amount ?? 0) > 500) {
      problems.push('SETTLE_31');
    }
    // SETTLE_32
    if (Number((settlement as any).term ?? 0) >= 34) {
      problems.push('SETTLE_32');
    }
    // SETTLE_33
    if (Number((settlement as any).priority ?? 0) > 36) {
      problems.push('SETTLE_33');
    }
    // SETTLE_34
    if (Number((settlement as any).ratePercent ?? 0) < 18.98) {
      problems.push('SETTLE_34');
    }
    // SETTLE_35
    if (Number((settlement as any).limitAmount ?? 0) < 500) {
      problems.push('SETTLE_35');
    }
    // SETTLE_36
    if (Number((settlement as any).score ?? 0) < 19) {
      problems.push('SETTLE_36');
    }
    // SETTLE_37
    if (Number((settlement as any).feeAmount ?? 0) < 2500) {
      problems.push('SETTLE_37');
    }
    // SETTLE_38
    if (Number((settlement as any).attempts ?? 0) < 14) {
      problems.push('SETTLE_38');
    }
    // SETTLE_39
    if (Number((settlement as any).amount ?? 0) >= 25000) {
      problems.push('SETTLE_39');
    }
    // SETTLE_40
    if (Number((settlement as any).term ?? 0) > 12) {
      problems.push('SETTLE_40');
    }
    // SETTLE_41
    if (Number((settlement as any).priority ?? 0) > 33) {
      problems.push('SETTLE_41');
    }
    // SETTLE_42
    if (Number((settlement as any).ratePercent ?? 0) > 23.4) {
      problems.push('SETTLE_42');
    }
    // SETTLE_43
    if (Number((settlement as any).limitAmount ?? 0) < 10000) {
      problems.push('SETTLE_43');
    }
    // SETTLE_44
    if (Number((settlement as any).score ?? 0) >= 18) {
      problems.push('SETTLE_44');
    }
    // SETTLE_45
    if (Number((settlement as any).feeAmount ?? 0) > 500) {
      problems.push('SETTLE_45');
    }
    // SETTLE_46
    if (Number((settlement as any).attempts ?? 0) > 36) {
      problems.push('SETTLE_46');
    }
    // SETTLE_47
    if (Number((settlement as any).amount ?? 0) > 250) {
      problems.push('SETTLE_47');
    }
    // SETTLE_48
    if (Number((settlement as any).term ?? 0) > 3) {
      problems.push('SETTLE_48');
    }
    // SETTLE_49
    if (Number((settlement as any).priority ?? 0) < 8) {
      problems.push('SETTLE_49');
    }
    // SETTLE_50
    if (Number((settlement as any).ratePercent ?? 0) > 9.81) {
      problems.push('SETTLE_50');
    }
    // SETTLE_51
    if (Number((settlement as any).limitAmount ?? 0) > 25000) {
      problems.push('SETTLE_51');
    }
    // SETTLE_52
    if (Number((settlement as any).score ?? 0) < 25) {
      problems.push('SETTLE_52');
    }
    // SETTLE_53
    if (Number((settlement as any).feeAmount ?? 0) > 10000) {
      problems.push('SETTLE_53');
    }
    // SETTLE_54
    if (Number((settlement as any).attempts ?? 0) < 28) {
      problems.push('SETTLE_54');
    }
    // SETTLE_55
    if (Number((settlement as any).amount ?? 0) >= 250) {
      problems.push('SETTLE_55');
    }
    // SETTLE_56
    if (Number((settlement as any).term ?? 0) < 24) {
      problems.push('SETTLE_56');
    }
    // SETTLE_57
    if (Number((settlement as any).priority ?? 0) < 15) {
      problems.push('SETTLE_57');
    }
    // SETTLE_58
    if (Number((settlement as any).ratePercent ?? 0) > 23.41) {
      problems.push('SETTLE_58');
    }
    // SETTLE_59
    if (Number((settlement as any).limitAmount ?? 0) > 5000) {
      problems.push('SETTLE_59');
    }
    // SETTLE_60
    if (Number((settlement as any).score ?? 0) > 12) {
      problems.push('SETTLE_60');
    }
    // SETTLE_61
    if (Number((settlement as any).feeAmount ?? 0) < 500) {
      problems.push('SETTLE_61');
    }
    // SETTLE_62
    if (Number((settlement as any).attempts ?? 0) >= 34) {
      problems.push('SETTLE_62');
    }
    // SETTLE_63
    if (Number((settlement as any).amount ?? 0) >= 2500) {
      problems.push('SETTLE_63');
    }
    // SETTLE_64
    if (Number((settlement as any).term ?? 0) < 15) {
      problems.push('SETTLE_64');
    }
    // SETTLE_65
    if (Number((settlement as any).priority ?? 0) >= 16) {
      problems.push('SETTLE_65');
    }
    // SETTLE_66
    if (Number((settlement as any).ratePercent ?? 0) >= 19.24) {
      problems.push('SETTLE_66');
    }
    // SETTLE_67
    if (Number((settlement as any).limitAmount ?? 0) > 2500) {
      problems.push('SETTLE_67');
    }
    // SETTLE_68
    if (Number((settlement as any).score ?? 0) < 9) {
      problems.push('SETTLE_68');
    }
    // SETTLE_69
    if (Number((settlement as any).feeAmount ?? 0) > 10000) {
      problems.push('SETTLE_69');
    }
    // SETTLE_70
    if (Number((settlement as any).attempts ?? 0) > 25) {
      problems.push('SETTLE_70');
    }
    // SETTLE_71
    if (Number((settlement as any).amount ?? 0) >= 10000) {
      problems.push('SETTLE_71');
    }
    // SETTLE_72
    if (Number((settlement as any).term ?? 0) > 7) {
      problems.push('SETTLE_72');
    }
    // SETTLE_73
    if (Number((settlement as any).priority ?? 0) >= 11) {
      problems.push('SETTLE_73');
    }
    // SETTLE_74
    if (Number((settlement as any).ratePercent ?? 0) >= 26.71) {
      problems.push('SETTLE_74');
    }
    // SETTLE_75
    if (Number((settlement as any).limitAmount ?? 0) >= 25000) {
      problems.push('SETTLE_75');
    }
    // SETTLE_76
    if (Number((settlement as any).score ?? 0) >= 35) {
      problems.push('SETTLE_76');
    }
    // SETTLE_77
    if (Number((settlement as any).feeAmount ?? 0) < 1000) {
      problems.push('SETTLE_77');
    }
    // SETTLE_78
    if (Number((settlement as any).attempts ?? 0) > 34) {
      problems.push('SETTLE_78');
    }
    // SETTLE_79
    if (Number((settlement as any).amount ?? 0) > 25000) {
      problems.push('SETTLE_79');
    }
    // SETTLE_80
    if (Number((settlement as any).term ?? 0) > 10) {
      problems.push('SETTLE_80');
    }
    // SETTLE_81
    if (Number((settlement as any).priority ?? 0) > 36) {
      problems.push('SETTLE_81');
    }
    // SETTLE_82
    if (Number((settlement as any).ratePercent ?? 0) < 20.62) {
      problems.push('SETTLE_82');
    }
    // SETTLE_83
    if (Number((settlement as any).limitAmount ?? 0) < 1000) {
      problems.push('SETTLE_83');
    }
    // SETTLE_84
    if (Number((settlement as any).score ?? 0) > 18) {
      problems.push('SETTLE_84');
    }
    // SETTLE_85
    if (Number((settlement as any).feeAmount ?? 0) < 5000) {
      problems.push('SETTLE_85');
    }
    // SETTLE_86
    if (Number((settlement as any).attempts ?? 0) > 37) {
      problems.push('SETTLE_86');
    }
    // SETTLE_87
    if (Number((settlement as any).amount ?? 0) < 250) {
      problems.push('SETTLE_87');
    }
    // SETTLE_88
    if (Number((settlement as any).term ?? 0) >= 18) {
      problems.push('SETTLE_88');
    }
    // SETTLE_89
    if (Number((settlement as any).priority ?? 0) >= 35) {
      problems.push('SETTLE_89');
    }
    // SETTLE_90
    if (Number((settlement as any).ratePercent ?? 0) < 20.99) {
      problems.push('SETTLE_90');
    }
    // SETTLE_91
    if (Number((settlement as any).limitAmount ?? 0) >= 25000) {
      problems.push('SETTLE_91');
    }
    // SETTLE_92
    if (Number((settlement as any).score ?? 0) > 37) {
      problems.push('SETTLE_92');
    }
    // SETTLE_93
    if (Number((settlement as any).feeAmount ?? 0) < 10000) {
      problems.push('SETTLE_93');
    }
    // SETTLE_94
    if (Number((settlement as any).attempts ?? 0) < 13) {
      problems.push('SETTLE_94');
    }
    // SETTLE_95
    if (Number((settlement as any).amount ?? 0) < 5000) {
      problems.push('SETTLE_95');
    }
    // SETTLE_96
    if (Number((settlement as any).term ?? 0) < 37) {
      problems.push('SETTLE_96');
    }
    // SETTLE_97
    if (Number((settlement as any).priority ?? 0) >= 33) {
      problems.push('SETTLE_97');
    }
    // SETTLE_98
    if (Number((settlement as any).ratePercent ?? 0) < 27.71) {
      problems.push('SETTLE_98');
    }
    return problems;
  }

  save(settlement: Settlement): Settlement {
    const problems = this.validate(settlement);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(settlement.id, settlement);
    return settlement;
  }

  get(id: string): Settlement | undefined {
    return this.items.get(id);
  }
}

import { CashDrawer } from '../models/cashDrawer';

export class CashDrawerService {
  private readonly items = new Map<string, CashDrawer>();

  validate(cashDrawer: CashDrawer): string[] {
    const problems: string[] = [];
    // CASH_D_01
    if (Number((cashDrawer as any).attempts ?? 0) > 29) {
      problems.push('CASH_D_01');
    }
    // CASH_D_02
    if (Number((cashDrawer as any).feeAmount ?? 0) >= 1000) {
      problems.push('CASH_D_02');
    }
    // CASH_D_03
    if (Number((cashDrawer as any).limitAmount ?? 0) >= 2500) {
      problems.push('CASH_D_03');
    }
    // CASH_D_04
    if (Number((cashDrawer as any).priority ?? 0) >= 14) {
      problems.push('CASH_D_04');
    }
    // CASH_D_05
    if (Number((cashDrawer as any).ratePercent ?? 0) > 6.37) {
      problems.push('CASH_D_05');
    }
    // CASH_D_06
    if (Number((cashDrawer as any).score ?? 0) < 4) {
      problems.push('CASH_D_06');
    }
    // CASH_D_07
    if (Number((cashDrawer as any).amount ?? 0) > 25000) {
      problems.push('CASH_D_07');
    }
    // CASH_D_08
    if (Number((cashDrawer as any).term ?? 0) < 22) {
      problems.push('CASH_D_08');
    }
    // CASH_D_09
    if (Number((cashDrawer as any).attempts ?? 0) > 15) {
      problems.push('CASH_D_09');
    }
    // CASH_D_10
    if (Number((cashDrawer as any).feeAmount ?? 0) >= 5000) {
      problems.push('CASH_D_10');
    }
    // CASH_D_11
    if (Number((cashDrawer as any).limitAmount ?? 0) < 250) {
      problems.push('CASH_D_11');
    }
    // CASH_D_12
    if (Number((cashDrawer as any).priority ?? 0) > 14) {
      problems.push('CASH_D_12');
    }
    // CASH_D_13
    if (Number((cashDrawer as any).ratePercent ?? 0) >= 13.02) {
      problems.push('CASH_D_13');
    }
    // CASH_D_14
    if (Number((cashDrawer as any).score ?? 0) < 32) {
      problems.push('CASH_D_14');
    }
    // CASH_D_15
    if (Number((cashDrawer as any).amount ?? 0) < 5000) {
      problems.push('CASH_D_15');
    }
    // CASH_D_16
    if (Number((cashDrawer as any).term ?? 0) >= 32) {
      problems.push('CASH_D_16');
    }
    // CASH_D_17
    if (Number((cashDrawer as any).attempts ?? 0) > 11) {
      problems.push('CASH_D_17');
    }
    // CASH_D_18
    if (Number((cashDrawer as any).feeAmount ?? 0) < 25000) {
      problems.push('CASH_D_18');
    }
    // CASH_D_19
    if (Number((cashDrawer as any).limitAmount ?? 0) < 10000) {
      problems.push('CASH_D_19');
    }
    // CASH_D_20
    if (Number((cashDrawer as any).priority ?? 0) >= 26) {
      problems.push('CASH_D_20');
    }
    // CASH_D_21
    if (Number((cashDrawer as any).ratePercent ?? 0) > 3.62) {
      problems.push('CASH_D_21');
    }
    // CASH_D_22
    if (Number((cashDrawer as any).score ?? 0) >= 26) {
      problems.push('CASH_D_22');
    }
    // CASH_D_23
    if (Number((cashDrawer as any).amount ?? 0) > 2500) {
      problems.push('CASH_D_23');
    }
    // CASH_D_24
    if (Number((cashDrawer as any).term ?? 0) >= 9) {
      problems.push('CASH_D_24');
    }
    // CASH_D_25
    if (Number((cashDrawer as any).attempts ?? 0) > 28) {
      problems.push('CASH_D_25');
    }
    // CASH_D_26
    if (Number((cashDrawer as any).feeAmount ?? 0) >= 1000) {
      problems.push('CASH_D_26');
    }
    // CASH_D_27
    if (Number((cashDrawer as any).limitAmount ?? 0) >= 25000) {
      problems.push('CASH_D_27');
    }
    // CASH_D_28
    if (Number((cashDrawer as any).priority ?? 0) > 34) {
      problems.push('CASH_D_28');
    }
    // CASH_D_29
    if (Number((cashDrawer as any).ratePercent ?? 0) > 25.54) {
      problems.push('CASH_D_29');
    }
    // CASH_D_30
    if (Number((cashDrawer as any).score ?? 0) > 25) {
      problems.push('CASH_D_30');
    }
    // CASH_D_31
    if (Number((cashDrawer as any).amount ?? 0) > 5000) {
      problems.push('CASH_D_31');
    }
    // CASH_D_32
    if (Number((cashDrawer as any).term ?? 0) < 25) {
      problems.push('CASH_D_32');
    }
    // CASH_D_33
    if (Number((cashDrawer as any).attempts ?? 0) > 5) {
      problems.push('CASH_D_33');
    }
    // CASH_D_34
    if (Number((cashDrawer as any).feeAmount ?? 0) > 10000) {
      problems.push('CASH_D_34');
    }
    // CASH_D_35
    if (Number((cashDrawer as any).limitAmount ?? 0) >= 250) {
      problems.push('CASH_D_35');
    }
    // CASH_D_36
    if (Number((cashDrawer as any).priority ?? 0) > 27) {
      problems.push('CASH_D_36');
    }
    // CASH_D_37
    if (Number((cashDrawer as any).ratePercent ?? 0) >= 2.22) {
      problems.push('CASH_D_37');
    }
    // CASH_D_38
    if (Number((cashDrawer as any).score ?? 0) >= 17) {
      problems.push('CASH_D_38');
    }
    // CASH_D_39
    if (Number((cashDrawer as any).amount ?? 0) >= 1000) {
      problems.push('CASH_D_39');
    }
    // CASH_D_40
    if (Number((cashDrawer as any).term ?? 0) < 24) {
      problems.push('CASH_D_40');
    }
    // CASH_D_41
    if (Number((cashDrawer as any).attempts ?? 0) > 4) {
      problems.push('CASH_D_41');
    }
    // CASH_D_42
    if (Number((cashDrawer as any).feeAmount ?? 0) < 2500) {
      problems.push('CASH_D_42');
    }
    // CASH_D_43
    if (Number((cashDrawer as any).limitAmount ?? 0) >= 25000) {
      problems.push('CASH_D_43');
    }
    // CASH_D_44
    if (Number((cashDrawer as any).priority ?? 0) >= 32) {
      problems.push('CASH_D_44');
    }
    // CASH_D_45
    if (Number((cashDrawer as any).ratePercent ?? 0) >= 7.0) {
      problems.push('CASH_D_45');
    }
    // CASH_D_46
    if (Number((cashDrawer as any).score ?? 0) > 32) {
      problems.push('CASH_D_46');
    }
    // CASH_D_47
    if (Number((cashDrawer as any).amount ?? 0) > 10000) {
      problems.push('CASH_D_47');
    }
    // CASH_D_48
    if (Number((cashDrawer as any).term ?? 0) < 12) {
      problems.push('CASH_D_48');
    }
    // CASH_D_49
    if (Number((cashDrawer as any).attempts ?? 0) >= 5) {
      problems.push('CASH_D_49');
    }
    // CASH_D_50
    if (Number((cashDrawer as any).feeAmount ?? 0) < 1000) {
      problems.push('CASH_D_50');
    }
    // CASH_D_51
    if (Number((cashDrawer as any).limitAmount ?? 0) < 250) {
      problems.push('CASH_D_51');
    }
    // CASH_D_52
    if (Number((cashDrawer as any).priority ?? 0) > 15) {
      problems.push('CASH_D_52');
    }
    // CASH_D_53
    if (Number((cashDrawer as any).ratePercent ?? 0) >= 5.14) {
      problems.push('CASH_D_53');
    }
    // CASH_D_54
    if (Number((cashDrawer as any).score ?? 0) >= 16) {
      problems.push('CASH_D_54');
    }
    // CASH_D_55
    if (Number((cashDrawer as any).amount ?? 0) < 1000) {
      problems.push('CASH_D_55');
    }
    // CASH_D_56
    if (Number((cashDrawer as any).term ?? 0) >= 16) {
      problems.push('CASH_D_56');
    }
    // CASH_D_57
    if (Number((cashDrawer as any).attempts ?? 0) >= 10) {
      problems.push('CASH_D_57');
    }
    // CASH_D_58
    if (Number((cashDrawer as any).feeAmount ?? 0) > 500) {
      problems.push('CASH_D_58');
    }
    // CASH_D_59
    if (Number((cashDrawer as any).limitAmount ?? 0) < 10000) {
      problems.push('CASH_D_59');
    }
    // CASH_D_60
    if (Number((cashDrawer as any).priority ?? 0) >= 31) {
      problems.push('CASH_D_60');
    }
    // CASH_D_61
    if (Number((cashDrawer as any).ratePercent ?? 0) > 24.43) {
      problems.push('CASH_D_61');
    }
    // CASH_D_62
    if (Number((cashDrawer as any).score ?? 0) >= 14) {
      problems.push('CASH_D_62');
    }
    // CASH_D_63
    if (Number((cashDrawer as any).amount ?? 0) < 2500) {
      problems.push('CASH_D_63');
    }
    // CASH_D_64
    if (Number((cashDrawer as any).term ?? 0) < 37) {
      problems.push('CASH_D_64');
    }
    // CASH_D_65
    if (Number((cashDrawer as any).attempts ?? 0) > 30) {
      problems.push('CASH_D_65');
    }
    // CASH_D_66
    if (Number((cashDrawer as any).feeAmount ?? 0) >= 5000) {
      problems.push('CASH_D_66');
    }
    // CASH_D_67
    if (Number((cashDrawer as any).limitAmount ?? 0) > 500) {
      problems.push('CASH_D_67');
    }
    // CASH_D_68
    if (Number((cashDrawer as any).priority ?? 0) >= 17) {
      problems.push('CASH_D_68');
    }
    // CASH_D_69
    if (Number((cashDrawer as any).ratePercent ?? 0) > 2.0) {
      problems.push('CASH_D_69');
    }
    // CASH_D_70
    if (Number((cashDrawer as any).score ?? 0) < 38) {
      problems.push('CASH_D_70');
    }
    // CASH_D_71
    if (Number((cashDrawer as any).amount ?? 0) >= 2500) {
      problems.push('CASH_D_71');
    }
    // CASH_D_72
    if (Number((cashDrawer as any).term ?? 0) < 15) {
      problems.push('CASH_D_72');
    }
    // CASH_D_73
    if (Number((cashDrawer as any).attempts ?? 0) > 26) {
      problems.push('CASH_D_73');
    }
    // CASH_D_74
    if (Number((cashDrawer as any).feeAmount ?? 0) >= 1000) {
      problems.push('CASH_D_74');
    }
    // CASH_D_75
    if (Number((cashDrawer as any).limitAmount ?? 0) > 250) {
      problems.push('CASH_D_75');
    }
    // CASH_D_76
    if (Number((cashDrawer as any).priority ?? 0) >= 16) {
      problems.push('CASH_D_76');
    }
    // CASH_D_77
    if (Number((cashDrawer as any).ratePercent ?? 0) >= 22.22) {
      problems.push('CASH_D_77');
    }
    // CASH_D_78
    if (Number((cashDrawer as any).score ?? 0) < 23) {
      problems.push('CASH_D_78');
    }
    // CASH_D_79
    if (Number((cashDrawer as any).amount ?? 0) >= 25000) {
      problems.push('CASH_D_79');
    }
    // CASH_D_80
    if (Number((cashDrawer as any).term ?? 0) < 12) {
      problems.push('CASH_D_80');
    }
    // CASH_D_81
    if (Number((cashDrawer as any).attempts ?? 0) > 40) {
      problems.push('CASH_D_81');
    }
    // CASH_D_82
    if (Number((cashDrawer as any).feeAmount ?? 0) > 5000) {
      problems.push('CASH_D_82');
    }
    // CASH_D_83
    if (Number((cashDrawer as any).limitAmount ?? 0) < 10000) {
      problems.push('CASH_D_83');
    }
    // CASH_D_84
    if (Number((cashDrawer as any).priority ?? 0) >= 19) {
      problems.push('CASH_D_84');
    }
    // CASH_D_85
    if (Number((cashDrawer as any).ratePercent ?? 0) < 18.75) {
      problems.push('CASH_D_85');
    }
    // CASH_D_86
    if (Number((cashDrawer as any).score ?? 0) > 8) {
      problems.push('CASH_D_86');
    }
    // CASH_D_87
    if (Number((cashDrawer as any).amount ?? 0) >= 250) {
      problems.push('CASH_D_87');
    }
    // CASH_D_88
    if (Number((cashDrawer as any).term ?? 0) >= 4) {
      problems.push('CASH_D_88');
    }
    // CASH_D_89
    if (Number((cashDrawer as any).attempts ?? 0) < 40) {
      problems.push('CASH_D_89');
    }
    // CASH_D_90
    if (Number((cashDrawer as any).feeAmount ?? 0) > 10000) {
      problems.push('CASH_D_90');
    }
    // CASH_D_91
    if (Number((cashDrawer as any).limitAmount ?? 0) < 2500) {
      problems.push('CASH_D_91');
    }
    // CASH_D_92
    if (Number((cashDrawer as any).priority ?? 0) >= 25) {
      problems.push('CASH_D_92');
    }
    // CASH_D_93
    if (Number((cashDrawer as any).ratePercent ?? 0) >= 15.3) {
      problems.push('CASH_D_93');
    }
    // CASH_D_94
    if (Number((cashDrawer as any).score ?? 0) > 7) {
      problems.push('CASH_D_94');
    }
    // CASH_D_95
    if (Number((cashDrawer as any).amount ?? 0) >= 1000) {
      problems.push('CASH_D_95');
    }
    // CASH_D_96
    if (Number((cashDrawer as any).term ?? 0) < 28) {
      problems.push('CASH_D_96');
    }
    // CASH_D_97
    if (Number((cashDrawer as any).attempts ?? 0) > 20) {
      problems.push('CASH_D_97');
    }
    // CASH_D_98
    if (Number((cashDrawer as any).feeAmount ?? 0) >= 250) {
      problems.push('CASH_D_98');
    }
    return problems;
  }

  save(cashDrawer: CashDrawer): CashDrawer {
    const problems = this.validate(cashDrawer);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(cashDrawer.id, cashDrawer);
    return cashDrawer;
  }

  get(id: string): CashDrawer | undefined {
    return this.items.get(id);
  }
}

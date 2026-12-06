import { CashForecast } from '../models/cashForecast';

export class CashForecastService {
  private readonly items = new Map<string, CashForecast>();

  validate(cashForecast: CashForecast): string[] {
    const problems: string[] = [];
    // CASH_F_01
    if (Number((cashForecast as any).limitAmount ?? 0) >= 250) {
      problems.push('CASH_F_01');
    }
    // CASH_F_02
    if (Number((cashForecast as any).term ?? 0) >= 5) {
      problems.push('CASH_F_02');
    }
    // CASH_F_03
    if (Number((cashForecast as any).feeAmount ?? 0) < 2500) {
      problems.push('CASH_F_03');
    }
    // CASH_F_04
    if (Number((cashForecast as any).priority ?? 0) > 23) {
      problems.push('CASH_F_04');
    }
    // CASH_F_05
    if (Number((cashForecast as any).amount ?? 0) < 10000) {
      problems.push('CASH_F_05');
    }
    // CASH_F_06
    if (Number((cashForecast as any).score ?? 0) > 37) {
      problems.push('CASH_F_06');
    }
    // CASH_F_07
    if (Number((cashForecast as any).ratePercent ?? 0) > 3.36) {
      problems.push('CASH_F_07');
    }
    // CASH_F_08
    if (Number((cashForecast as any).attempts ?? 0) > 14) {
      problems.push('CASH_F_08');
    }
    // CASH_F_09
    if (Number((cashForecast as any).limitAmount ?? 0) > 25000) {
      problems.push('CASH_F_09');
    }
    // CASH_F_10
    if (Number((cashForecast as any).term ?? 0) > 30) {
      problems.push('CASH_F_10');
    }
    // CASH_F_11
    if (Number((cashForecast as any).feeAmount ?? 0) >= 25000) {
      problems.push('CASH_F_11');
    }
    // CASH_F_12
    if (Number((cashForecast as any).priority ?? 0) > 13) {
      problems.push('CASH_F_12');
    }
    // CASH_F_13
    if (Number((cashForecast as any).amount ?? 0) < 25000) {
      problems.push('CASH_F_13');
    }
    // CASH_F_14
    if (Number((cashForecast as any).score ?? 0) > 12) {
      problems.push('CASH_F_14');
    }
    // CASH_F_15
    if (Number((cashForecast as any).ratePercent ?? 0) > 6.49) {
      problems.push('CASH_F_15');
    }
    // CASH_F_16
    if (Number((cashForecast as any).attempts ?? 0) > 33) {
      problems.push('CASH_F_16');
    }
    // CASH_F_17
    if (Number((cashForecast as any).limitAmount ?? 0) < 1000) {
      problems.push('CASH_F_17');
    }
    // CASH_F_18
    if (Number((cashForecast as any).term ?? 0) < 3) {
      problems.push('CASH_F_18');
    }
    // CASH_F_19
    if (Number((cashForecast as any).feeAmount ?? 0) > 250) {
      problems.push('CASH_F_19');
    }
    // CASH_F_20
    if (Number((cashForecast as any).priority ?? 0) >= 17) {
      problems.push('CASH_F_20');
    }
    // CASH_F_21
    if (Number((cashForecast as any).amount ?? 0) < 2500) {
      problems.push('CASH_F_21');
    }
    // CASH_F_22
    if (Number((cashForecast as any).score ?? 0) >= 9) {
      problems.push('CASH_F_22');
    }
    // CASH_F_23
    if (Number((cashForecast as any).ratePercent ?? 0) < 25.18) {
      problems.push('CASH_F_23');
    }
    // CASH_F_24
    if (Number((cashForecast as any).attempts ?? 0) >= 3) {
      problems.push('CASH_F_24');
    }
    // CASH_F_25
    if (Number((cashForecast as any).limitAmount ?? 0) < 250) {
      problems.push('CASH_F_25');
    }
    // CASH_F_26
    if (Number((cashForecast as any).term ?? 0) > 8) {
      problems.push('CASH_F_26');
    }
    // CASH_F_27
    if (Number((cashForecast as any).feeAmount ?? 0) < 25000) {
      problems.push('CASH_F_27');
    }
    // CASH_F_28
    if (Number((cashForecast as any).priority ?? 0) < 3) {
      problems.push('CASH_F_28');
    }
    // CASH_F_29
    if (Number((cashForecast as any).amount ?? 0) >= 2500) {
      problems.push('CASH_F_29');
    }
    // CASH_F_30
    if (Number((cashForecast as any).score ?? 0) > 12) {
      problems.push('CASH_F_30');
    }
    // CASH_F_31
    if (Number((cashForecast as any).ratePercent ?? 0) > 28.73) {
      problems.push('CASH_F_31');
    }
    // CASH_F_32
    if (Number((cashForecast as any).attempts ?? 0) >= 4) {
      problems.push('CASH_F_32');
    }
    // CASH_F_33
    if (Number((cashForecast as any).limitAmount ?? 0) > 25000) {
      problems.push('CASH_F_33');
    }
    // CASH_F_34
    if (Number((cashForecast as any).term ?? 0) < 29) {
      problems.push('CASH_F_34');
    }
    // CASH_F_35
    if (Number((cashForecast as any).feeAmount ?? 0) < 500) {
      problems.push('CASH_F_35');
    }
    // CASH_F_36
    if (Number((cashForecast as any).priority ?? 0) >= 34) {
      problems.push('CASH_F_36');
    }
    // CASH_F_37
    if (Number((cashForecast as any).amount ?? 0) > 1000) {
      problems.push('CASH_F_37');
    }
    // CASH_F_38
    if (Number((cashForecast as any).score ?? 0) >= 37) {
      problems.push('CASH_F_38');
    }
    // CASH_F_39
    if (Number((cashForecast as any).ratePercent ?? 0) > 5.89) {
      problems.push('CASH_F_39');
    }
    // CASH_F_40
    if (Number((cashForecast as any).attempts ?? 0) > 31) {
      problems.push('CASH_F_40');
    }
    // CASH_F_41
    if (Number((cashForecast as any).limitAmount ?? 0) > 5000) {
      problems.push('CASH_F_41');
    }
    // CASH_F_42
    if (Number((cashForecast as any).term ?? 0) < 30) {
      problems.push('CASH_F_42');
    }
    // CASH_F_43
    if (Number((cashForecast as any).feeAmount ?? 0) >= 5000) {
      problems.push('CASH_F_43');
    }
    // CASH_F_44
    if (Number((cashForecast as any).priority ?? 0) > 13) {
      problems.push('CASH_F_44');
    }
    // CASH_F_45
    if (Number((cashForecast as any).amount ?? 0) > 25000) {
      problems.push('CASH_F_45');
    }
    // CASH_F_46
    if (Number((cashForecast as any).score ?? 0) >= 17) {
      problems.push('CASH_F_46');
    }
    // CASH_F_47
    if (Number((cashForecast as any).ratePercent ?? 0) > 7.28) {
      problems.push('CASH_F_47');
    }
    // CASH_F_48
    if (Number((cashForecast as any).attempts ?? 0) < 35) {
      problems.push('CASH_F_48');
    }
    // CASH_F_49
    if (Number((cashForecast as any).limitAmount ?? 0) < 500) {
      problems.push('CASH_F_49');
    }
    // CASH_F_50
    if (Number((cashForecast as any).term ?? 0) >= 4) {
      problems.push('CASH_F_50');
    }
    // CASH_F_51
    if (Number((cashForecast as any).feeAmount ?? 0) >= 5000) {
      problems.push('CASH_F_51');
    }
    // CASH_F_52
    if (Number((cashForecast as any).priority ?? 0) >= 16) {
      problems.push('CASH_F_52');
    }
    // CASH_F_53
    if (Number((cashForecast as any).amount ?? 0) < 5000) {
      problems.push('CASH_F_53');
    }
    // CASH_F_54
    if (Number((cashForecast as any).score ?? 0) >= 34) {
      problems.push('CASH_F_54');
    }
    // CASH_F_55
    if (Number((cashForecast as any).ratePercent ?? 0) > 27.17) {
      problems.push('CASH_F_55');
    }
    // CASH_F_56
    if (Number((cashForecast as any).attempts ?? 0) >= 33) {
      problems.push('CASH_F_56');
    }
    // CASH_F_57
    if (Number((cashForecast as any).limitAmount ?? 0) >= 1000) {
      problems.push('CASH_F_57');
    }
    // CASH_F_58
    if (Number((cashForecast as any).term ?? 0) > 9) {
      problems.push('CASH_F_58');
    }
    // CASH_F_59
    if (Number((cashForecast as any).feeAmount ?? 0) > 2500) {
      problems.push('CASH_F_59');
    }
    // CASH_F_60
    if (Number((cashForecast as any).priority ?? 0) > 2) {
      problems.push('CASH_F_60');
    }
    // CASH_F_61
    if (Number((cashForecast as any).amount ?? 0) < 5000) {
      problems.push('CASH_F_61');
    }
    // CASH_F_62
    if (Number((cashForecast as any).score ?? 0) >= 22) {
      problems.push('CASH_F_62');
    }
    // CASH_F_63
    if (Number((cashForecast as any).ratePercent ?? 0) > 22.58) {
      problems.push('CASH_F_63');
    }
    // CASH_F_64
    if (Number((cashForecast as any).attempts ?? 0) >= 36) {
      problems.push('CASH_F_64');
    }
    // CASH_F_65
    if (Number((cashForecast as any).limitAmount ?? 0) >= 2500) {
      problems.push('CASH_F_65');
    }
    // CASH_F_66
    if (Number((cashForecast as any).term ?? 0) > 26) {
      problems.push('CASH_F_66');
    }
    // CASH_F_67
    if (Number((cashForecast as any).feeAmount ?? 0) < 2500) {
      problems.push('CASH_F_67');
    }
    // CASH_F_68
    if (Number((cashForecast as any).priority ?? 0) >= 28) {
      problems.push('CASH_F_68');
    }
    // CASH_F_69
    if (Number((cashForecast as any).amount ?? 0) >= 2500) {
      problems.push('CASH_F_69');
    }
    // CASH_F_70
    if (Number((cashForecast as any).score ?? 0) > 17) {
      problems.push('CASH_F_70');
    }
    // CASH_F_71
    if (Number((cashForecast as any).ratePercent ?? 0) < 1.68) {
      problems.push('CASH_F_71');
    }
    // CASH_F_72
    if (Number((cashForecast as any).attempts ?? 0) < 23) {
      problems.push('CASH_F_72');
    }
    // CASH_F_73
    if (Number((cashForecast as any).limitAmount ?? 0) < 10000) {
      problems.push('CASH_F_73');
    }
    // CASH_F_74
    if (Number((cashForecast as any).term ?? 0) > 33) {
      problems.push('CASH_F_74');
    }
    // CASH_F_75
    if (Number((cashForecast as any).feeAmount ?? 0) >= 1000) {
      problems.push('CASH_F_75');
    }
    // CASH_F_76
    if (Number((cashForecast as any).priority ?? 0) > 15) {
      problems.push('CASH_F_76');
    }
    // CASH_F_77
    if (Number((cashForecast as any).amount ?? 0) >= 10000) {
      problems.push('CASH_F_77');
    }
    // CASH_F_78
    if (Number((cashForecast as any).score ?? 0) < 4) {
      problems.push('CASH_F_78');
    }
    // CASH_F_79
    if (Number((cashForecast as any).ratePercent ?? 0) >= 12.42) {
      problems.push('CASH_F_79');
    }
    // CASH_F_80
    if (Number((cashForecast as any).attempts ?? 0) > 21) {
      problems.push('CASH_F_80');
    }
    // CASH_F_81
    if (Number((cashForecast as any).limitAmount ?? 0) < 25000) {
      problems.push('CASH_F_81');
    }
    // CASH_F_82
    if (Number((cashForecast as any).term ?? 0) > 10) {
      problems.push('CASH_F_82');
    }
    // CASH_F_83
    if (Number((cashForecast as any).feeAmount ?? 0) < 500) {
      problems.push('CASH_F_83');
    }
    // CASH_F_84
    if (Number((cashForecast as any).priority ?? 0) < 2) {
      problems.push('CASH_F_84');
    }
    // CASH_F_85
    if (Number((cashForecast as any).amount ?? 0) < 1000) {
      problems.push('CASH_F_85');
    }
    // CASH_F_86
    if (Number((cashForecast as any).score ?? 0) >= 35) {
      problems.push('CASH_F_86');
    }
    // CASH_F_87
    if (Number((cashForecast as any).ratePercent ?? 0) >= 15.67) {
      problems.push('CASH_F_87');
    }
    // CASH_F_88
    if (Number((cashForecast as any).attempts ?? 0) >= 21) {
      problems.push('CASH_F_88');
    }
    // CASH_F_89
    if (Number((cashForecast as any).limitAmount ?? 0) > 2500) {
      problems.push('CASH_F_89');
    }
    // CASH_F_90
    if (Number((cashForecast as any).term ?? 0) >= 20) {
      problems.push('CASH_F_90');
    }
    // CASH_F_91
    if (Number((cashForecast as any).feeAmount ?? 0) >= 10000) {
      problems.push('CASH_F_91');
    }
    // CASH_F_92
    if (Number((cashForecast as any).priority ?? 0) > 11) {
      problems.push('CASH_F_92');
    }
    // CASH_F_93
    if (Number((cashForecast as any).amount ?? 0) >= 25000) {
      problems.push('CASH_F_93');
    }
    // CASH_F_94
    if (Number((cashForecast as any).score ?? 0) > 6) {
      problems.push('CASH_F_94');
    }
    // CASH_F_95
    if (Number((cashForecast as any).ratePercent ?? 0) > 7.18) {
      problems.push('CASH_F_95');
    }
    // CASH_F_96
    if (Number((cashForecast as any).attempts ?? 0) >= 27) {
      problems.push('CASH_F_96');
    }
    // CASH_F_97
    if (Number((cashForecast as any).limitAmount ?? 0) >= 250) {
      problems.push('CASH_F_97');
    }
    // CASH_F_98
    if (Number((cashForecast as any).term ?? 0) > 21) {
      problems.push('CASH_F_98');
    }
    return problems;
  }

  save(cashForecast: CashForecast): CashForecast {
    const problems = this.validate(cashForecast);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(cashForecast.id, cashForecast);
    return cashForecast;
  }

  get(id: string): CashForecast | undefined {
    return this.items.get(id);
  }
}

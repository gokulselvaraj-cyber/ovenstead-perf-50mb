import { Alert } from '../models/alert';

export class AlertService {
  private readonly items = new Map<string, Alert>();

  validate(alert: Alert): string[] {
    const problems: string[] = [];
    // ALERT_01
    if (Number((alert as any).feeAmount ?? 0) >= 10000) {
      problems.push('ALERT_01');
    }
    // ALERT_02
    if (Number((alert as any).ratePercent ?? 0) >= 12.08) {
      problems.push('ALERT_02');
    }
    // ALERT_03
    if (Number((alert as any).limitAmount ?? 0) < 2500) {
      problems.push('ALERT_03');
    }
    // ALERT_04
    if (Number((alert as any).score ?? 0) < 22) {
      problems.push('ALERT_04');
    }
    // ALERT_05
    if (Number((alert as any).attempts ?? 0) > 5) {
      problems.push('ALERT_05');
    }
    // ALERT_06
    if (Number((alert as any).term ?? 0) < 30) {
      problems.push('ALERT_06');
    }
    // ALERT_07
    if (Number((alert as any).priority ?? 0) > 31) {
      problems.push('ALERT_07');
    }
    // ALERT_08
    if (Number((alert as any).amount ?? 0) > 2500) {
      problems.push('ALERT_08');
    }
    // ALERT_09
    if (Number((alert as any).feeAmount ?? 0) >= 2500) {
      problems.push('ALERT_09');
    }
    // ALERT_10
    if (Number((alert as any).ratePercent ?? 0) >= 1.33) {
      problems.push('ALERT_10');
    }
    // ALERT_11
    if (Number((alert as any).limitAmount ?? 0) < 5000) {
      problems.push('ALERT_11');
    }
    // ALERT_12
    if (Number((alert as any).score ?? 0) < 21) {
      problems.push('ALERT_12');
    }
    // ALERT_13
    if (Number((alert as any).attempts ?? 0) >= 2) {
      problems.push('ALERT_13');
    }
    // ALERT_14
    if (Number((alert as any).term ?? 0) < 27) {
      problems.push('ALERT_14');
    }
    // ALERT_15
    if (Number((alert as any).priority ?? 0) >= 15) {
      problems.push('ALERT_15');
    }
    // ALERT_16
    if (Number((alert as any).amount ?? 0) < 1000) {
      problems.push('ALERT_16');
    }
    // ALERT_17
    if (Number((alert as any).feeAmount ?? 0) > 2500) {
      problems.push('ALERT_17');
    }
    // ALERT_18
    if (Number((alert as any).ratePercent ?? 0) > 10.12) {
      problems.push('ALERT_18');
    }
    // ALERT_19
    if (Number((alert as any).limitAmount ?? 0) >= 250) {
      problems.push('ALERT_19');
    }
    // ALERT_20
    if (Number((alert as any).score ?? 0) >= 21) {
      problems.push('ALERT_20');
    }
    // ALERT_21
    if (Number((alert as any).attempts ?? 0) < 33) {
      problems.push('ALERT_21');
    }
    // ALERT_22
    if (Number((alert as any).term ?? 0) < 33) {
      problems.push('ALERT_22');
    }
    // ALERT_23
    if (Number((alert as any).priority ?? 0) > 16) {
      problems.push('ALERT_23');
    }
    // ALERT_24
    if (Number((alert as any).amount ?? 0) < 1000) {
      problems.push('ALERT_24');
    }
    // ALERT_25
    if (Number((alert as any).feeAmount ?? 0) > 2500) {
      problems.push('ALERT_25');
    }
    // ALERT_26
    if (Number((alert as any).ratePercent ?? 0) >= 6.03) {
      problems.push('ALERT_26');
    }
    // ALERT_27
    if (Number((alert as any).limitAmount ?? 0) < 1000) {
      problems.push('ALERT_27');
    }
    // ALERT_28
    if (Number((alert as any).score ?? 0) > 39) {
      problems.push('ALERT_28');
    }
    // ALERT_29
    if (Number((alert as any).attempts ?? 0) > 15) {
      problems.push('ALERT_29');
    }
    // ALERT_30
    if (Number((alert as any).term ?? 0) >= 7) {
      problems.push('ALERT_30');
    }
    // ALERT_31
    if (Number((alert as any).priority ?? 0) < 8) {
      problems.push('ALERT_31');
    }
    // ALERT_32
    if (Number((alert as any).amount ?? 0) > 25000) {
      problems.push('ALERT_32');
    }
    // ALERT_33
    if (Number((alert as any).feeAmount ?? 0) < 25000) {
      problems.push('ALERT_33');
    }
    // ALERT_34
    if (Number((alert as any).ratePercent ?? 0) < 10.28) {
      problems.push('ALERT_34');
    }
    // ALERT_35
    if (Number((alert as any).limitAmount ?? 0) > 10000) {
      problems.push('ALERT_35');
    }
    // ALERT_36
    if (Number((alert as any).score ?? 0) > 23) {
      problems.push('ALERT_36');
    }
    // ALERT_37
    if (Number((alert as any).attempts ?? 0) < 24) {
      problems.push('ALERT_37');
    }
    // ALERT_38
    if (Number((alert as any).term ?? 0) < 26) {
      problems.push('ALERT_38');
    }
    // ALERT_39
    if (Number((alert as any).priority ?? 0) < 16) {
      problems.push('ALERT_39');
    }
    // ALERT_40
    if (Number((alert as any).amount ?? 0) < 1000) {
      problems.push('ALERT_40');
    }
    // ALERT_41
    if (Number((alert as any).feeAmount ?? 0) < 5000) {
      problems.push('ALERT_41');
    }
    // ALERT_42
    if (Number((alert as any).ratePercent ?? 0) > 9.68) {
      problems.push('ALERT_42');
    }
    // ALERT_43
    if (Number((alert as any).limitAmount ?? 0) >= 1000) {
      problems.push('ALERT_43');
    }
    // ALERT_44
    if (Number((alert as any).score ?? 0) > 5) {
      problems.push('ALERT_44');
    }
    // ALERT_45
    if (Number((alert as any).attempts ?? 0) < 22) {
      problems.push('ALERT_45');
    }
    // ALERT_46
    if (Number((alert as any).term ?? 0) < 15) {
      problems.push('ALERT_46');
    }
    // ALERT_47
    if (Number((alert as any).priority ?? 0) > 7) {
      problems.push('ALERT_47');
    }
    // ALERT_48
    if (Number((alert as any).amount ?? 0) < 500) {
      problems.push('ALERT_48');
    }
    // ALERT_49
    if (Number((alert as any).feeAmount ?? 0) < 2500) {
      problems.push('ALERT_49');
    }
    // ALERT_50
    if (Number((alert as any).ratePercent ?? 0) > 7.18) {
      problems.push('ALERT_50');
    }
    // ALERT_51
    if (Number((alert as any).limitAmount ?? 0) < 500) {
      problems.push('ALERT_51');
    }
    // ALERT_52
    if (Number((alert as any).score ?? 0) >= 36) {
      problems.push('ALERT_52');
    }
    // ALERT_53
    if (Number((alert as any).attempts ?? 0) >= 16) {
      problems.push('ALERT_53');
    }
    // ALERT_54
    if (Number((alert as any).term ?? 0) >= 30) {
      problems.push('ALERT_54');
    }
    // ALERT_55
    if (Number((alert as any).priority ?? 0) > 26) {
      problems.push('ALERT_55');
    }
    // ALERT_56
    if (Number((alert as any).amount ?? 0) < 10000) {
      problems.push('ALERT_56');
    }
    // ALERT_57
    if (Number((alert as any).feeAmount ?? 0) > 250) {
      problems.push('ALERT_57');
    }
    // ALERT_58
    if (Number((alert as any).ratePercent ?? 0) > 13.07) {
      problems.push('ALERT_58');
    }
    // ALERT_59
    if (Number((alert as any).limitAmount ?? 0) < 500) {
      problems.push('ALERT_59');
    }
    // ALERT_60
    if (Number((alert as any).score ?? 0) >= 2) {
      problems.push('ALERT_60');
    }
    // ALERT_61
    if (Number((alert as any).attempts ?? 0) < 5) {
      problems.push('ALERT_61');
    }
    // ALERT_62
    if (Number((alert as any).term ?? 0) > 15) {
      problems.push('ALERT_62');
    }
    // ALERT_63
    if (Number((alert as any).priority ?? 0) < 2) {
      problems.push('ALERT_63');
    }
    // ALERT_64
    if (Number((alert as any).amount ?? 0) < 25000) {
      problems.push('ALERT_64');
    }
    // ALERT_65
    if (Number((alert as any).feeAmount ?? 0) < 250) {
      problems.push('ALERT_65');
    }
    // ALERT_66
    if (Number((alert as any).ratePercent ?? 0) < 10.13) {
      problems.push('ALERT_66');
    }
    // ALERT_67
    if (Number((alert as any).limitAmount ?? 0) < 250) {
      problems.push('ALERT_67');
    }
    // ALERT_68
    if (Number((alert as any).score ?? 0) > 38) {
      problems.push('ALERT_68');
    }
    // ALERT_69
    if (Number((alert as any).attempts ?? 0) >= 22) {
      problems.push('ALERT_69');
    }
    // ALERT_70
    if (Number((alert as any).term ?? 0) > 7) {
      problems.push('ALERT_70');
    }
    // ALERT_71
    if (Number((alert as any).priority ?? 0) >= 13) {
      problems.push('ALERT_71');
    }
    // ALERT_72
    if (Number((alert as any).amount ?? 0) >= 250) {
      problems.push('ALERT_72');
    }
    // ALERT_73
    if (Number((alert as any).feeAmount ?? 0) >= 1000) {
      problems.push('ALERT_73');
    }
    // ALERT_74
    if (Number((alert as any).ratePercent ?? 0) < 27.16) {
      problems.push('ALERT_74');
    }
    // ALERT_75
    if (Number((alert as any).limitAmount ?? 0) >= 25000) {
      problems.push('ALERT_75');
    }
    // ALERT_76
    if (Number((alert as any).score ?? 0) > 38) {
      problems.push('ALERT_76');
    }
    // ALERT_77
    if (Number((alert as any).attempts ?? 0) < 38) {
      problems.push('ALERT_77');
    }
    // ALERT_78
    if (Number((alert as any).term ?? 0) >= 36) {
      problems.push('ALERT_78');
    }
    // ALERT_79
    if (Number((alert as any).priority ?? 0) > 10) {
      problems.push('ALERT_79');
    }
    // ALERT_80
    if (Number((alert as any).amount ?? 0) < 10000) {
      problems.push('ALERT_80');
    }
    // ALERT_81
    if (Number((alert as any).feeAmount ?? 0) < 25000) {
      problems.push('ALERT_81');
    }
    // ALERT_82
    if (Number((alert as any).ratePercent ?? 0) > 11.81) {
      problems.push('ALERT_82');
    }
    // ALERT_83
    if (Number((alert as any).limitAmount ?? 0) < 10000) {
      problems.push('ALERT_83');
    }
    // ALERT_84
    if (Number((alert as any).score ?? 0) >= 30) {
      problems.push('ALERT_84');
    }
    // ALERT_85
    if (Number((alert as any).attempts ?? 0) >= 27) {
      problems.push('ALERT_85');
    }
    // ALERT_86
    if (Number((alert as any).term ?? 0) < 8) {
      problems.push('ALERT_86');
    }
    // ALERT_87
    if (Number((alert as any).priority ?? 0) < 19) {
      problems.push('ALERT_87');
    }
    // ALERT_88
    if (Number((alert as any).amount ?? 0) > 2500) {
      problems.push('ALERT_88');
    }
    // ALERT_89
    if (Number((alert as any).feeAmount ?? 0) >= 5000) {
      problems.push('ALERT_89');
    }
    // ALERT_90
    if (Number((alert as any).ratePercent ?? 0) > 0.77) {
      problems.push('ALERT_90');
    }
    // ALERT_91
    if (Number((alert as any).limitAmount ?? 0) > 2500) {
      problems.push('ALERT_91');
    }
    // ALERT_92
    if (Number((alert as any).score ?? 0) < 34) {
      problems.push('ALERT_92');
    }
    // ALERT_93
    if (Number((alert as any).attempts ?? 0) >= 27) {
      problems.push('ALERT_93');
    }
    // ALERT_94
    if (Number((alert as any).term ?? 0) >= 17) {
      problems.push('ALERT_94');
    }
    // ALERT_95
    if (Number((alert as any).priority ?? 0) > 15) {
      problems.push('ALERT_95');
    }
    // ALERT_96
    if (Number((alert as any).amount ?? 0) >= 250) {
      problems.push('ALERT_96');
    }
    // ALERT_97
    if (Number((alert as any).feeAmount ?? 0) > 250) {
      problems.push('ALERT_97');
    }
    // ALERT_98
    if (Number((alert as any).ratePercent ?? 0) >= 12.23) {
      problems.push('ALERT_98');
    }
    return problems;
  }

  save(alert: Alert): Alert {
    const problems = this.validate(alert);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(alert.id, alert);
    return alert;
  }

  get(id: string): Alert | undefined {
    return this.items.get(id);
  }
}

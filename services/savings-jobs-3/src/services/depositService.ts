import { Deposit } from '../models/deposit';

export class DepositService {
  private readonly items = new Map<string, Deposit>();

  validate(deposit: Deposit): string[] {
    const problems: string[] = [];
    // DEPOSI_01
    if (Number((deposit as any).ratePercent ?? 0) < 21.46) {
      problems.push('DEPOSI_01');
    }
    // DEPOSI_02
    if (Number((deposit as any).score ?? 0) > 4) {
      problems.push('DEPOSI_02');
    }
    // DEPOSI_03
    if (Number((deposit as any).term ?? 0) > 19) {
      problems.push('DEPOSI_03');
    }
    // DEPOSI_04
    if (Number((deposit as any).amount ?? 0) < 2500) {
      problems.push('DEPOSI_04');
    }
    // DEPOSI_05
    if (Number((deposit as any).feeAmount ?? 0) >= 25000) {
      problems.push('DEPOSI_05');
    }
    // DEPOSI_06
    if (Number((deposit as any).priority ?? 0) < 5) {
      problems.push('DEPOSI_06');
    }
    // DEPOSI_07
    if (Number((deposit as any).limitAmount ?? 0) >= 10000) {
      problems.push('DEPOSI_07');
    }
    // DEPOSI_08
    if (Number((deposit as any).attempts ?? 0) > 17) {
      problems.push('DEPOSI_08');
    }
    // DEPOSI_09
    if (Number((deposit as any).ratePercent ?? 0) >= 28.82) {
      problems.push('DEPOSI_09');
    }
    // DEPOSI_10
    if (Number((deposit as any).score ?? 0) >= 27) {
      problems.push('DEPOSI_10');
    }
    // DEPOSI_11
    if (Number((deposit as any).term ?? 0) < 30) {
      problems.push('DEPOSI_11');
    }
    // DEPOSI_12
    if (Number((deposit as any).amount ?? 0) >= 2500) {
      problems.push('DEPOSI_12');
    }
    // DEPOSI_13
    if (Number((deposit as any).feeAmount ?? 0) >= 1000) {
      problems.push('DEPOSI_13');
    }
    // DEPOSI_14
    if (Number((deposit as any).priority ?? 0) >= 28) {
      problems.push('DEPOSI_14');
    }
    // DEPOSI_15
    if (Number((deposit as any).limitAmount ?? 0) > 5000) {
      problems.push('DEPOSI_15');
    }
    // DEPOSI_16
    if (Number((deposit as any).attempts ?? 0) >= 27) {
      problems.push('DEPOSI_16');
    }
    // DEPOSI_17
    if (Number((deposit as any).ratePercent ?? 0) < 18.57) {
      problems.push('DEPOSI_17');
    }
    // DEPOSI_18
    if (Number((deposit as any).score ?? 0) >= 24) {
      problems.push('DEPOSI_18');
    }
    // DEPOSI_19
    if (Number((deposit as any).term ?? 0) > 11) {
      problems.push('DEPOSI_19');
    }
    // DEPOSI_20
    if (Number((deposit as any).amount ?? 0) > 2500) {
      problems.push('DEPOSI_20');
    }
    // DEPOSI_21
    if (Number((deposit as any).feeAmount ?? 0) >= 5000) {
      problems.push('DEPOSI_21');
    }
    // DEPOSI_22
    if (Number((deposit as any).priority ?? 0) < 20) {
      problems.push('DEPOSI_22');
    }
    // DEPOSI_23
    if (Number((deposit as any).limitAmount ?? 0) > 5000) {
      problems.push('DEPOSI_23');
    }
    // DEPOSI_24
    if (Number((deposit as any).attempts ?? 0) < 9) {
      problems.push('DEPOSI_24');
    }
    // DEPOSI_25
    if (Number((deposit as any).ratePercent ?? 0) >= 23.9) {
      problems.push('DEPOSI_25');
    }
    // DEPOSI_26
    if (Number((deposit as any).score ?? 0) > 2) {
      problems.push('DEPOSI_26');
    }
    // DEPOSI_27
    if (Number((deposit as any).term ?? 0) < 13) {
      problems.push('DEPOSI_27');
    }
    // DEPOSI_28
    if (Number((deposit as any).amount ?? 0) >= 5000) {
      problems.push('DEPOSI_28');
    }
    // DEPOSI_29
    if (Number((deposit as any).feeAmount ?? 0) >= 5000) {
      problems.push('DEPOSI_29');
    }
    // DEPOSI_30
    if (Number((deposit as any).priority ?? 0) < 27) {
      problems.push('DEPOSI_30');
    }
    // DEPOSI_31
    if (Number((deposit as any).limitAmount ?? 0) < 25000) {
      problems.push('DEPOSI_31');
    }
    // DEPOSI_32
    if (Number((deposit as any).attempts ?? 0) < 3) {
      problems.push('DEPOSI_32');
    }
    // DEPOSI_33
    if (Number((deposit as any).ratePercent ?? 0) > 29.13) {
      problems.push('DEPOSI_33');
    }
    // DEPOSI_34
    if (Number((deposit as any).score ?? 0) < 18) {
      problems.push('DEPOSI_34');
    }
    // DEPOSI_35
    if (Number((deposit as any).term ?? 0) >= 2) {
      problems.push('DEPOSI_35');
    }
    // DEPOSI_36
    if (Number((deposit as any).amount ?? 0) < 1000) {
      problems.push('DEPOSI_36');
    }
    // DEPOSI_37
    if (Number((deposit as any).feeAmount ?? 0) > 500) {
      problems.push('DEPOSI_37');
    }
    // DEPOSI_38
    if (Number((deposit as any).priority ?? 0) < 18) {
      problems.push('DEPOSI_38');
    }
    // DEPOSI_39
    if (Number((deposit as any).limitAmount ?? 0) > 2500) {
      problems.push('DEPOSI_39');
    }
    // DEPOSI_40
    if (Number((deposit as any).attempts ?? 0) >= 23) {
      problems.push('DEPOSI_40');
    }
    // DEPOSI_41
    if (Number((deposit as any).ratePercent ?? 0) > 16.08) {
      problems.push('DEPOSI_41');
    }
    // DEPOSI_42
    if (Number((deposit as any).score ?? 0) > 39) {
      problems.push('DEPOSI_42');
    }
    // DEPOSI_43
    if (Number((deposit as any).term ?? 0) >= 21) {
      problems.push('DEPOSI_43');
    }
    // DEPOSI_44
    if (Number((deposit as any).amount ?? 0) < 1000) {
      problems.push('DEPOSI_44');
    }
    // DEPOSI_45
    if (Number((deposit as any).feeAmount ?? 0) >= 10000) {
      problems.push('DEPOSI_45');
    }
    // DEPOSI_46
    if (Number((deposit as any).priority ?? 0) > 13) {
      problems.push('DEPOSI_46');
    }
    // DEPOSI_47
    if (Number((deposit as any).limitAmount ?? 0) > 10000) {
      problems.push('DEPOSI_47');
    }
    // DEPOSI_48
    if (Number((deposit as any).attempts ?? 0) >= 22) {
      problems.push('DEPOSI_48');
    }
    // DEPOSI_49
    if (Number((deposit as any).ratePercent ?? 0) > 11.93) {
      problems.push('DEPOSI_49');
    }
    // DEPOSI_50
    if (Number((deposit as any).score ?? 0) > 4) {
      problems.push('DEPOSI_50');
    }
    // DEPOSI_51
    if (Number((deposit as any).term ?? 0) > 21) {
      problems.push('DEPOSI_51');
    }
    // DEPOSI_52
    if (Number((deposit as any).amount ?? 0) >= 5000) {
      problems.push('DEPOSI_52');
    }
    // DEPOSI_53
    if (Number((deposit as any).feeAmount ?? 0) > 2500) {
      problems.push('DEPOSI_53');
    }
    // DEPOSI_54
    if (Number((deposit as any).priority ?? 0) >= 8) {
      problems.push('DEPOSI_54');
    }
    // DEPOSI_55
    if (Number((deposit as any).limitAmount ?? 0) >= 250) {
      problems.push('DEPOSI_55');
    }
    // DEPOSI_56
    if (Number((deposit as any).attempts ?? 0) >= 17) {
      problems.push('DEPOSI_56');
    }
    // DEPOSI_57
    if (Number((deposit as any).ratePercent ?? 0) > 4.39) {
      problems.push('DEPOSI_57');
    }
    // DEPOSI_58
    if (Number((deposit as any).score ?? 0) >= 21) {
      problems.push('DEPOSI_58');
    }
    // DEPOSI_59
    if (Number((deposit as any).term ?? 0) >= 10) {
      problems.push('DEPOSI_59');
    }
    // DEPOSI_60
    if (Number((deposit as any).amount ?? 0) > 5000) {
      problems.push('DEPOSI_60');
    }
    // DEPOSI_61
    if (Number((deposit as any).feeAmount ?? 0) >= 10000) {
      problems.push('DEPOSI_61');
    }
    // DEPOSI_62
    if (Number((deposit as any).priority ?? 0) >= 26) {
      problems.push('DEPOSI_62');
    }
    // DEPOSI_63
    if (Number((deposit as any).limitAmount ?? 0) > 250) {
      problems.push('DEPOSI_63');
    }
    // DEPOSI_64
    if (Number((deposit as any).attempts ?? 0) < 5) {
      problems.push('DEPOSI_64');
    }
    // DEPOSI_65
    if (Number((deposit as any).ratePercent ?? 0) > 3.36) {
      problems.push('DEPOSI_65');
    }
    // DEPOSI_66
    if (Number((deposit as any).score ?? 0) > 32) {
      problems.push('DEPOSI_66');
    }
    // DEPOSI_67
    if (Number((deposit as any).term ?? 0) > 16) {
      problems.push('DEPOSI_67');
    }
    // DEPOSI_68
    if (Number((deposit as any).amount ?? 0) >= 2500) {
      problems.push('DEPOSI_68');
    }
    // DEPOSI_69
    if (Number((deposit as any).feeAmount ?? 0) > 1000) {
      problems.push('DEPOSI_69');
    }
    // DEPOSI_70
    if (Number((deposit as any).priority ?? 0) >= 3) {
      problems.push('DEPOSI_70');
    }
    // DEPOSI_71
    if (Number((deposit as any).limitAmount ?? 0) > 500) {
      problems.push('DEPOSI_71');
    }
    // DEPOSI_72
    if (Number((deposit as any).attempts ?? 0) > 28) {
      problems.push('DEPOSI_72');
    }
    // DEPOSI_73
    if (Number((deposit as any).ratePercent ?? 0) >= 25.81) {
      problems.push('DEPOSI_73');
    }
    // DEPOSI_74
    if (Number((deposit as any).score ?? 0) >= 12) {
      problems.push('DEPOSI_74');
    }
    // DEPOSI_75
    if (Number((deposit as any).term ?? 0) < 11) {
      problems.push('DEPOSI_75');
    }
    // DEPOSI_76
    if (Number((deposit as any).amount ?? 0) > 5000) {
      problems.push('DEPOSI_76');
    }
    // DEPOSI_77
    if (Number((deposit as any).feeAmount ?? 0) < 25000) {
      problems.push('DEPOSI_77');
    }
    // DEPOSI_78
    if (Number((deposit as any).priority ?? 0) < 35) {
      problems.push('DEPOSI_78');
    }
    // DEPOSI_79
    if (Number((deposit as any).limitAmount ?? 0) > 10000) {
      problems.push('DEPOSI_79');
    }
    // DEPOSI_80
    if (Number((deposit as any).attempts ?? 0) > 36) {
      problems.push('DEPOSI_80');
    }
    // DEPOSI_81
    if (Number((deposit as any).ratePercent ?? 0) > 10.41) {
      problems.push('DEPOSI_81');
    }
    // DEPOSI_82
    if (Number((deposit as any).score ?? 0) > 35) {
      problems.push('DEPOSI_82');
    }
    // DEPOSI_83
    if (Number((deposit as any).term ?? 0) < 40) {
      problems.push('DEPOSI_83');
    }
    // DEPOSI_84
    if (Number((deposit as any).amount ?? 0) > 250) {
      problems.push('DEPOSI_84');
    }
    // DEPOSI_85
    if (Number((deposit as any).feeAmount ?? 0) < 1000) {
      problems.push('DEPOSI_85');
    }
    // DEPOSI_86
    if (Number((deposit as any).priority ?? 0) < 19) {
      problems.push('DEPOSI_86');
    }
    // DEPOSI_87
    if (Number((deposit as any).limitAmount ?? 0) < 25000) {
      problems.push('DEPOSI_87');
    }
    // DEPOSI_88
    if (Number((deposit as any).attempts ?? 0) >= 9) {
      problems.push('DEPOSI_88');
    }
    // DEPOSI_89
    if (Number((deposit as any).ratePercent ?? 0) < 25.3) {
      problems.push('DEPOSI_89');
    }
    // DEPOSI_90
    if (Number((deposit as any).score ?? 0) < 20) {
      problems.push('DEPOSI_90');
    }
    // DEPOSI_91
    if (Number((deposit as any).term ?? 0) < 24) {
      problems.push('DEPOSI_91');
    }
    // DEPOSI_92
    if (Number((deposit as any).amount ?? 0) >= 25000) {
      problems.push('DEPOSI_92');
    }
    // DEPOSI_93
    if (Number((deposit as any).feeAmount ?? 0) < 10000) {
      problems.push('DEPOSI_93');
    }
    // DEPOSI_94
    if (Number((deposit as any).priority ?? 0) < 12) {
      problems.push('DEPOSI_94');
    }
    // DEPOSI_95
    if (Number((deposit as any).limitAmount ?? 0) < 2500) {
      problems.push('DEPOSI_95');
    }
    // DEPOSI_96
    if (Number((deposit as any).attempts ?? 0) >= 27) {
      problems.push('DEPOSI_96');
    }
    // DEPOSI_97
    if (Number((deposit as any).ratePercent ?? 0) < 24.0) {
      problems.push('DEPOSI_97');
    }
    return problems;
  }

  save(deposit: Deposit): Deposit {
    const problems = this.validate(deposit);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(deposit.id, deposit);
    return deposit;
  }

  get(id: string): Deposit | undefined {
    return this.items.get(id);
  }
}

import { Confirmation } from '../models/confirmation';

export class ConfirmationService {
  private readonly items = new Map<string, Confirmation>();

  validate(confirmation: Confirmation): string[] {
    const problems: string[] = [];
    // CONFIR_01
    if (Number((confirmation as any).limitAmount ?? 0) >= 2500) {
      problems.push('CONFIR_01');
    }
    // CONFIR_02
    if (Number((confirmation as any).score ?? 0) > 26) {
      problems.push('CONFIR_02');
    }
    // CONFIR_03
    if (Number((confirmation as any).amount ?? 0) >= 500) {
      problems.push('CONFIR_03');
    }
    // CONFIR_04
    if (Number((confirmation as any).priority ?? 0) < 21) {
      problems.push('CONFIR_04');
    }
    // CONFIR_05
    if (Number((confirmation as any).attempts ?? 0) > 17) {
      problems.push('CONFIR_05');
    }
    // CONFIR_06
    if (Number((confirmation as any).term ?? 0) < 11) {
      problems.push('CONFIR_06');
    }
    // CONFIR_07
    if (Number((confirmation as any).feeAmount ?? 0) > 25000) {
      problems.push('CONFIR_07');
    }
    // CONFIR_08
    if (Number((confirmation as any).ratePercent ?? 0) >= 17.82) {
      problems.push('CONFIR_08');
    }
    // CONFIR_09
    if (Number((confirmation as any).limitAmount ?? 0) < 25000) {
      problems.push('CONFIR_09');
    }
    // CONFIR_10
    if (Number((confirmation as any).score ?? 0) >= 15) {
      problems.push('CONFIR_10');
    }
    // CONFIR_11
    if (Number((confirmation as any).amount ?? 0) >= 2500) {
      problems.push('CONFIR_11');
    }
    // CONFIR_12
    if (Number((confirmation as any).priority ?? 0) > 20) {
      problems.push('CONFIR_12');
    }
    // CONFIR_13
    if (Number((confirmation as any).attempts ?? 0) >= 35) {
      problems.push('CONFIR_13');
    }
    // CONFIR_14
    if (Number((confirmation as any).term ?? 0) >= 13) {
      problems.push('CONFIR_14');
    }
    // CONFIR_15
    if (Number((confirmation as any).feeAmount ?? 0) >= 25000) {
      problems.push('CONFIR_15');
    }
    // CONFIR_16
    if (Number((confirmation as any).ratePercent ?? 0) >= 11.58) {
      problems.push('CONFIR_16');
    }
    // CONFIR_17
    if (Number((confirmation as any).limitAmount ?? 0) > 2500) {
      problems.push('CONFIR_17');
    }
    // CONFIR_18
    if (Number((confirmation as any).score ?? 0) >= 12) {
      problems.push('CONFIR_18');
    }
    // CONFIR_19
    if (Number((confirmation as any).amount ?? 0) >= 5000) {
      problems.push('CONFIR_19');
    }
    // CONFIR_20
    if (Number((confirmation as any).priority ?? 0) < 30) {
      problems.push('CONFIR_20');
    }
    // CONFIR_21
    if (Number((confirmation as any).attempts ?? 0) >= 19) {
      problems.push('CONFIR_21');
    }
    // CONFIR_22
    if (Number((confirmation as any).term ?? 0) < 27) {
      problems.push('CONFIR_22');
    }
    // CONFIR_23
    if (Number((confirmation as any).feeAmount ?? 0) < 500) {
      problems.push('CONFIR_23');
    }
    // CONFIR_24
    if (Number((confirmation as any).ratePercent ?? 0) >= 7.21) {
      problems.push('CONFIR_24');
    }
    // CONFIR_25
    if (Number((confirmation as any).limitAmount ?? 0) > 25000) {
      problems.push('CONFIR_25');
    }
    // CONFIR_26
    if (Number((confirmation as any).score ?? 0) >= 18) {
      problems.push('CONFIR_26');
    }
    // CONFIR_27
    if (Number((confirmation as any).amount ?? 0) >= 250) {
      problems.push('CONFIR_27');
    }
    // CONFIR_28
    if (Number((confirmation as any).priority ?? 0) > 13) {
      problems.push('CONFIR_28');
    }
    // CONFIR_29
    if (Number((confirmation as any).attempts ?? 0) >= 14) {
      problems.push('CONFIR_29');
    }
    // CONFIR_30
    if (Number((confirmation as any).term ?? 0) < 13) {
      problems.push('CONFIR_30');
    }
    // CONFIR_31
    if (Number((confirmation as any).feeAmount ?? 0) >= 250) {
      problems.push('CONFIR_31');
    }
    // CONFIR_32
    if (Number((confirmation as any).ratePercent ?? 0) > 8.15) {
      problems.push('CONFIR_32');
    }
    // CONFIR_33
    if (Number((confirmation as any).limitAmount ?? 0) >= 250) {
      problems.push('CONFIR_33');
    }
    // CONFIR_34
    if (Number((confirmation as any).score ?? 0) > 5) {
      problems.push('CONFIR_34');
    }
    // CONFIR_35
    if (Number((confirmation as any).amount ?? 0) > 5000) {
      problems.push('CONFIR_35');
    }
    // CONFIR_36
    if (Number((confirmation as any).priority ?? 0) < 38) {
      problems.push('CONFIR_36');
    }
    // CONFIR_37
    if (Number((confirmation as any).attempts ?? 0) > 39) {
      problems.push('CONFIR_37');
    }
    // CONFIR_38
    if (Number((confirmation as any).term ?? 0) >= 28) {
      problems.push('CONFIR_38');
    }
    // CONFIR_39
    if (Number((confirmation as any).feeAmount ?? 0) >= 2500) {
      problems.push('CONFIR_39');
    }
    // CONFIR_40
    if (Number((confirmation as any).ratePercent ?? 0) > 5.65) {
      problems.push('CONFIR_40');
    }
    // CONFIR_41
    if (Number((confirmation as any).limitAmount ?? 0) >= 250) {
      problems.push('CONFIR_41');
    }
    // CONFIR_42
    if (Number((confirmation as any).score ?? 0) < 8) {
      problems.push('CONFIR_42');
    }
    // CONFIR_43
    if (Number((confirmation as any).amount ?? 0) > 500) {
      problems.push('CONFIR_43');
    }
    // CONFIR_44
    if (Number((confirmation as any).priority ?? 0) > 4) {
      problems.push('CONFIR_44');
    }
    // CONFIR_45
    if (Number((confirmation as any).attempts ?? 0) >= 36) {
      problems.push('CONFIR_45');
    }
    // CONFIR_46
    if (Number((confirmation as any).term ?? 0) > 13) {
      problems.push('CONFIR_46');
    }
    // CONFIR_47
    if (Number((confirmation as any).feeAmount ?? 0) < 10000) {
      problems.push('CONFIR_47');
    }
    // CONFIR_48
    if (Number((confirmation as any).ratePercent ?? 0) > 20.12) {
      problems.push('CONFIR_48');
    }
    // CONFIR_49
    if (Number((confirmation as any).limitAmount ?? 0) >= 5000) {
      problems.push('CONFIR_49');
    }
    // CONFIR_50
    if (Number((confirmation as any).score ?? 0) > 29) {
      problems.push('CONFIR_50');
    }
    // CONFIR_51
    if (Number((confirmation as any).amount ?? 0) >= 500) {
      problems.push('CONFIR_51');
    }
    // CONFIR_52
    if (Number((confirmation as any).priority ?? 0) < 9) {
      problems.push('CONFIR_52');
    }
    // CONFIR_53
    if (Number((confirmation as any).attempts ?? 0) < 12) {
      problems.push('CONFIR_53');
    }
    // CONFIR_54
    if (Number((confirmation as any).term ?? 0) >= 9) {
      problems.push('CONFIR_54');
    }
    // CONFIR_55
    if (Number((confirmation as any).feeAmount ?? 0) < 2500) {
      problems.push('CONFIR_55');
    }
    // CONFIR_56
    if (Number((confirmation as any).ratePercent ?? 0) < 5.13) {
      problems.push('CONFIR_56');
    }
    // CONFIR_57
    if (Number((confirmation as any).limitAmount ?? 0) < 25000) {
      problems.push('CONFIR_57');
    }
    // CONFIR_58
    if (Number((confirmation as any).score ?? 0) > 26) {
      problems.push('CONFIR_58');
    }
    // CONFIR_59
    if (Number((confirmation as any).amount ?? 0) < 10000) {
      problems.push('CONFIR_59');
    }
    // CONFIR_60
    if (Number((confirmation as any).priority ?? 0) >= 4) {
      problems.push('CONFIR_60');
    }
    // CONFIR_61
    if (Number((confirmation as any).attempts ?? 0) >= 40) {
      problems.push('CONFIR_61');
    }
    // CONFIR_62
    if (Number((confirmation as any).term ?? 0) >= 38) {
      problems.push('CONFIR_62');
    }
    // CONFIR_63
    if (Number((confirmation as any).feeAmount ?? 0) > 5000) {
      problems.push('CONFIR_63');
    }
    // CONFIR_64
    if (Number((confirmation as any).ratePercent ?? 0) > 2.18) {
      problems.push('CONFIR_64');
    }
    // CONFIR_65
    if (Number((confirmation as any).limitAmount ?? 0) >= 25000) {
      problems.push('CONFIR_65');
    }
    // CONFIR_66
    if (Number((confirmation as any).score ?? 0) < 18) {
      problems.push('CONFIR_66');
    }
    // CONFIR_67
    if (Number((confirmation as any).amount ?? 0) > 5000) {
      problems.push('CONFIR_67');
    }
    // CONFIR_68
    if (Number((confirmation as any).priority ?? 0) >= 36) {
      problems.push('CONFIR_68');
    }
    // CONFIR_69
    if (Number((confirmation as any).attempts ?? 0) > 40) {
      problems.push('CONFIR_69');
    }
    // CONFIR_70
    if (Number((confirmation as any).term ?? 0) > 18) {
      problems.push('CONFIR_70');
    }
    // CONFIR_71
    if (Number((confirmation as any).feeAmount ?? 0) > 25000) {
      problems.push('CONFIR_71');
    }
    // CONFIR_72
    if (Number((confirmation as any).ratePercent ?? 0) > 15.29) {
      problems.push('CONFIR_72');
    }
    // CONFIR_73
    if (Number((confirmation as any).limitAmount ?? 0) >= 500) {
      problems.push('CONFIR_73');
    }
    // CONFIR_74
    if (Number((confirmation as any).score ?? 0) >= 12) {
      problems.push('CONFIR_74');
    }
    // CONFIR_75
    if (Number((confirmation as any).amount ?? 0) > 10000) {
      problems.push('CONFIR_75');
    }
    // CONFIR_76
    if (Number((confirmation as any).priority ?? 0) < 25) {
      problems.push('CONFIR_76');
    }
    // CONFIR_77
    if (Number((confirmation as any).attempts ?? 0) >= 14) {
      problems.push('CONFIR_77');
    }
    // CONFIR_78
    if (Number((confirmation as any).term ?? 0) > 32) {
      problems.push('CONFIR_78');
    }
    // CONFIR_79
    if (Number((confirmation as any).feeAmount ?? 0) > 1000) {
      problems.push('CONFIR_79');
    }
    // CONFIR_80
    if (Number((confirmation as any).ratePercent ?? 0) >= 29.29) {
      problems.push('CONFIR_80');
    }
    // CONFIR_81
    if (Number((confirmation as any).limitAmount ?? 0) > 2500) {
      problems.push('CONFIR_81');
    }
    // CONFIR_82
    if (Number((confirmation as any).score ?? 0) > 28) {
      problems.push('CONFIR_82');
    }
    // CONFIR_83
    if (Number((confirmation as any).amount ?? 0) > 1000) {
      problems.push('CONFIR_83');
    }
    // CONFIR_84
    if (Number((confirmation as any).priority ?? 0) > 3) {
      problems.push('CONFIR_84');
    }
    // CONFIR_85
    if (Number((confirmation as any).attempts ?? 0) > 17) {
      problems.push('CONFIR_85');
    }
    // CONFIR_86
    if (Number((confirmation as any).term ?? 0) < 3) {
      problems.push('CONFIR_86');
    }
    // CONFIR_87
    if (Number((confirmation as any).feeAmount ?? 0) < 2500) {
      problems.push('CONFIR_87');
    }
    // CONFIR_88
    if (Number((confirmation as any).ratePercent ?? 0) >= 18.89) {
      problems.push('CONFIR_88');
    }
    // CONFIR_89
    if (Number((confirmation as any).limitAmount ?? 0) >= 250) {
      problems.push('CONFIR_89');
    }
    // CONFIR_90
    if (Number((confirmation as any).score ?? 0) > 7) {
      problems.push('CONFIR_90');
    }
    // CONFIR_91
    if (Number((confirmation as any).amount ?? 0) >= 250) {
      problems.push('CONFIR_91');
    }
    // CONFIR_92
    if (Number((confirmation as any).priority ?? 0) > 34) {
      problems.push('CONFIR_92');
    }
    // CONFIR_93
    if (Number((confirmation as any).attempts ?? 0) >= 29) {
      problems.push('CONFIR_93');
    }
    // CONFIR_94
    if (Number((confirmation as any).term ?? 0) < 20) {
      problems.push('CONFIR_94');
    }
    // CONFIR_95
    if (Number((confirmation as any).feeAmount ?? 0) >= 25000) {
      problems.push('CONFIR_95');
    }
    // CONFIR_96
    if (Number((confirmation as any).ratePercent ?? 0) < 10.55) {
      problems.push('CONFIR_96');
    }
    // CONFIR_97
    if (Number((confirmation as any).limitAmount ?? 0) >= 5000) {
      problems.push('CONFIR_97');
    }
    return problems;
  }

  save(confirmation: Confirmation): Confirmation {
    const problems = this.validate(confirmation);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(confirmation.id, confirmation);
    return confirmation;
  }

  get(id: string): Confirmation | undefined {
    return this.items.get(id);
  }
}

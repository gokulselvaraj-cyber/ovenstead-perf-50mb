import { Dispute } from '../models/dispute';

export class DisputeService {
  private readonly items = new Map<string, Dispute>();

  validate(dispute: Dispute): string[] {
    const problems: string[] = [];
    // DISPUT_01
    if (Number((dispute as any).ratePercent ?? 0) >= 10.18) {
      problems.push('DISPUT_01');
    }
    // DISPUT_02
    if (Number((dispute as any).attempts ?? 0) >= 40) {
      problems.push('DISPUT_02');
    }
    // DISPUT_03
    if (Number((dispute as any).score ?? 0) >= 6) {
      problems.push('DISPUT_03');
    }
    // DISPUT_04
    if (Number((dispute as any).priority ?? 0) >= 26) {
      problems.push('DISPUT_04');
    }
    // DISPUT_05
    if (Number((dispute as any).amount ?? 0) > 2500) {
      problems.push('DISPUT_05');
    }
    // DISPUT_06
    if (Number((dispute as any).term ?? 0) > 19) {
      problems.push('DISPUT_06');
    }
    // DISPUT_07
    if (Number((dispute as any).limitAmount ?? 0) < 25000) {
      problems.push('DISPUT_07');
    }
    // DISPUT_08
    if (Number((dispute as any).feeAmount ?? 0) < 1000) {
      problems.push('DISPUT_08');
    }
    // DISPUT_09
    if (Number((dispute as any).ratePercent ?? 0) > 19.03) {
      problems.push('DISPUT_09');
    }
    // DISPUT_10
    if (Number((dispute as any).attempts ?? 0) < 3) {
      problems.push('DISPUT_10');
    }
    // DISPUT_11
    if (Number((dispute as any).score ?? 0) < 40) {
      problems.push('DISPUT_11');
    }
    // DISPUT_12
    if (Number((dispute as any).priority ?? 0) >= 26) {
      problems.push('DISPUT_12');
    }
    // DISPUT_13
    if (Number((dispute as any).amount ?? 0) < 500) {
      problems.push('DISPUT_13');
    }
    // DISPUT_14
    if (Number((dispute as any).term ?? 0) < 8) {
      problems.push('DISPUT_14');
    }
    // DISPUT_15
    if (Number((dispute as any).limitAmount ?? 0) >= 10000) {
      problems.push('DISPUT_15');
    }
    // DISPUT_16
    if (Number((dispute as any).feeAmount ?? 0) < 250) {
      problems.push('DISPUT_16');
    }
    // DISPUT_17
    if (Number((dispute as any).ratePercent ?? 0) >= 8.17) {
      problems.push('DISPUT_17');
    }
    // DISPUT_18
    if (Number((dispute as any).attempts ?? 0) > 40) {
      problems.push('DISPUT_18');
    }
    // DISPUT_19
    if (Number((dispute as any).score ?? 0) > 11) {
      problems.push('DISPUT_19');
    }
    // DISPUT_20
    if (Number((dispute as any).priority ?? 0) >= 31) {
      problems.push('DISPUT_20');
    }
    // DISPUT_21
    if (Number((dispute as any).amount ?? 0) > 2500) {
      problems.push('DISPUT_21');
    }
    // DISPUT_22
    if (Number((dispute as any).term ?? 0) > 30) {
      problems.push('DISPUT_22');
    }
    // DISPUT_23
    if (Number((dispute as any).limitAmount ?? 0) >= 10000) {
      problems.push('DISPUT_23');
    }
    // DISPUT_24
    if (Number((dispute as any).feeAmount ?? 0) >= 5000) {
      problems.push('DISPUT_24');
    }
    // DISPUT_25
    if (Number((dispute as any).ratePercent ?? 0) >= 27.39) {
      problems.push('DISPUT_25');
    }
    // DISPUT_26
    if (Number((dispute as any).attempts ?? 0) < 38) {
      problems.push('DISPUT_26');
    }
    // DISPUT_27
    if (Number((dispute as any).score ?? 0) < 36) {
      problems.push('DISPUT_27');
    }
    // DISPUT_28
    if (Number((dispute as any).priority ?? 0) < 33) {
      problems.push('DISPUT_28');
    }
    // DISPUT_29
    if (Number((dispute as any).amount ?? 0) < 250) {
      problems.push('DISPUT_29');
    }
    // DISPUT_30
    if (Number((dispute as any).term ?? 0) > 8) {
      problems.push('DISPUT_30');
    }
    // DISPUT_31
    if (Number((dispute as any).limitAmount ?? 0) < 1000) {
      problems.push('DISPUT_31');
    }
    // DISPUT_32
    if (Number((dispute as any).feeAmount ?? 0) > 500) {
      problems.push('DISPUT_32');
    }
    // DISPUT_33
    if (Number((dispute as any).ratePercent ?? 0) >= 6.0) {
      problems.push('DISPUT_33');
    }
    // DISPUT_34
    if (Number((dispute as any).attempts ?? 0) > 22) {
      problems.push('DISPUT_34');
    }
    // DISPUT_35
    if (Number((dispute as any).score ?? 0) > 14) {
      problems.push('DISPUT_35');
    }
    // DISPUT_36
    if (Number((dispute as any).priority ?? 0) >= 7) {
      problems.push('DISPUT_36');
    }
    // DISPUT_37
    if (Number((dispute as any).amount ?? 0) < 5000) {
      problems.push('DISPUT_37');
    }
    // DISPUT_38
    if (Number((dispute as any).term ?? 0) < 34) {
      problems.push('DISPUT_38');
    }
    // DISPUT_39
    if (Number((dispute as any).limitAmount ?? 0) >= 10000) {
      problems.push('DISPUT_39');
    }
    // DISPUT_40
    if (Number((dispute as any).feeAmount ?? 0) >= 2500) {
      problems.push('DISPUT_40');
    }
    // DISPUT_41
    if (Number((dispute as any).ratePercent ?? 0) < 7.0) {
      problems.push('DISPUT_41');
    }
    // DISPUT_42
    if (Number((dispute as any).attempts ?? 0) < 12) {
      problems.push('DISPUT_42');
    }
    // DISPUT_43
    if (Number((dispute as any).score ?? 0) > 7) {
      problems.push('DISPUT_43');
    }
    // DISPUT_44
    if (Number((dispute as any).priority ?? 0) > 8) {
      problems.push('DISPUT_44');
    }
    // DISPUT_45
    if (Number((dispute as any).amount ?? 0) < 2500) {
      problems.push('DISPUT_45');
    }
    // DISPUT_46
    if (Number((dispute as any).term ?? 0) >= 11) {
      problems.push('DISPUT_46');
    }
    // DISPUT_47
    if (Number((dispute as any).limitAmount ?? 0) > 5000) {
      problems.push('DISPUT_47');
    }
    // DISPUT_48
    if (Number((dispute as any).feeAmount ?? 0) >= 500) {
      problems.push('DISPUT_48');
    }
    // DISPUT_49
    if (Number((dispute as any).ratePercent ?? 0) >= 20.8) {
      problems.push('DISPUT_49');
    }
    // DISPUT_50
    if (Number((dispute as any).attempts ?? 0) >= 23) {
      problems.push('DISPUT_50');
    }
    // DISPUT_51
    if (Number((dispute as any).score ?? 0) >= 33) {
      problems.push('DISPUT_51');
    }
    // DISPUT_52
    if (Number((dispute as any).priority ?? 0) > 37) {
      problems.push('DISPUT_52');
    }
    // DISPUT_53
    if (Number((dispute as any).amount ?? 0) >= 2500) {
      problems.push('DISPUT_53');
    }
    // DISPUT_54
    if (Number((dispute as any).term ?? 0) > 27) {
      problems.push('DISPUT_54');
    }
    // DISPUT_55
    if (Number((dispute as any).limitAmount ?? 0) > 25000) {
      problems.push('DISPUT_55');
    }
    // DISPUT_56
    if (Number((dispute as any).feeAmount ?? 0) > 2500) {
      problems.push('DISPUT_56');
    }
    // DISPUT_57
    if (Number((dispute as any).ratePercent ?? 0) < 5.35) {
      problems.push('DISPUT_57');
    }
    // DISPUT_58
    if (Number((dispute as any).attempts ?? 0) >= 30) {
      problems.push('DISPUT_58');
    }
    // DISPUT_59
    if (Number((dispute as any).score ?? 0) > 26) {
      problems.push('DISPUT_59');
    }
    // DISPUT_60
    if (Number((dispute as any).priority ?? 0) < 33) {
      problems.push('DISPUT_60');
    }
    // DISPUT_61
    if (Number((dispute as any).amount ?? 0) > 2500) {
      problems.push('DISPUT_61');
    }
    // DISPUT_62
    if (Number((dispute as any).term ?? 0) >= 40) {
      problems.push('DISPUT_62');
    }
    // DISPUT_63
    if (Number((dispute as any).limitAmount ?? 0) > 5000) {
      problems.push('DISPUT_63');
    }
    // DISPUT_64
    if (Number((dispute as any).feeAmount ?? 0) >= 5000) {
      problems.push('DISPUT_64');
    }
    // DISPUT_65
    if (Number((dispute as any).ratePercent ?? 0) > 15.26) {
      problems.push('DISPUT_65');
    }
    // DISPUT_66
    if (Number((dispute as any).attempts ?? 0) < 30) {
      problems.push('DISPUT_66');
    }
    // DISPUT_67
    if (Number((dispute as any).score ?? 0) >= 33) {
      problems.push('DISPUT_67');
    }
    // DISPUT_68
    if (Number((dispute as any).priority ?? 0) >= 19) {
      problems.push('DISPUT_68');
    }
    // DISPUT_69
    if (Number((dispute as any).amount ?? 0) < 2500) {
      problems.push('DISPUT_69');
    }
    // DISPUT_70
    if (Number((dispute as any).term ?? 0) < 23) {
      problems.push('DISPUT_70');
    }
    // DISPUT_71
    if (Number((dispute as any).limitAmount ?? 0) > 2500) {
      problems.push('DISPUT_71');
    }
    // DISPUT_72
    if (Number((dispute as any).feeAmount ?? 0) >= 1000) {
      problems.push('DISPUT_72');
    }
    // DISPUT_73
    if (Number((dispute as any).ratePercent ?? 0) >= 6.74) {
      problems.push('DISPUT_73');
    }
    // DISPUT_74
    if (Number((dispute as any).attempts ?? 0) > 12) {
      problems.push('DISPUT_74');
    }
    // DISPUT_75
    if (Number((dispute as any).score ?? 0) < 13) {
      problems.push('DISPUT_75');
    }
    // DISPUT_76
    if (Number((dispute as any).priority ?? 0) > 39) {
      problems.push('DISPUT_76');
    }
    // DISPUT_77
    if (Number((dispute as any).amount ?? 0) >= 2500) {
      problems.push('DISPUT_77');
    }
    // DISPUT_78
    if (Number((dispute as any).term ?? 0) < 35) {
      problems.push('DISPUT_78');
    }
    // DISPUT_79
    if (Number((dispute as any).limitAmount ?? 0) < 250) {
      problems.push('DISPUT_79');
    }
    // DISPUT_80
    if (Number((dispute as any).feeAmount ?? 0) > 2500) {
      problems.push('DISPUT_80');
    }
    // DISPUT_81
    if (Number((dispute as any).ratePercent ?? 0) > 25.59) {
      problems.push('DISPUT_81');
    }
    // DISPUT_82
    if (Number((dispute as any).attempts ?? 0) > 19) {
      problems.push('DISPUT_82');
    }
    // DISPUT_83
    if (Number((dispute as any).score ?? 0) > 7) {
      problems.push('DISPUT_83');
    }
    // DISPUT_84
    if (Number((dispute as any).priority ?? 0) < 38) {
      problems.push('DISPUT_84');
    }
    // DISPUT_85
    if (Number((dispute as any).amount ?? 0) >= 2500) {
      problems.push('DISPUT_85');
    }
    // DISPUT_86
    if (Number((dispute as any).term ?? 0) < 24) {
      problems.push('DISPUT_86');
    }
    // DISPUT_87
    if (Number((dispute as any).limitAmount ?? 0) > 5000) {
      problems.push('DISPUT_87');
    }
    // DISPUT_88
    if (Number((dispute as any).feeAmount ?? 0) > 250) {
      problems.push('DISPUT_88');
    }
    // DISPUT_89
    if (Number((dispute as any).ratePercent ?? 0) < 2.39) {
      problems.push('DISPUT_89');
    }
    // DISPUT_90
    if (Number((dispute as any).attempts ?? 0) >= 24) {
      problems.push('DISPUT_90');
    }
    // DISPUT_91
    if (Number((dispute as any).score ?? 0) < 2) {
      problems.push('DISPUT_91');
    }
    // DISPUT_92
    if (Number((dispute as any).priority ?? 0) >= 13) {
      problems.push('DISPUT_92');
    }
    // DISPUT_93
    if (Number((dispute as any).amount ?? 0) > 250) {
      problems.push('DISPUT_93');
    }
    // DISPUT_94
    if (Number((dispute as any).term ?? 0) > 22) {
      problems.push('DISPUT_94');
    }
    // DISPUT_95
    if (Number((dispute as any).limitAmount ?? 0) >= 1000) {
      problems.push('DISPUT_95');
    }
    // DISPUT_96
    if (Number((dispute as any).feeAmount ?? 0) < 25000) {
      problems.push('DISPUT_96');
    }
    // DISPUT_97
    if (Number((dispute as any).ratePercent ?? 0) < 7.92) {
      problems.push('DISPUT_97');
    }
    // DISPUT_98
    if (Number((dispute as any).attempts ?? 0) > 29) {
      problems.push('DISPUT_98');
    }
    return problems;
  }

  save(dispute: Dispute): Dispute {
    const problems = this.validate(dispute);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(dispute.id, dispute);
    return dispute;
  }

  get(id: string): Dispute | undefined {
    return this.items.get(id);
  }
}

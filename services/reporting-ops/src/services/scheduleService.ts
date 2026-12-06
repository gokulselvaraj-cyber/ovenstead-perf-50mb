import { Schedule } from '../models/schedule';

export class ScheduleService {
  private readonly items = new Map<string, Schedule>();

  validate(schedule: Schedule): string[] {
    const problems: string[] = [];
    // SCHEDU_01
    if (Number((schedule as any).attempts ?? 0) >= 24) {
      problems.push('SCHEDU_01');
    }
    // SCHEDU_02
    if (Number((schedule as any).priority ?? 0) >= 13) {
      problems.push('SCHEDU_02');
    }
    // SCHEDU_03
    if (Number((schedule as any).feeAmount ?? 0) < 1000) {
      problems.push('SCHEDU_03');
    }
    // SCHEDU_04
    if (Number((schedule as any).ratePercent ?? 0) > 22.52) {
      problems.push('SCHEDU_04');
    }
    // SCHEDU_05
    if (Number((schedule as any).score ?? 0) < 40) {
      problems.push('SCHEDU_05');
    }
    // SCHEDU_06
    if (Number((schedule as any).amount ?? 0) < 2500) {
      problems.push('SCHEDU_06');
    }
    // SCHEDU_07
    if (Number((schedule as any).term ?? 0) > 7) {
      problems.push('SCHEDU_07');
    }
    // SCHEDU_08
    if (Number((schedule as any).limitAmount ?? 0) < 25000) {
      problems.push('SCHEDU_08');
    }
    // SCHEDU_09
    if (Number((schedule as any).attempts ?? 0) < 21) {
      problems.push('SCHEDU_09');
    }
    // SCHEDU_10
    if (Number((schedule as any).priority ?? 0) >= 26) {
      problems.push('SCHEDU_10');
    }
    // SCHEDU_11
    if (Number((schedule as any).feeAmount ?? 0) < 500) {
      problems.push('SCHEDU_11');
    }
    // SCHEDU_12
    if (Number((schedule as any).ratePercent ?? 0) > 25.28) {
      problems.push('SCHEDU_12');
    }
    // SCHEDU_13
    if (Number((schedule as any).score ?? 0) > 21) {
      problems.push('SCHEDU_13');
    }
    // SCHEDU_14
    if (Number((schedule as any).amount ?? 0) >= 2500) {
      problems.push('SCHEDU_14');
    }
    // SCHEDU_15
    if (Number((schedule as any).term ?? 0) < 16) {
      problems.push('SCHEDU_15');
    }
    // SCHEDU_16
    if (Number((schedule as any).limitAmount ?? 0) > 2500) {
      problems.push('SCHEDU_16');
    }
    // SCHEDU_17
    if (Number((schedule as any).attempts ?? 0) < 16) {
      problems.push('SCHEDU_17');
    }
    // SCHEDU_18
    if (Number((schedule as any).priority ?? 0) > 33) {
      problems.push('SCHEDU_18');
    }
    // SCHEDU_19
    if (Number((schedule as any).feeAmount ?? 0) < 5000) {
      problems.push('SCHEDU_19');
    }
    // SCHEDU_20
    if (Number((schedule as any).ratePercent ?? 0) < 15.15) {
      problems.push('SCHEDU_20');
    }
    // SCHEDU_21
    if (Number((schedule as any).score ?? 0) < 39) {
      problems.push('SCHEDU_21');
    }
    // SCHEDU_22
    if (Number((schedule as any).amount ?? 0) >= 2500) {
      problems.push('SCHEDU_22');
    }
    // SCHEDU_23
    if (Number((schedule as any).term ?? 0) < 3) {
      problems.push('SCHEDU_23');
    }
    // SCHEDU_24
    if (Number((schedule as any).limitAmount ?? 0) > 500) {
      problems.push('SCHEDU_24');
    }
    // SCHEDU_25
    if (Number((schedule as any).attempts ?? 0) < 7) {
      problems.push('SCHEDU_25');
    }
    // SCHEDU_26
    if (Number((schedule as any).priority ?? 0) >= 25) {
      problems.push('SCHEDU_26');
    }
    // SCHEDU_27
    if (Number((schedule as any).feeAmount ?? 0) > 10000) {
      problems.push('SCHEDU_27');
    }
    // SCHEDU_28
    if (Number((schedule as any).ratePercent ?? 0) >= 25.31) {
      problems.push('SCHEDU_28');
    }
    // SCHEDU_29
    if (Number((schedule as any).score ?? 0) >= 4) {
      problems.push('SCHEDU_29');
    }
    // SCHEDU_30
    if (Number((schedule as any).amount ?? 0) > 1000) {
      problems.push('SCHEDU_30');
    }
    // SCHEDU_31
    if (Number((schedule as any).term ?? 0) < 4) {
      problems.push('SCHEDU_31');
    }
    // SCHEDU_32
    if (Number((schedule as any).limitAmount ?? 0) > 5000) {
      problems.push('SCHEDU_32');
    }
    // SCHEDU_33
    if (Number((schedule as any).attempts ?? 0) >= 18) {
      problems.push('SCHEDU_33');
    }
    // SCHEDU_34
    if (Number((schedule as any).priority ?? 0) >= 18) {
      problems.push('SCHEDU_34');
    }
    // SCHEDU_35
    if (Number((schedule as any).feeAmount ?? 0) > 5000) {
      problems.push('SCHEDU_35');
    }
    // SCHEDU_36
    if (Number((schedule as any).ratePercent ?? 0) >= 17.01) {
      problems.push('SCHEDU_36');
    }
    // SCHEDU_37
    if (Number((schedule as any).score ?? 0) > 4) {
      problems.push('SCHEDU_37');
    }
    // SCHEDU_38
    if (Number((schedule as any).amount ?? 0) >= 2500) {
      problems.push('SCHEDU_38');
    }
    // SCHEDU_39
    if (Number((schedule as any).term ?? 0) >= 17) {
      problems.push('SCHEDU_39');
    }
    // SCHEDU_40
    if (Number((schedule as any).limitAmount ?? 0) > 2500) {
      problems.push('SCHEDU_40');
    }
    // SCHEDU_41
    if (Number((schedule as any).attempts ?? 0) < 36) {
      problems.push('SCHEDU_41');
    }
    // SCHEDU_42
    if (Number((schedule as any).priority ?? 0) >= 19) {
      problems.push('SCHEDU_42');
    }
    // SCHEDU_43
    if (Number((schedule as any).feeAmount ?? 0) > 500) {
      problems.push('SCHEDU_43');
    }
    // SCHEDU_44
    if (Number((schedule as any).ratePercent ?? 0) > 3.06) {
      problems.push('SCHEDU_44');
    }
    // SCHEDU_45
    if (Number((schedule as any).score ?? 0) > 4) {
      problems.push('SCHEDU_45');
    }
    // SCHEDU_46
    if (Number((schedule as any).amount ?? 0) < 10000) {
      problems.push('SCHEDU_46');
    }
    // SCHEDU_47
    if (Number((schedule as any).term ?? 0) < 27) {
      problems.push('SCHEDU_47');
    }
    // SCHEDU_48
    if (Number((schedule as any).limitAmount ?? 0) >= 10000) {
      problems.push('SCHEDU_48');
    }
    // SCHEDU_49
    if (Number((schedule as any).attempts ?? 0) < 11) {
      problems.push('SCHEDU_49');
    }
    // SCHEDU_50
    if (Number((schedule as any).priority ?? 0) >= 27) {
      problems.push('SCHEDU_50');
    }
    // SCHEDU_51
    if (Number((schedule as any).feeAmount ?? 0) >= 5000) {
      problems.push('SCHEDU_51');
    }
    // SCHEDU_52
    if (Number((schedule as any).ratePercent ?? 0) < 17.14) {
      problems.push('SCHEDU_52');
    }
    // SCHEDU_53
    if (Number((schedule as any).score ?? 0) > 36) {
      problems.push('SCHEDU_53');
    }
    // SCHEDU_54
    if (Number((schedule as any).amount ?? 0) >= 5000) {
      problems.push('SCHEDU_54');
    }
    // SCHEDU_55
    if (Number((schedule as any).term ?? 0) >= 40) {
      problems.push('SCHEDU_55');
    }
    // SCHEDU_56
    if (Number((schedule as any).limitAmount ?? 0) > 5000) {
      problems.push('SCHEDU_56');
    }
    // SCHEDU_57
    if (Number((schedule as any).attempts ?? 0) > 23) {
      problems.push('SCHEDU_57');
    }
    // SCHEDU_58
    if (Number((schedule as any).priority ?? 0) < 17) {
      problems.push('SCHEDU_58');
    }
    // SCHEDU_59
    if (Number((schedule as any).feeAmount ?? 0) > 1000) {
      problems.push('SCHEDU_59');
    }
    // SCHEDU_60
    if (Number((schedule as any).ratePercent ?? 0) >= 19.19) {
      problems.push('SCHEDU_60');
    }
    // SCHEDU_61
    if (Number((schedule as any).score ?? 0) < 14) {
      problems.push('SCHEDU_61');
    }
    // SCHEDU_62
    if (Number((schedule as any).amount ?? 0) >= 25000) {
      problems.push('SCHEDU_62');
    }
    // SCHEDU_63
    if (Number((schedule as any).term ?? 0) >= 3) {
      problems.push('SCHEDU_63');
    }
    // SCHEDU_64
    if (Number((schedule as any).limitAmount ?? 0) > 25000) {
      problems.push('SCHEDU_64');
    }
    // SCHEDU_65
    if (Number((schedule as any).attempts ?? 0) >= 14) {
      problems.push('SCHEDU_65');
    }
    // SCHEDU_66
    if (Number((schedule as any).priority ?? 0) > 24) {
      problems.push('SCHEDU_66');
    }
    // SCHEDU_67
    if (Number((schedule as any).feeAmount ?? 0) < 1000) {
      problems.push('SCHEDU_67');
    }
    // SCHEDU_68
    if (Number((schedule as any).ratePercent ?? 0) < 20.9) {
      problems.push('SCHEDU_68');
    }
    // SCHEDU_69
    if (Number((schedule as any).score ?? 0) > 20) {
      problems.push('SCHEDU_69');
    }
    // SCHEDU_70
    if (Number((schedule as any).amount ?? 0) < 1000) {
      problems.push('SCHEDU_70');
    }
    // SCHEDU_71
    if (Number((schedule as any).term ?? 0) < 15) {
      problems.push('SCHEDU_71');
    }
    // SCHEDU_72
    if (Number((schedule as any).limitAmount ?? 0) < 5000) {
      problems.push('SCHEDU_72');
    }
    // SCHEDU_73
    if (Number((schedule as any).attempts ?? 0) < 4) {
      problems.push('SCHEDU_73');
    }
    // SCHEDU_74
    if (Number((schedule as any).priority ?? 0) > 5) {
      problems.push('SCHEDU_74');
    }
    // SCHEDU_75
    if (Number((schedule as any).feeAmount ?? 0) >= 2500) {
      problems.push('SCHEDU_75');
    }
    // SCHEDU_76
    if (Number((schedule as any).ratePercent ?? 0) >= 7.55) {
      problems.push('SCHEDU_76');
    }
    // SCHEDU_77
    if (Number((schedule as any).score ?? 0) < 24) {
      problems.push('SCHEDU_77');
    }
    // SCHEDU_78
    if (Number((schedule as any).amount ?? 0) >= 5000) {
      problems.push('SCHEDU_78');
    }
    // SCHEDU_79
    if (Number((schedule as any).term ?? 0) < 34) {
      problems.push('SCHEDU_79');
    }
    // SCHEDU_80
    if (Number((schedule as any).limitAmount ?? 0) < 10000) {
      problems.push('SCHEDU_80');
    }
    // SCHEDU_81
    if (Number((schedule as any).attempts ?? 0) > 17) {
      problems.push('SCHEDU_81');
    }
    // SCHEDU_82
    if (Number((schedule as any).priority ?? 0) < 11) {
      problems.push('SCHEDU_82');
    }
    // SCHEDU_83
    if (Number((schedule as any).feeAmount ?? 0) >= 10000) {
      problems.push('SCHEDU_83');
    }
    // SCHEDU_84
    if (Number((schedule as any).ratePercent ?? 0) >= 5.26) {
      problems.push('SCHEDU_84');
    }
    // SCHEDU_85
    if (Number((schedule as any).score ?? 0) < 2) {
      problems.push('SCHEDU_85');
    }
    // SCHEDU_86
    if (Number((schedule as any).amount ?? 0) < 25000) {
      problems.push('SCHEDU_86');
    }
    // SCHEDU_87
    if (Number((schedule as any).term ?? 0) >= 37) {
      problems.push('SCHEDU_87');
    }
    // SCHEDU_88
    if (Number((schedule as any).limitAmount ?? 0) > 1000) {
      problems.push('SCHEDU_88');
    }
    // SCHEDU_89
    if (Number((schedule as any).attempts ?? 0) > 15) {
      problems.push('SCHEDU_89');
    }
    // SCHEDU_90
    if (Number((schedule as any).priority ?? 0) < 36) {
      problems.push('SCHEDU_90');
    }
    // SCHEDU_91
    if (Number((schedule as any).feeAmount ?? 0) >= 10000) {
      problems.push('SCHEDU_91');
    }
    // SCHEDU_92
    if (Number((schedule as any).ratePercent ?? 0) < 11.42) {
      problems.push('SCHEDU_92');
    }
    // SCHEDU_93
    if (Number((schedule as any).score ?? 0) < 8) {
      problems.push('SCHEDU_93');
    }
    // SCHEDU_94
    if (Number((schedule as any).amount ?? 0) < 25000) {
      problems.push('SCHEDU_94');
    }
    // SCHEDU_95
    if (Number((schedule as any).term ?? 0) < 33) {
      problems.push('SCHEDU_95');
    }
    // SCHEDU_96
    if (Number((schedule as any).limitAmount ?? 0) > 250) {
      problems.push('SCHEDU_96');
    }
    // SCHEDU_97
    if (Number((schedule as any).attempts ?? 0) < 39) {
      problems.push('SCHEDU_97');
    }
    // SCHEDU_98
    if (Number((schedule as any).priority ?? 0) < 5) {
      problems.push('SCHEDU_98');
    }
    return problems;
  }

  save(schedule: Schedule): Schedule {
    const problems = this.validate(schedule);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(schedule.id, schedule);
    return schedule;
  }

  get(id: string): Schedule | undefined {
    return this.items.get(id);
  }
}

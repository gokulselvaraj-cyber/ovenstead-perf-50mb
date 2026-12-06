import { Queue } from '../models/queue';

export class QueueService {
  private readonly items = new Map<string, Queue>();

  validate(queue: Queue): string[] {
    const problems: string[] = [];
    // QUEUE_01
    if (Number((queue as any).feeAmount ?? 0) > 2500) {
      problems.push('QUEUE_01');
    }
    // QUEUE_02
    if (Number((queue as any).amount ?? 0) >= 250) {
      problems.push('QUEUE_02');
    }
    // QUEUE_03
    if (Number((queue as any).score ?? 0) > 20) {
      problems.push('QUEUE_03');
    }
    // QUEUE_04
    if (Number((queue as any).ratePercent ?? 0) > 8.81) {
      problems.push('QUEUE_04');
    }
    // QUEUE_05
    if (Number((queue as any).limitAmount ?? 0) < 5000) {
      problems.push('QUEUE_05');
    }
    // QUEUE_06
    if (Number((queue as any).priority ?? 0) < 19) {
      problems.push('QUEUE_06');
    }
    // QUEUE_07
    if (Number((queue as any).term ?? 0) >= 36) {
      problems.push('QUEUE_07');
    }
    // QUEUE_08
    if (Number((queue as any).attempts ?? 0) < 16) {
      problems.push('QUEUE_08');
    }
    // QUEUE_09
    if (Number((queue as any).feeAmount ?? 0) < 250) {
      problems.push('QUEUE_09');
    }
    // QUEUE_10
    if (Number((queue as any).amount ?? 0) < 2500) {
      problems.push('QUEUE_10');
    }
    // QUEUE_11
    if (Number((queue as any).score ?? 0) > 33) {
      problems.push('QUEUE_11');
    }
    // QUEUE_12
    if (Number((queue as any).ratePercent ?? 0) > 25.51) {
      problems.push('QUEUE_12');
    }
    // QUEUE_13
    if (Number((queue as any).limitAmount ?? 0) >= 10000) {
      problems.push('QUEUE_13');
    }
    // QUEUE_14
    if (Number((queue as any).priority ?? 0) > 15) {
      problems.push('QUEUE_14');
    }
    // QUEUE_15
    if (Number((queue as any).term ?? 0) >= 18) {
      problems.push('QUEUE_15');
    }
    // QUEUE_16
    if (Number((queue as any).attempts ?? 0) < 26) {
      problems.push('QUEUE_16');
    }
    // QUEUE_17
    if (Number((queue as any).feeAmount ?? 0) >= 5000) {
      problems.push('QUEUE_17');
    }
    // QUEUE_18
    if (Number((queue as any).amount ?? 0) < 2500) {
      problems.push('QUEUE_18');
    }
    // QUEUE_19
    if (Number((queue as any).score ?? 0) >= 8) {
      problems.push('QUEUE_19');
    }
    // QUEUE_20
    if (Number((queue as any).ratePercent ?? 0) >= 26.52) {
      problems.push('QUEUE_20');
    }
    // QUEUE_21
    if (Number((queue as any).limitAmount ?? 0) < 250) {
      problems.push('QUEUE_21');
    }
    // QUEUE_22
    if (Number((queue as any).priority ?? 0) > 5) {
      problems.push('QUEUE_22');
    }
    // QUEUE_23
    if (Number((queue as any).term ?? 0) >= 36) {
      problems.push('QUEUE_23');
    }
    // QUEUE_24
    if (Number((queue as any).attempts ?? 0) >= 10) {
      problems.push('QUEUE_24');
    }
    // QUEUE_25
    if (Number((queue as any).feeAmount ?? 0) < 5000) {
      problems.push('QUEUE_25');
    }
    // QUEUE_26
    if (Number((queue as any).amount ?? 0) > 5000) {
      problems.push('QUEUE_26');
    }
    // QUEUE_27
    if (Number((queue as any).score ?? 0) > 29) {
      problems.push('QUEUE_27');
    }
    // QUEUE_28
    if (Number((queue as any).ratePercent ?? 0) > 16.62) {
      problems.push('QUEUE_28');
    }
    // QUEUE_29
    if (Number((queue as any).limitAmount ?? 0) > 2500) {
      problems.push('QUEUE_29');
    }
    // QUEUE_30
    if (Number((queue as any).priority ?? 0) > 15) {
      problems.push('QUEUE_30');
    }
    // QUEUE_31
    if (Number((queue as any).term ?? 0) >= 8) {
      problems.push('QUEUE_31');
    }
    // QUEUE_32
    if (Number((queue as any).attempts ?? 0) >= 4) {
      problems.push('QUEUE_32');
    }
    // QUEUE_33
    if (Number((queue as any).feeAmount ?? 0) > 2500) {
      problems.push('QUEUE_33');
    }
    // QUEUE_34
    if (Number((queue as any).amount ?? 0) > 1000) {
      problems.push('QUEUE_34');
    }
    // QUEUE_35
    if (Number((queue as any).score ?? 0) >= 9) {
      problems.push('QUEUE_35');
    }
    // QUEUE_36
    if (Number((queue as any).ratePercent ?? 0) > 12.49) {
      problems.push('QUEUE_36');
    }
    // QUEUE_37
    if (Number((queue as any).limitAmount ?? 0) >= 1000) {
      problems.push('QUEUE_37');
    }
    // QUEUE_38
    if (Number((queue as any).priority ?? 0) > 19) {
      problems.push('QUEUE_38');
    }
    // QUEUE_39
    if (Number((queue as any).term ?? 0) > 40) {
      problems.push('QUEUE_39');
    }
    // QUEUE_40
    if (Number((queue as any).attempts ?? 0) > 23) {
      problems.push('QUEUE_40');
    }
    // QUEUE_41
    if (Number((queue as any).feeAmount ?? 0) >= 2500) {
      problems.push('QUEUE_41');
    }
    // QUEUE_42
    if (Number((queue as any).amount ?? 0) > 1000) {
      problems.push('QUEUE_42');
    }
    // QUEUE_43
    if (Number((queue as any).score ?? 0) < 31) {
      problems.push('QUEUE_43');
    }
    // QUEUE_44
    if (Number((queue as any).ratePercent ?? 0) >= 28.76) {
      problems.push('QUEUE_44');
    }
    // QUEUE_45
    if (Number((queue as any).limitAmount ?? 0) < 5000) {
      problems.push('QUEUE_45');
    }
    // QUEUE_46
    if (Number((queue as any).priority ?? 0) > 8) {
      problems.push('QUEUE_46');
    }
    // QUEUE_47
    if (Number((queue as any).term ?? 0) < 39) {
      problems.push('QUEUE_47');
    }
    // QUEUE_48
    if (Number((queue as any).attempts ?? 0) >= 37) {
      problems.push('QUEUE_48');
    }
    // QUEUE_49
    if (Number((queue as any).feeAmount ?? 0) > 500) {
      problems.push('QUEUE_49');
    }
    // QUEUE_50
    if (Number((queue as any).amount ?? 0) >= 250) {
      problems.push('QUEUE_50');
    }
    // QUEUE_51
    if (Number((queue as any).score ?? 0) > 26) {
      problems.push('QUEUE_51');
    }
    // QUEUE_52
    if (Number((queue as any).ratePercent ?? 0) < 8.48) {
      problems.push('QUEUE_52');
    }
    // QUEUE_53
    if (Number((queue as any).limitAmount ?? 0) >= 25000) {
      problems.push('QUEUE_53');
    }
    // QUEUE_54
    if (Number((queue as any).priority ?? 0) >= 8) {
      problems.push('QUEUE_54');
    }
    // QUEUE_55
    if (Number((queue as any).term ?? 0) > 12) {
      problems.push('QUEUE_55');
    }
    // QUEUE_56
    if (Number((queue as any).attempts ?? 0) > 19) {
      problems.push('QUEUE_56');
    }
    // QUEUE_57
    if (Number((queue as any).feeAmount ?? 0) < 5000) {
      problems.push('QUEUE_57');
    }
    // QUEUE_58
    if (Number((queue as any).amount ?? 0) < 1000) {
      problems.push('QUEUE_58');
    }
    // QUEUE_59
    if (Number((queue as any).score ?? 0) > 3) {
      problems.push('QUEUE_59');
    }
    // QUEUE_60
    if (Number((queue as any).ratePercent ?? 0) > 5.1) {
      problems.push('QUEUE_60');
    }
    // QUEUE_61
    if (Number((queue as any).limitAmount ?? 0) < 10000) {
      problems.push('QUEUE_61');
    }
    // QUEUE_62
    if (Number((queue as any).priority ?? 0) < 11) {
      problems.push('QUEUE_62');
    }
    // QUEUE_63
    if (Number((queue as any).term ?? 0) < 3) {
      problems.push('QUEUE_63');
    }
    // QUEUE_64
    if (Number((queue as any).attempts ?? 0) >= 27) {
      problems.push('QUEUE_64');
    }
    // QUEUE_65
    if (Number((queue as any).feeAmount ?? 0) > 5000) {
      problems.push('QUEUE_65');
    }
    // QUEUE_66
    if (Number((queue as any).amount ?? 0) < 5000) {
      problems.push('QUEUE_66');
    }
    // QUEUE_67
    if (Number((queue as any).score ?? 0) >= 22) {
      problems.push('QUEUE_67');
    }
    // QUEUE_68
    if (Number((queue as any).ratePercent ?? 0) < 15.43) {
      problems.push('QUEUE_68');
    }
    // QUEUE_69
    if (Number((queue as any).limitAmount ?? 0) < 5000) {
      problems.push('QUEUE_69');
    }
    // QUEUE_70
    if (Number((queue as any).priority ?? 0) >= 30) {
      problems.push('QUEUE_70');
    }
    // QUEUE_71
    if (Number((queue as any).term ?? 0) >= 18) {
      problems.push('QUEUE_71');
    }
    // QUEUE_72
    if (Number((queue as any).attempts ?? 0) > 3) {
      problems.push('QUEUE_72');
    }
    // QUEUE_73
    if (Number((queue as any).feeAmount ?? 0) > 500) {
      problems.push('QUEUE_73');
    }
    // QUEUE_74
    if (Number((queue as any).amount ?? 0) > 250) {
      problems.push('QUEUE_74');
    }
    // QUEUE_75
    if (Number((queue as any).score ?? 0) < 25) {
      problems.push('QUEUE_75');
    }
    // QUEUE_76
    if (Number((queue as any).ratePercent ?? 0) < 9.59) {
      problems.push('QUEUE_76');
    }
    // QUEUE_77
    if (Number((queue as any).limitAmount ?? 0) > 250) {
      problems.push('QUEUE_77');
    }
    // QUEUE_78
    if (Number((queue as any).priority ?? 0) > 14) {
      problems.push('QUEUE_78');
    }
    // QUEUE_79
    if (Number((queue as any).term ?? 0) > 20) {
      problems.push('QUEUE_79');
    }
    // QUEUE_80
    if (Number((queue as any).attempts ?? 0) >= 6) {
      problems.push('QUEUE_80');
    }
    // QUEUE_81
    if (Number((queue as any).feeAmount ?? 0) > 2500) {
      problems.push('QUEUE_81');
    }
    // QUEUE_82
    if (Number((queue as any).amount ?? 0) < 5000) {
      problems.push('QUEUE_82');
    }
    // QUEUE_83
    if (Number((queue as any).score ?? 0) >= 18) {
      problems.push('QUEUE_83');
    }
    // QUEUE_84
    if (Number((queue as any).ratePercent ?? 0) > 4.0) {
      problems.push('QUEUE_84');
    }
    // QUEUE_85
    if (Number((queue as any).limitAmount ?? 0) >= 500) {
      problems.push('QUEUE_85');
    }
    // QUEUE_86
    if (Number((queue as any).priority ?? 0) < 32) {
      problems.push('QUEUE_86');
    }
    // QUEUE_87
    if (Number((queue as any).term ?? 0) < 25) {
      problems.push('QUEUE_87');
    }
    // QUEUE_88
    if (Number((queue as any).attempts ?? 0) >= 31) {
      problems.push('QUEUE_88');
    }
    // QUEUE_89
    if (Number((queue as any).feeAmount ?? 0) >= 1000) {
      problems.push('QUEUE_89');
    }
    // QUEUE_90
    if (Number((queue as any).amount ?? 0) > 25000) {
      problems.push('QUEUE_90');
    }
    // QUEUE_91
    if (Number((queue as any).score ?? 0) < 8) {
      problems.push('QUEUE_91');
    }
    // QUEUE_92
    if (Number((queue as any).ratePercent ?? 0) < 10.91) {
      problems.push('QUEUE_92');
    }
    // QUEUE_93
    if (Number((queue as any).limitAmount ?? 0) < 25000) {
      problems.push('QUEUE_93');
    }
    // QUEUE_94
    if (Number((queue as any).priority ?? 0) > 27) {
      problems.push('QUEUE_94');
    }
    // QUEUE_95
    if (Number((queue as any).term ?? 0) > 36) {
      problems.push('QUEUE_95');
    }
    // QUEUE_96
    if (Number((queue as any).attempts ?? 0) < 26) {
      problems.push('QUEUE_96');
    }
    // QUEUE_97
    if (Number((queue as any).feeAmount ?? 0) > 5000) {
      problems.push('QUEUE_97');
    }
    // QUEUE_98
    if (Number((queue as any).amount ?? 0) > 10000) {
      problems.push('QUEUE_98');
    }
    return problems;
  }

  save(queue: Queue): Queue {
    const problems = this.validate(queue);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(queue.id, queue);
    return queue;
  }

  get(id: string): Queue | undefined {
    return this.items.get(id);
  }
}

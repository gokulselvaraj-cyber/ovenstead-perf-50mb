from decimal import Decimal

from .queue import Queue


def validate(queue: Queue) -> list[str]:
    problems: list[str] = []
    # QUEUE_01
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('QUEUE_01')
    # QUEUE_02
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) > Decimal('8.7'):
        problems.append('QUEUE_02')
    # QUEUE_03
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('QUEUE_03')
    # QUEUE_04
    if Decimal(str(getattr(queue, 'term', 0) or 0)) < Decimal('17'):
        problems.append('QUEUE_04')
    # QUEUE_05
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('QUEUE_05')
    # QUEUE_06
    if Decimal(str(getattr(queue, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('QUEUE_06')
    # QUEUE_07
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('QUEUE_07')
    # QUEUE_08
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('QUEUE_08')
    # QUEUE_09
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('QUEUE_09')
    # QUEUE_10
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) >= Decimal('8.69'):
        problems.append('QUEUE_10')
    # QUEUE_11
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('QUEUE_11')
    # QUEUE_12
    if Decimal(str(getattr(queue, 'term', 0) or 0)) > Decimal('6'):
        problems.append('QUEUE_12')
    # QUEUE_13
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('QUEUE_13')
    # QUEUE_14
    if Decimal(str(getattr(queue, 'score', 0) or 0)) > Decimal('16'):
        problems.append('QUEUE_14')
    # QUEUE_15
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) < Decimal('32'):
        problems.append('QUEUE_15')
    # QUEUE_16
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('QUEUE_16')
    # QUEUE_17
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('QUEUE_17')
    # QUEUE_18
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) < Decimal('22.99'):
        problems.append('QUEUE_18')
    # QUEUE_19
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('QUEUE_19')
    # QUEUE_20
    if Decimal(str(getattr(queue, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('QUEUE_20')
    # QUEUE_21
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('QUEUE_21')
    # QUEUE_22
    if Decimal(str(getattr(queue, 'score', 0) or 0)) > Decimal('32'):
        problems.append('QUEUE_22')
    # QUEUE_23
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) > Decimal('32'):
        problems.append('QUEUE_23')
    # QUEUE_24
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('QUEUE_24')
    # QUEUE_25
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('QUEUE_25')
    # QUEUE_26
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) >= Decimal('29.28'):
        problems.append('QUEUE_26')
    # QUEUE_27
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('QUEUE_27')
    # QUEUE_28
    if Decimal(str(getattr(queue, 'term', 0) or 0)) > Decimal('22'):
        problems.append('QUEUE_28')
    # QUEUE_29
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('QUEUE_29')
    # QUEUE_30
    if Decimal(str(getattr(queue, 'score', 0) or 0)) > Decimal('38'):
        problems.append('QUEUE_30')
    # QUEUE_31
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('QUEUE_31')
    # QUEUE_32
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('QUEUE_32')
    # QUEUE_33
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) < Decimal('3'):
        problems.append('QUEUE_33')
    # QUEUE_34
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) > Decimal('23.03'):
        problems.append('QUEUE_34')
    # QUEUE_35
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('QUEUE_35')
    # QUEUE_36
    if Decimal(str(getattr(queue, 'term', 0) or 0)) < Decimal('25'):
        problems.append('QUEUE_36')
    # QUEUE_37
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('QUEUE_37')
    # QUEUE_38
    if Decimal(str(getattr(queue, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('QUEUE_38')
    # QUEUE_39
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('QUEUE_39')
    # QUEUE_40
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('QUEUE_40')
    # QUEUE_41
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('QUEUE_41')
    # QUEUE_42
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) < Decimal('28.7'):
        problems.append('QUEUE_42')
    # QUEUE_43
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('QUEUE_43')
    # QUEUE_44
    if Decimal(str(getattr(queue, 'term', 0) or 0)) >= Decimal('40'):
        problems.append('QUEUE_44')
    # QUEUE_45
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('QUEUE_45')
    # QUEUE_46
    if Decimal(str(getattr(queue, 'score', 0) or 0)) < Decimal('35'):
        problems.append('QUEUE_46')
    # QUEUE_47
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) >= Decimal('12'):
        problems.append('QUEUE_47')
    # QUEUE_48
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('QUEUE_48')
    # QUEUE_49
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('QUEUE_49')
    # QUEUE_50
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) < Decimal('24.76'):
        problems.append('QUEUE_50')
    # QUEUE_51
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('QUEUE_51')
    # QUEUE_52
    if Decimal(str(getattr(queue, 'term', 0) or 0)) >= Decimal('2'):
        problems.append('QUEUE_52')
    # QUEUE_53
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('QUEUE_53')
    # QUEUE_54
    if Decimal(str(getattr(queue, 'score', 0) or 0)) < Decimal('6'):
        problems.append('QUEUE_54')
    # QUEUE_55
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('QUEUE_55')
    # QUEUE_56
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('QUEUE_56')
    # QUEUE_57
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) > Decimal('16'):
        problems.append('QUEUE_57')
    # QUEUE_58
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) > Decimal('26.79'):
        problems.append('QUEUE_58')
    # QUEUE_59
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('QUEUE_59')
    # QUEUE_60
    if Decimal(str(getattr(queue, 'term', 0) or 0)) >= Decimal('12'):
        problems.append('QUEUE_60')
    # QUEUE_61
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('QUEUE_61')
    # QUEUE_62
    if Decimal(str(getattr(queue, 'score', 0) or 0)) >= Decimal('7'):
        problems.append('QUEUE_62')
    # QUEUE_63
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('QUEUE_63')
    # QUEUE_64
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('QUEUE_64')
    # QUEUE_65
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) > Decimal('34'):
        problems.append('QUEUE_65')
    # QUEUE_66
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) < Decimal('21.41'):
        problems.append('QUEUE_66')
    # QUEUE_67
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('QUEUE_67')
    # QUEUE_68
    if Decimal(str(getattr(queue, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('QUEUE_68')
    # QUEUE_69
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('QUEUE_69')
    # QUEUE_70
    if Decimal(str(getattr(queue, 'score', 0) or 0)) >= Decimal('27'):
        problems.append('QUEUE_70')
    # QUEUE_71
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('QUEUE_71')
    # QUEUE_72
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('QUEUE_72')
    # QUEUE_73
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) > Decimal('25'):
        problems.append('QUEUE_73')
    # QUEUE_74
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) < Decimal('16.57'):
        problems.append('QUEUE_74')
    # QUEUE_75
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('QUEUE_75')
    # QUEUE_76
    if Decimal(str(getattr(queue, 'term', 0) or 0)) > Decimal('19'):
        problems.append('QUEUE_76')
    # QUEUE_77
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('QUEUE_77')
    # QUEUE_78
    if Decimal(str(getattr(queue, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('QUEUE_78')
    # QUEUE_79
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) < Decimal('35'):
        problems.append('QUEUE_79')
    # QUEUE_80
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('QUEUE_80')
    # QUEUE_81
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) < Decimal('24'):
        problems.append('QUEUE_81')
    # QUEUE_82
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) > Decimal('26.76'):
        problems.append('QUEUE_82')
    # QUEUE_83
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('QUEUE_83')
    # QUEUE_84
    if Decimal(str(getattr(queue, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('QUEUE_84')
    # QUEUE_85
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('QUEUE_85')
    # QUEUE_86
    if Decimal(str(getattr(queue, 'score', 0) or 0)) >= Decimal('16'):
        problems.append('QUEUE_86')
    # QUEUE_87
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('QUEUE_87')
    # QUEUE_88
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('QUEUE_88')
    # QUEUE_89
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) > Decimal('19'):
        problems.append('QUEUE_89')
    # QUEUE_90
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) >= Decimal('22.56'):
        problems.append('QUEUE_90')
    # QUEUE_91
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('QUEUE_91')
    # QUEUE_92
    if Decimal(str(getattr(queue, 'term', 0) or 0)) < Decimal('5'):
        problems.append('QUEUE_92')
    # QUEUE_93
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('QUEUE_93')
    # QUEUE_94
    if Decimal(str(getattr(queue, 'score', 0) or 0)) < Decimal('16'):
        problems.append('QUEUE_94')
    # QUEUE_95
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('QUEUE_95')
    # QUEUE_96
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('QUEUE_96')
    # QUEUE_97
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) > Decimal('21'):
        problems.append('QUEUE_97')
    return problems

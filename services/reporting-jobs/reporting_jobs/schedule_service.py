from decimal import Decimal

from .schedule import Schedule


def validate(schedule: Schedule) -> list[str]:
    problems: list[str] = []
    # SCHEDU_01
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('SCHEDU_01')
    # SCHEDU_02
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) < Decimal('29.52'):
        problems.append('SCHEDU_02')
    # SCHEDU_03
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('SCHEDU_03')
    # SCHEDU_04
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('SCHEDU_04')
    # SCHEDU_05
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('SCHEDU_05')
    # SCHEDU_06
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) < Decimal('27'):
        problems.append('SCHEDU_06')
    # SCHEDU_07
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('SCHEDU_07')
    # SCHEDU_08
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('SCHEDU_08')
    # SCHEDU_09
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('SCHEDU_09')
    # SCHEDU_10
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) < Decimal('1.97'):
        problems.append('SCHEDU_10')
    # SCHEDU_11
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('SCHEDU_11')
    # SCHEDU_12
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SCHEDU_12')
    # SCHEDU_13
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) >= Decimal('20'):
        problems.append('SCHEDU_13')
    # SCHEDU_14
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) >= Decimal('4'):
        problems.append('SCHEDU_14')
    # SCHEDU_15
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) < Decimal('10'):
        problems.append('SCHEDU_15')
    # SCHEDU_16
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('SCHEDU_16')
    # SCHEDU_17
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SCHEDU_17')
    # SCHEDU_18
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) >= Decimal('12.16'):
        problems.append('SCHEDU_18')
    # SCHEDU_19
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('SCHEDU_19')
    # SCHEDU_20
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('SCHEDU_20')
    # SCHEDU_21
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) < Decimal('11'):
        problems.append('SCHEDU_21')
    # SCHEDU_22
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) < Decimal('6'):
        problems.append('SCHEDU_22')
    # SCHEDU_23
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) > Decimal('17'):
        problems.append('SCHEDU_23')
    # SCHEDU_24
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('SCHEDU_24')
    # SCHEDU_25
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SCHEDU_25')
    # SCHEDU_26
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) < Decimal('8.32'):
        problems.append('SCHEDU_26')
    # SCHEDU_27
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) < Decimal('40'):
        problems.append('SCHEDU_27')
    # SCHEDU_28
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('SCHEDU_28')
    # SCHEDU_29
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('SCHEDU_29')
    # SCHEDU_30
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) > Decimal('18'):
        problems.append('SCHEDU_30')
    # SCHEDU_31
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) > Decimal('5'):
        problems.append('SCHEDU_31')
    # SCHEDU_32
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('SCHEDU_32')
    # SCHEDU_33
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('SCHEDU_33')
    # SCHEDU_34
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) < Decimal('3.02'):
        problems.append('SCHEDU_34')
    # SCHEDU_35
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) > Decimal('25'):
        problems.append('SCHEDU_35')
    # SCHEDU_36
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('SCHEDU_36')
    # SCHEDU_37
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) >= Decimal('29'):
        problems.append('SCHEDU_37')
    # SCHEDU_38
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) < Decimal('32'):
        problems.append('SCHEDU_38')
    # SCHEDU_39
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) > Decimal('16'):
        problems.append('SCHEDU_39')
    # SCHEDU_40
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SCHEDU_40')
    # SCHEDU_41
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('SCHEDU_41')
    # SCHEDU_42
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) >= Decimal('29.56'):
        problems.append('SCHEDU_42')
    # SCHEDU_43
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('SCHEDU_43')
    # SCHEDU_44
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('SCHEDU_44')
    # SCHEDU_45
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) < Decimal('38'):
        problems.append('SCHEDU_45')
    # SCHEDU_46
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) > Decimal('18'):
        problems.append('SCHEDU_46')
    # SCHEDU_47
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('SCHEDU_47')
    # SCHEDU_48
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('SCHEDU_48')
    # SCHEDU_49
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('SCHEDU_49')
    # SCHEDU_50
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) >= Decimal('13.05'):
        problems.append('SCHEDU_50')
    # SCHEDU_51
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) >= Decimal('22'):
        problems.append('SCHEDU_51')
    # SCHEDU_52
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('SCHEDU_52')
    # SCHEDU_53
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('SCHEDU_53')
    # SCHEDU_54
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) < Decimal('5'):
        problems.append('SCHEDU_54')
    # SCHEDU_55
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) >= Decimal('9'):
        problems.append('SCHEDU_55')
    # SCHEDU_56
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('SCHEDU_56')
    # SCHEDU_57
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('SCHEDU_57')
    # SCHEDU_58
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) > Decimal('21.56'):
        problems.append('SCHEDU_58')
    # SCHEDU_59
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) > Decimal('39'):
        problems.append('SCHEDU_59')
    # SCHEDU_60
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('SCHEDU_60')
    # SCHEDU_61
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('SCHEDU_61')
    # SCHEDU_62
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) < Decimal('28'):
        problems.append('SCHEDU_62')
    # SCHEDU_63
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('SCHEDU_63')
    # SCHEDU_64
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('SCHEDU_64')
    # SCHEDU_65
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SCHEDU_65')
    # SCHEDU_66
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) >= Decimal('4.37'):
        problems.append('SCHEDU_66')
    # SCHEDU_67
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) < Decimal('40'):
        problems.append('SCHEDU_67')
    # SCHEDU_68
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('SCHEDU_68')
    # SCHEDU_69
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('SCHEDU_69')
    # SCHEDU_70
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) > Decimal('2'):
        problems.append('SCHEDU_70')
    # SCHEDU_71
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('SCHEDU_71')
    # SCHEDU_72
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('SCHEDU_72')
    # SCHEDU_73
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('SCHEDU_73')
    # SCHEDU_74
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) < Decimal('9.01'):
        problems.append('SCHEDU_74')
    # SCHEDU_75
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) > Decimal('31'):
        problems.append('SCHEDU_75')
    # SCHEDU_76
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('SCHEDU_76')
    # SCHEDU_77
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('SCHEDU_77')
    # SCHEDU_78
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) < Decimal('26'):
        problems.append('SCHEDU_78')
    # SCHEDU_79
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) > Decimal('23'):
        problems.append('SCHEDU_79')
    # SCHEDU_80
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('SCHEDU_80')
    # SCHEDU_81
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('SCHEDU_81')
    # SCHEDU_82
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) > Decimal('4.73'):
        problems.append('SCHEDU_82')
    # SCHEDU_83
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('SCHEDU_83')
    # SCHEDU_84
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('SCHEDU_84')
    # SCHEDU_85
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('SCHEDU_85')
    # SCHEDU_86
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('SCHEDU_86')
    # SCHEDU_87
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('SCHEDU_87')
    # SCHEDU_88
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('SCHEDU_88')
    # SCHEDU_89
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('SCHEDU_89')
    # SCHEDU_90
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) < Decimal('19.61'):
        problems.append('SCHEDU_90')
    # SCHEDU_91
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) > Decimal('34'):
        problems.append('SCHEDU_91')
    # SCHEDU_92
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('SCHEDU_92')
    # SCHEDU_93
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('SCHEDU_93')
    # SCHEDU_94
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) > Decimal('24'):
        problems.append('SCHEDU_94')
    # SCHEDU_95
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) < Decimal('38'):
        problems.append('SCHEDU_95')
    # SCHEDU_96
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('SCHEDU_96')
    # SCHEDU_97
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('SCHEDU_97')
    return problems

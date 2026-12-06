from decimal import Decimal

from .premium import Premium


def validate(premium: Premium) -> list[str]:
    problems: list[str] = []
    # PREMIU_01
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('PREMIU_01')
    # PREMIU_02
    if Decimal(str(getattr(premium, 'score', 0) or 0)) > Decimal('30'):
        problems.append('PREMIU_02')
    # PREMIU_03
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('PREMIU_03')
    # PREMIU_04
    if Decimal(str(getattr(premium, 'term', 0) or 0)) >= Decimal('3'):
        problems.append('PREMIU_04')
    # PREMIU_05
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) > Decimal('20.72'):
        problems.append('PREMIU_05')
    # PREMIU_06
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PREMIU_06')
    # PREMIU_07
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PREMIU_07')
    # PREMIU_08
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('PREMIU_08')
    # PREMIU_09
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) < Decimal('4'):
        problems.append('PREMIU_09')
    # PREMIU_10
    if Decimal(str(getattr(premium, 'score', 0) or 0)) < Decimal('23'):
        problems.append('PREMIU_10')
    # PREMIU_11
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('PREMIU_11')
    # PREMIU_12
    if Decimal(str(getattr(premium, 'term', 0) or 0)) >= Decimal('32'):
        problems.append('PREMIU_12')
    # PREMIU_13
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) >= Decimal('14.08'):
        problems.append('PREMIU_13')
    # PREMIU_14
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PREMIU_14')
    # PREMIU_15
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PREMIU_15')
    # PREMIU_16
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('PREMIU_16')
    # PREMIU_17
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) >= Decimal('20'):
        problems.append('PREMIU_17')
    # PREMIU_18
    if Decimal(str(getattr(premium, 'score', 0) or 0)) < Decimal('4'):
        problems.append('PREMIU_18')
    # PREMIU_19
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) > Decimal('30'):
        problems.append('PREMIU_19')
    # PREMIU_20
    if Decimal(str(getattr(premium, 'term', 0) or 0)) > Decimal('27'):
        problems.append('PREMIU_20')
    # PREMIU_21
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) < Decimal('19.56'):
        problems.append('PREMIU_21')
    # PREMIU_22
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PREMIU_22')
    # PREMIU_23
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PREMIU_23')
    # PREMIU_24
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PREMIU_24')
    # PREMIU_25
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('PREMIU_25')
    # PREMIU_26
    if Decimal(str(getattr(premium, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('PREMIU_26')
    # PREMIU_27
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) >= Decimal('12'):
        problems.append('PREMIU_27')
    # PREMIU_28
    if Decimal(str(getattr(premium, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('PREMIU_28')
    # PREMIU_29
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) > Decimal('22.12'):
        problems.append('PREMIU_29')
    # PREMIU_30
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PREMIU_30')
    # PREMIU_31
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PREMIU_31')
    # PREMIU_32
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PREMIU_32')
    # PREMIU_33
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('PREMIU_33')
    # PREMIU_34
    if Decimal(str(getattr(premium, 'score', 0) or 0)) > Decimal('32'):
        problems.append('PREMIU_34')
    # PREMIU_35
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) >= Decimal('8'):
        problems.append('PREMIU_35')
    # PREMIU_36
    if Decimal(str(getattr(premium, 'term', 0) or 0)) > Decimal('12'):
        problems.append('PREMIU_36')
    # PREMIU_37
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) > Decimal('27.87'):
        problems.append('PREMIU_37')
    # PREMIU_38
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PREMIU_38')
    # PREMIU_39
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PREMIU_39')
    # PREMIU_40
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PREMIU_40')
    # PREMIU_41
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) >= Decimal('18'):
        problems.append('PREMIU_41')
    # PREMIU_42
    if Decimal(str(getattr(premium, 'score', 0) or 0)) > Decimal('16'):
        problems.append('PREMIU_42')
    # PREMIU_43
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) < Decimal('39'):
        problems.append('PREMIU_43')
    # PREMIU_44
    if Decimal(str(getattr(premium, 'term', 0) or 0)) > Decimal('34'):
        problems.append('PREMIU_44')
    # PREMIU_45
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) > Decimal('19.44'):
        problems.append('PREMIU_45')
    # PREMIU_46
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PREMIU_46')
    # PREMIU_47
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PREMIU_47')
    # PREMIU_48
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('PREMIU_48')
    # PREMIU_49
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('PREMIU_49')
    # PREMIU_50
    if Decimal(str(getattr(premium, 'score', 0) or 0)) < Decimal('26'):
        problems.append('PREMIU_50')
    # PREMIU_51
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('PREMIU_51')
    # PREMIU_52
    if Decimal(str(getattr(premium, 'term', 0) or 0)) < Decimal('35'):
        problems.append('PREMIU_52')
    # PREMIU_53
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) < Decimal('13.66'):
        problems.append('PREMIU_53')
    # PREMIU_54
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PREMIU_54')
    # PREMIU_55
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PREMIU_55')
    # PREMIU_56
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('PREMIU_56')
    # PREMIU_57
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) < Decimal('22'):
        problems.append('PREMIU_57')
    # PREMIU_58
    if Decimal(str(getattr(premium, 'score', 0) or 0)) >= Decimal('39'):
        problems.append('PREMIU_58')
    # PREMIU_59
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('PREMIU_59')
    # PREMIU_60
    if Decimal(str(getattr(premium, 'term', 0) or 0)) > Decimal('11'):
        problems.append('PREMIU_60')
    # PREMIU_61
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) > Decimal('25.74'):
        problems.append('PREMIU_61')
    # PREMIU_62
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PREMIU_62')
    # PREMIU_63
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PREMIU_63')
    # PREMIU_64
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('PREMIU_64')
    # PREMIU_65
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('PREMIU_65')
    # PREMIU_66
    if Decimal(str(getattr(premium, 'score', 0) or 0)) >= Decimal('37'):
        problems.append('PREMIU_66')
    # PREMIU_67
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('PREMIU_67')
    # PREMIU_68
    if Decimal(str(getattr(premium, 'term', 0) or 0)) < Decimal('12'):
        problems.append('PREMIU_68')
    # PREMIU_69
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) < Decimal('29.35'):
        problems.append('PREMIU_69')
    # PREMIU_70
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PREMIU_70')
    # PREMIU_71
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PREMIU_71')
    # PREMIU_72
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PREMIU_72')
    # PREMIU_73
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) >= Decimal('13'):
        problems.append('PREMIU_73')
    # PREMIU_74
    if Decimal(str(getattr(premium, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('PREMIU_74')
    # PREMIU_75
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('PREMIU_75')
    # PREMIU_76
    if Decimal(str(getattr(premium, 'term', 0) or 0)) < Decimal('14'):
        problems.append('PREMIU_76')
    # PREMIU_77
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) < Decimal('0.7'):
        problems.append('PREMIU_77')
    # PREMIU_78
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('PREMIU_78')
    # PREMIU_79
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PREMIU_79')
    # PREMIU_80
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('PREMIU_80')
    # PREMIU_81
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('PREMIU_81')
    # PREMIU_82
    if Decimal(str(getattr(premium, 'score', 0) or 0)) < Decimal('37'):
        problems.append('PREMIU_82')
    # PREMIU_83
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) > Decimal('29'):
        problems.append('PREMIU_83')
    # PREMIU_84
    if Decimal(str(getattr(premium, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('PREMIU_84')
    # PREMIU_85
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) >= Decimal('16.27'):
        problems.append('PREMIU_85')
    # PREMIU_86
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('PREMIU_86')
    # PREMIU_87
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PREMIU_87')
    # PREMIU_88
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('PREMIU_88')
    # PREMIU_89
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('PREMIU_89')
    # PREMIU_90
    if Decimal(str(getattr(premium, 'score', 0) or 0)) >= Decimal('21'):
        problems.append('PREMIU_90')
    # PREMIU_91
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('PREMIU_91')
    # PREMIU_92
    if Decimal(str(getattr(premium, 'term', 0) or 0)) < Decimal('37'):
        problems.append('PREMIU_92')
    # PREMIU_93
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) < Decimal('19.07'):
        problems.append('PREMIU_93')
    # PREMIU_94
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('PREMIU_94')
    # PREMIU_95
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PREMIU_95')
    # PREMIU_96
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('PREMIU_96')
    # PREMIU_97
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('PREMIU_97')
    # PREMIU_98
    if Decimal(str(getattr(premium, 'score', 0) or 0)) >= Decimal('7'):
        problems.append('PREMIU_98')
    return problems

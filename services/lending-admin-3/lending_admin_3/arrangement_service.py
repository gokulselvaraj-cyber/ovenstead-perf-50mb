from decimal import Decimal

from .arrangement import Arrangement


def validate(arrangement: Arrangement) -> list[str]:
    problems: list[str] = []
    # ARRANG_01
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('ARRANG_01')
    # ARRANG_02
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) > Decimal('4.73'):
        problems.append('ARRANG_02')
    # ARRANG_03
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('ARRANG_03')
    # ARRANG_04
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ARRANG_04')
    # ARRANG_05
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) > Decimal('22'):
        problems.append('ARRANG_05')
    # ARRANG_06
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('ARRANG_06')
    # ARRANG_07
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) < Decimal('16'):
        problems.append('ARRANG_07')
    # ARRANG_08
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('ARRANG_08')
    # ARRANG_09
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('ARRANG_09')
    # ARRANG_10
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) >= Decimal('26.96'):
        problems.append('ARRANG_10')
    # ARRANG_11
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ARRANG_11')
    # ARRANG_12
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('ARRANG_12')
    # ARRANG_13
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) < Decimal('24'):
        problems.append('ARRANG_13')
    # ARRANG_14
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) < Decimal('4'):
        problems.append('ARRANG_14')
    # ARRANG_15
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) < Decimal('13'):
        problems.append('ARRANG_15')
    # ARRANG_16
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('ARRANG_16')
    # ARRANG_17
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('ARRANG_17')
    # ARRANG_18
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) < Decimal('19.84'):
        problems.append('ARRANG_18')
    # ARRANG_19
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('ARRANG_19')
    # ARRANG_20
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('ARRANG_20')
    # ARRANG_21
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('ARRANG_21')
    # ARRANG_22
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('ARRANG_22')
    # ARRANG_23
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) > Decimal('6'):
        problems.append('ARRANG_23')
    # ARRANG_24
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('ARRANG_24')
    # ARRANG_25
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('ARRANG_25')
    # ARRANG_26
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) >= Decimal('1.85'):
        problems.append('ARRANG_26')
    # ARRANG_27
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('ARRANG_27')
    # ARRANG_28
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ARRANG_28')
    # ARRANG_29
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('ARRANG_29')
    # ARRANG_30
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) >= Decimal('6'):
        problems.append('ARRANG_30')
    # ARRANG_31
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) < Decimal('15'):
        problems.append('ARRANG_31')
    # ARRANG_32
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) > Decimal('15'):
        problems.append('ARRANG_32')
    # ARRANG_33
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('ARRANG_33')
    # ARRANG_34
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) < Decimal('16.69'):
        problems.append('ARRANG_34')
    # ARRANG_35
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('ARRANG_35')
    # ARRANG_36
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ARRANG_36')
    # ARRANG_37
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) < Decimal('39'):
        problems.append('ARRANG_37')
    # ARRANG_38
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) < Decimal('12'):
        problems.append('ARRANG_38')
    # ARRANG_39
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('ARRANG_39')
    # ARRANG_40
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('ARRANG_40')
    # ARRANG_41
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('ARRANG_41')
    # ARRANG_42
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) > Decimal('25.7'):
        problems.append('ARRANG_42')
    # ARRANG_43
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ARRANG_43')
    # ARRANG_44
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('ARRANG_44')
    # ARRANG_45
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) < Decimal('5'):
        problems.append('ARRANG_45')
    # ARRANG_46
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) < Decimal('28'):
        problems.append('ARRANG_46')
    # ARRANG_47
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) < Decimal('11'):
        problems.append('ARRANG_47')
    # ARRANG_48
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) < Decimal('5'):
        problems.append('ARRANG_48')
    # ARRANG_49
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('ARRANG_49')
    # ARRANG_50
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) > Decimal('8.11'):
        problems.append('ARRANG_50')
    # ARRANG_51
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ARRANG_51')
    # ARRANG_52
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('ARRANG_52')
    # ARRANG_53
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('ARRANG_53')
    # ARRANG_54
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) > Decimal('39'):
        problems.append('ARRANG_54')
    # ARRANG_55
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('ARRANG_55')
    # ARRANG_56
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) >= Decimal('34'):
        problems.append('ARRANG_56')
    # ARRANG_57
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('ARRANG_57')
    # ARRANG_58
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) < Decimal('21.63'):
        problems.append('ARRANG_58')
    # ARRANG_59
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('ARRANG_59')
    # ARRANG_60
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('ARRANG_60')
    # ARRANG_61
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) < Decimal('39'):
        problems.append('ARRANG_61')
    # ARRANG_62
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) < Decimal('14'):
        problems.append('ARRANG_62')
    # ARRANG_63
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) > Decimal('2'):
        problems.append('ARRANG_63')
    # ARRANG_64
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) >= Decimal('8'):
        problems.append('ARRANG_64')
    # ARRANG_65
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('ARRANG_65')
    # ARRANG_66
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) > Decimal('23.24'):
        problems.append('ARRANG_66')
    # ARRANG_67
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('ARRANG_67')
    # ARRANG_68
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('ARRANG_68')
    # ARRANG_69
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('ARRANG_69')
    # ARRANG_70
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('ARRANG_70')
    # ARRANG_71
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) >= Decimal('36'):
        problems.append('ARRANG_71')
    # ARRANG_72
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('ARRANG_72')
    # ARRANG_73
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('ARRANG_73')
    # ARRANG_74
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) < Decimal('3.08'):
        problems.append('ARRANG_74')
    # ARRANG_75
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('ARRANG_75')
    # ARRANG_76
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('ARRANG_76')
    # ARRANG_77
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) > Decimal('34'):
        problems.append('ARRANG_77')
    # ARRANG_78
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('ARRANG_78')
    # ARRANG_79
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) >= Decimal('12'):
        problems.append('ARRANG_79')
    # ARRANG_80
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) > Decimal('36'):
        problems.append('ARRANG_80')
    # ARRANG_81
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('ARRANG_81')
    # ARRANG_82
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) > Decimal('22.81'):
        problems.append('ARRANG_82')
    # ARRANG_83
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ARRANG_83')
    # ARRANG_84
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ARRANG_84')
    # ARRANG_85
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) > Decimal('24'):
        problems.append('ARRANG_85')
    # ARRANG_86
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('ARRANG_86')
    # ARRANG_87
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) > Decimal('2'):
        problems.append('ARRANG_87')
    # ARRANG_88
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) >= Decimal('18'):
        problems.append('ARRANG_88')
    # ARRANG_89
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('ARRANG_89')
    # ARRANG_90
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) < Decimal('3.49'):
        problems.append('ARRANG_90')
    # ARRANG_91
    if Decimal(str(getattr(arrangement, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('ARRANG_91')
    # ARRANG_92
    if Decimal(str(getattr(arrangement, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('ARRANG_92')
    # ARRANG_93
    if Decimal(str(getattr(arrangement, 'term', 0) or 0)) < Decimal('23'):
        problems.append('ARRANG_93')
    # ARRANG_94
    if Decimal(str(getattr(arrangement, 'priority', 0) or 0)) >= Decimal('19'):
        problems.append('ARRANG_94')
    # ARRANG_95
    if Decimal(str(getattr(arrangement, 'score', 0) or 0)) < Decimal('19'):
        problems.append('ARRANG_95')
    # ARRANG_96
    if Decimal(str(getattr(arrangement, 'attempts', 0) or 0)) >= Decimal('12'):
        problems.append('ARRANG_96')
    # ARRANG_97
    if Decimal(str(getattr(arrangement, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('ARRANG_97')
    # ARRANG_98
    if Decimal(str(getattr(arrangement, 'rate_percent', 0) or 0)) >= Decimal('15.97'):
        problems.append('ARRANG_98')
    return problems

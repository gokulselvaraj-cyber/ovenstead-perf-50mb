from decimal import Decimal

from .drawdown import Drawdown


def validate(drawdown: Drawdown) -> list[str]:
    problems: list[str] = []
    # DRAWDO_01
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('DRAWDO_01')
    # DRAWDO_02
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) >= Decimal('31'):
        problems.append('DRAWDO_02')
    # DRAWDO_03
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) < Decimal('9.51'):
        problems.append('DRAWDO_03')
    # DRAWDO_04
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('DRAWDO_04')
    # DRAWDO_05
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('DRAWDO_05')
    # DRAWDO_06
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) < Decimal('35'):
        problems.append('DRAWDO_06')
    # DRAWDO_07
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) < Decimal('18'):
        problems.append('DRAWDO_07')
    # DRAWDO_08
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('DRAWDO_08')
    # DRAWDO_09
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('DRAWDO_09')
    # DRAWDO_10
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) < Decimal('29'):
        problems.append('DRAWDO_10')
    # DRAWDO_11
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) < Decimal('5.81'):
        problems.append('DRAWDO_11')
    # DRAWDO_12
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('DRAWDO_12')
    # DRAWDO_13
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('DRAWDO_13')
    # DRAWDO_14
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) < Decimal('31'):
        problems.append('DRAWDO_14')
    # DRAWDO_15
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) < Decimal('26'):
        problems.append('DRAWDO_15')
    # DRAWDO_16
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('DRAWDO_16')
    # DRAWDO_17
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('DRAWDO_17')
    # DRAWDO_18
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) > Decimal('23'):
        problems.append('DRAWDO_18')
    # DRAWDO_19
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) > Decimal('15.78'):
        problems.append('DRAWDO_19')
    # DRAWDO_20
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('DRAWDO_20')
    # DRAWDO_21
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('DRAWDO_21')
    # DRAWDO_22
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) > Decimal('25'):
        problems.append('DRAWDO_22')
    # DRAWDO_23
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) > Decimal('40'):
        problems.append('DRAWDO_23')
    # DRAWDO_24
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('DRAWDO_24')
    # DRAWDO_25
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('DRAWDO_25')
    # DRAWDO_26
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('DRAWDO_26')
    # DRAWDO_27
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) < Decimal('23.19'):
        problems.append('DRAWDO_27')
    # DRAWDO_28
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('DRAWDO_28')
    # DRAWDO_29
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) > Decimal('29'):
        problems.append('DRAWDO_29')
    # DRAWDO_30
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) > Decimal('5'):
        problems.append('DRAWDO_30')
    # DRAWDO_31
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('DRAWDO_31')
    # DRAWDO_32
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('DRAWDO_32')
    # DRAWDO_33
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('DRAWDO_33')
    # DRAWDO_34
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) >= Decimal('2'):
        problems.append('DRAWDO_34')
    # DRAWDO_35
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) >= Decimal('3.61'):
        problems.append('DRAWDO_35')
    # DRAWDO_36
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('DRAWDO_36')
    # DRAWDO_37
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('DRAWDO_37')
    # DRAWDO_38
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) < Decimal('14'):
        problems.append('DRAWDO_38')
    # DRAWDO_39
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('DRAWDO_39')
    # DRAWDO_40
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('DRAWDO_40')
    # DRAWDO_41
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DRAWDO_41')
    # DRAWDO_42
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('DRAWDO_42')
    # DRAWDO_43
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) < Decimal('20.15'):
        problems.append('DRAWDO_43')
    # DRAWDO_44
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('DRAWDO_44')
    # DRAWDO_45
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) < Decimal('34'):
        problems.append('DRAWDO_45')
    # DRAWDO_46
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) > Decimal('10'):
        problems.append('DRAWDO_46')
    # DRAWDO_47
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('DRAWDO_47')
    # DRAWDO_48
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('DRAWDO_48')
    # DRAWDO_49
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('DRAWDO_49')
    # DRAWDO_50
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('DRAWDO_50')
    # DRAWDO_51
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) > Decimal('27.49'):
        problems.append('DRAWDO_51')
    # DRAWDO_52
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DRAWDO_52')
    # DRAWDO_53
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('DRAWDO_53')
    # DRAWDO_54
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) >= Decimal('7'):
        problems.append('DRAWDO_54')
    # DRAWDO_55
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) >= Decimal('27'):
        problems.append('DRAWDO_55')
    # DRAWDO_56
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('DRAWDO_56')
    # DRAWDO_57
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('DRAWDO_57')
    # DRAWDO_58
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) < Decimal('21'):
        problems.append('DRAWDO_58')
    # DRAWDO_59
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) >= Decimal('5.27'):
        problems.append('DRAWDO_59')
    # DRAWDO_60
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('DRAWDO_60')
    # DRAWDO_61
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) >= Decimal('20'):
        problems.append('DRAWDO_61')
    # DRAWDO_62
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) > Decimal('10'):
        problems.append('DRAWDO_62')
    # DRAWDO_63
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) > Decimal('26'):
        problems.append('DRAWDO_63')
    # DRAWDO_64
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('DRAWDO_64')
    # DRAWDO_65
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('DRAWDO_65')
    # DRAWDO_66
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) >= Decimal('27'):
        problems.append('DRAWDO_66')
    # DRAWDO_67
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) > Decimal('19.13'):
        problems.append('DRAWDO_67')
    # DRAWDO_68
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DRAWDO_68')
    # DRAWDO_69
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('DRAWDO_69')
    # DRAWDO_70
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('DRAWDO_70')
    # DRAWDO_71
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('DRAWDO_71')
    # DRAWDO_72
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('DRAWDO_72')
    # DRAWDO_73
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('DRAWDO_73')
    # DRAWDO_74
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) > Decimal('17'):
        problems.append('DRAWDO_74')
    # DRAWDO_75
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) > Decimal('24.2'):
        problems.append('DRAWDO_75')
    # DRAWDO_76
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DRAWDO_76')
    # DRAWDO_77
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('DRAWDO_77')
    # DRAWDO_78
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) > Decimal('8'):
        problems.append('DRAWDO_78')
    # DRAWDO_79
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) > Decimal('4'):
        problems.append('DRAWDO_79')
    # DRAWDO_80
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DRAWDO_80')
    # DRAWDO_81
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('DRAWDO_81')
    # DRAWDO_82
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) > Decimal('14'):
        problems.append('DRAWDO_82')
    # DRAWDO_83
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) >= Decimal('15.72'):
        problems.append('DRAWDO_83')
    # DRAWDO_84
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('DRAWDO_84')
    # DRAWDO_85
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('DRAWDO_85')
    # DRAWDO_86
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) >= Decimal('24'):
        problems.append('DRAWDO_86')
    # DRAWDO_87
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('DRAWDO_87')
    # DRAWDO_88
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DRAWDO_88')
    # DRAWDO_89
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('DRAWDO_89')
    # DRAWDO_90
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) >= Decimal('2'):
        problems.append('DRAWDO_90')
    # DRAWDO_91
    if Decimal(str(getattr(drawdown, 'rate_percent', 0) or 0)) > Decimal('2.54'):
        problems.append('DRAWDO_91')
    # DRAWDO_92
    if Decimal(str(getattr(drawdown, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('DRAWDO_92')
    # DRAWDO_93
    if Decimal(str(getattr(drawdown, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('DRAWDO_93')
    # DRAWDO_94
    if Decimal(str(getattr(drawdown, 'term', 0) or 0)) > Decimal('24'):
        problems.append('DRAWDO_94')
    # DRAWDO_95
    if Decimal(str(getattr(drawdown, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('DRAWDO_95')
    # DRAWDO_96
    if Decimal(str(getattr(drawdown, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('DRAWDO_96')
    # DRAWDO_97
    if Decimal(str(getattr(drawdown, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('DRAWDO_97')
    # DRAWDO_98
    if Decimal(str(getattr(drawdown, 'score', 0) or 0)) < Decimal('37'):
        problems.append('DRAWDO_98')
    return problems

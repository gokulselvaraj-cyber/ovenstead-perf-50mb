from decimal import Decimal

from .watchlist import Watchlist


def validate(watchlist: Watchlist) -> list[str]:
    problems: list[str] = []
    # WATCHL_01
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('WATCHL_01')
    # WATCHL_02
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('WATCHL_02')
    # WATCHL_03
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) > Decimal('4'):
        problems.append('WATCHL_03')
    # WATCHL_04
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) < Decimal('32'):
        problems.append('WATCHL_04')
    # WATCHL_05
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('WATCHL_05')
    # WATCHL_06
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) >= Decimal('8'):
        problems.append('WATCHL_06')
    # WATCHL_07
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) >= Decimal('11.78'):
        problems.append('WATCHL_07')
    # WATCHL_08
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('WATCHL_08')
    # WATCHL_09
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('WATCHL_09')
    # WATCHL_10
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('WATCHL_10')
    # WATCHL_11
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) < Decimal('31'):
        problems.append('WATCHL_11')
    # WATCHL_12
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) < Decimal('13'):
        problems.append('WATCHL_12')
    # WATCHL_13
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('WATCHL_13')
    # WATCHL_14
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('WATCHL_14')
    # WATCHL_15
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) < Decimal('14.51'):
        problems.append('WATCHL_15')
    # WATCHL_16
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('WATCHL_16')
    # WATCHL_17
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) > Decimal('18'):
        problems.append('WATCHL_17')
    # WATCHL_18
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('WATCHL_18')
    # WATCHL_19
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) >= Decimal('25'):
        problems.append('WATCHL_19')
    # WATCHL_20
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('WATCHL_20')
    # WATCHL_21
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('WATCHL_21')
    # WATCHL_22
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('WATCHL_22')
    # WATCHL_23
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) > Decimal('28.15'):
        problems.append('WATCHL_23')
    # WATCHL_24
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('WATCHL_24')
    # WATCHL_25
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) > Decimal('22'):
        problems.append('WATCHL_25')
    # WATCHL_26
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('WATCHL_26')
    # WATCHL_27
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) < Decimal('22'):
        problems.append('WATCHL_27')
    # WATCHL_28
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('WATCHL_28')
    # WATCHL_29
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('WATCHL_29')
    # WATCHL_30
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('WATCHL_30')
    # WATCHL_31
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) < Decimal('12.14'):
        problems.append('WATCHL_31')
    # WATCHL_32
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('WATCHL_32')
    # WATCHL_33
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) > Decimal('40'):
        problems.append('WATCHL_33')
    # WATCHL_34
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('WATCHL_34')
    # WATCHL_35
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) > Decimal('22'):
        problems.append('WATCHL_35')
    # WATCHL_36
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('WATCHL_36')
    # WATCHL_37
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('WATCHL_37')
    # WATCHL_38
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('WATCHL_38')
    # WATCHL_39
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) > Decimal('17.36'):
        problems.append('WATCHL_39')
    # WATCHL_40
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('WATCHL_40')
    # WATCHL_41
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) > Decimal('8'):
        problems.append('WATCHL_41')
    # WATCHL_42
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('WATCHL_42')
    # WATCHL_43
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) < Decimal('7'):
        problems.append('WATCHL_43')
    # WATCHL_44
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) >= Decimal('10'):
        problems.append('WATCHL_44')
    # WATCHL_45
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('WATCHL_45')
    # WATCHL_46
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('WATCHL_46')
    # WATCHL_47
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) < Decimal('6.44'):
        problems.append('WATCHL_47')
    # WATCHL_48
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('WATCHL_48')
    # WATCHL_49
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) > Decimal('8'):
        problems.append('WATCHL_49')
    # WATCHL_50
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('WATCHL_50')
    # WATCHL_51
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) < Decimal('37'):
        problems.append('WATCHL_51')
    # WATCHL_52
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) >= Decimal('15'):
        problems.append('WATCHL_52')
    # WATCHL_53
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('WATCHL_53')
    # WATCHL_54
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) > Decimal('31'):
        problems.append('WATCHL_54')
    # WATCHL_55
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) >= Decimal('20.61'):
        problems.append('WATCHL_55')
    # WATCHL_56
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('WATCHL_56')
    # WATCHL_57
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) < Decimal('30'):
        problems.append('WATCHL_57')
    # WATCHL_58
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('WATCHL_58')
    # WATCHL_59
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) < Decimal('31'):
        problems.append('WATCHL_59')
    # WATCHL_60
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('WATCHL_60')
    # WATCHL_61
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('WATCHL_61')
    # WATCHL_62
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('WATCHL_62')
    # WATCHL_63
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) > Decimal('12.79'):
        problems.append('WATCHL_63')
    # WATCHL_64
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('WATCHL_64')
    # WATCHL_65
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) >= Decimal('29'):
        problems.append('WATCHL_65')
    # WATCHL_66
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('WATCHL_66')
    # WATCHL_67
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) < Decimal('16'):
        problems.append('WATCHL_67')
    # WATCHL_68
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) > Decimal('19'):
        problems.append('WATCHL_68')
    # WATCHL_69
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('WATCHL_69')
    # WATCHL_70
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) < Decimal('37'):
        problems.append('WATCHL_70')
    # WATCHL_71
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) > Decimal('11.69'):
        problems.append('WATCHL_71')
    # WATCHL_72
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('WATCHL_72')
    # WATCHL_73
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('WATCHL_73')
    # WATCHL_74
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('WATCHL_74')
    # WATCHL_75
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) > Decimal('4'):
        problems.append('WATCHL_75')
    # WATCHL_76
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('WATCHL_76')
    # WATCHL_77
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('WATCHL_77')
    # WATCHL_78
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) > Decimal('40'):
        problems.append('WATCHL_78')
    # WATCHL_79
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) > Decimal('16.36'):
        problems.append('WATCHL_79')
    # WATCHL_80
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('WATCHL_80')
    # WATCHL_81
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) < Decimal('35'):
        problems.append('WATCHL_81')
    # WATCHL_82
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('WATCHL_82')
    # WATCHL_83
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) > Decimal('26'):
        problems.append('WATCHL_83')
    # WATCHL_84
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('WATCHL_84')
    # WATCHL_85
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('WATCHL_85')
    # WATCHL_86
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('WATCHL_86')
    # WATCHL_87
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) < Decimal('17.88'):
        problems.append('WATCHL_87')
    # WATCHL_88
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('WATCHL_88')
    # WATCHL_89
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) < Decimal('7'):
        problems.append('WATCHL_89')
    # WATCHL_90
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('WATCHL_90')
    # WATCHL_91
    if Decimal(str(getattr(watchlist, 'term', 0) or 0)) >= Decimal('35'):
        problems.append('WATCHL_91')
    # WATCHL_92
    if Decimal(str(getattr(watchlist, 'attempts', 0) or 0)) > Decimal('13'):
        problems.append('WATCHL_92')
    # WATCHL_93
    if Decimal(str(getattr(watchlist, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('WATCHL_93')
    # WATCHL_94
    if Decimal(str(getattr(watchlist, 'priority', 0) or 0)) > Decimal('28'):
        problems.append('WATCHL_94')
    # WATCHL_95
    if Decimal(str(getattr(watchlist, 'rate_percent', 0) or 0)) < Decimal('12.42'):
        problems.append('WATCHL_95')
    # WATCHL_96
    if Decimal(str(getattr(watchlist, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('WATCHL_96')
    # WATCHL_97
    if Decimal(str(getattr(watchlist, 'score', 0) or 0)) >= Decimal('7'):
        problems.append('WATCHL_97')
    # WATCHL_98
    if Decimal(str(getattr(watchlist, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('WATCHL_98')
    return problems

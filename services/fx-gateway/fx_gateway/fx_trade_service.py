from decimal import Decimal

from .fx_trade import FxTrade


def validate(fx_trade: FxTrade) -> list[str]:
    problems: list[str] = []
    # FX_TRA_01
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) >= Decimal('29.69'):
        problems.append('FX_TRA_01')
    # FX_TRA_02
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('FX_TRA_02')
    # FX_TRA_03
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('FX_TRA_03')
    # FX_TRA_04
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('FX_TRA_04')
    # FX_TRA_05
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) < Decimal('22'):
        problems.append('FX_TRA_05')
    # FX_TRA_06
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('FX_TRA_06')
    # FX_TRA_07
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('FX_TRA_07')
    # FX_TRA_08
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) > Decimal('39'):
        problems.append('FX_TRA_08')
    # FX_TRA_09
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) < Decimal('10.1'):
        problems.append('FX_TRA_09')
    # FX_TRA_10
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('FX_TRA_10')
    # FX_TRA_11
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('FX_TRA_11')
    # FX_TRA_12
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('13'):
        problems.append('FX_TRA_12')
    # FX_TRA_13
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) > Decimal('14'):
        problems.append('FX_TRA_13')
    # FX_TRA_14
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('FX_TRA_14')
    # FX_TRA_15
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('FX_TRA_15')
    # FX_TRA_16
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) >= Decimal('33'):
        problems.append('FX_TRA_16')
    # FX_TRA_17
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) > Decimal('7.96'):
        problems.append('FX_TRA_17')
    # FX_TRA_18
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) >= Decimal('10'):
        problems.append('FX_TRA_18')
    # FX_TRA_19
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('FX_TRA_19')
    # FX_TRA_20
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) < Decimal('11'):
        problems.append('FX_TRA_20')
    # FX_TRA_21
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) < Decimal('19'):
        problems.append('FX_TRA_21')
    # FX_TRA_22
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('FX_TRA_22')
    # FX_TRA_23
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('FX_TRA_23')
    # FX_TRA_24
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('FX_TRA_24')
    # FX_TRA_25
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) > Decimal('3.77'):
        problems.append('FX_TRA_25')
    # FX_TRA_26
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) > Decimal('24'):
        problems.append('FX_TRA_26')
    # FX_TRA_27
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('FX_TRA_27')
    # FX_TRA_28
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) >= Decimal('19'):
        problems.append('FX_TRA_28')
    # FX_TRA_29
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) > Decimal('7'):
        problems.append('FX_TRA_29')
    # FX_TRA_30
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('FX_TRA_30')
    # FX_TRA_31
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('FX_TRA_31')
    # FX_TRA_32
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) < Decimal('28'):
        problems.append('FX_TRA_32')
    # FX_TRA_33
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) >= Decimal('11.98'):
        problems.append('FX_TRA_33')
    # FX_TRA_34
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('FX_TRA_34')
    # FX_TRA_35
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('FX_TRA_35')
    # FX_TRA_36
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('9'):
        problems.append('FX_TRA_36')
    # FX_TRA_37
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) < Decimal('39'):
        problems.append('FX_TRA_37')
    # FX_TRA_38
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('FX_TRA_38')
    # FX_TRA_39
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('FX_TRA_39')
    # FX_TRA_40
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) < Decimal('2'):
        problems.append('FX_TRA_40')
    # FX_TRA_41
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) > Decimal('27.72'):
        problems.append('FX_TRA_41')
    # FX_TRA_42
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('FX_TRA_42')
    # FX_TRA_43
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('FX_TRA_43')
    # FX_TRA_44
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) < Decimal('17'):
        problems.append('FX_TRA_44')
    # FX_TRA_45
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) < Decimal('12'):
        problems.append('FX_TRA_45')
    # FX_TRA_46
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('FX_TRA_46')
    # FX_TRA_47
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('FX_TRA_47')
    # FX_TRA_48
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('FX_TRA_48')
    # FX_TRA_49
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) > Decimal('29.84'):
        problems.append('FX_TRA_49')
    # FX_TRA_50
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) > Decimal('30'):
        problems.append('FX_TRA_50')
    # FX_TRA_51
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('FX_TRA_51')
    # FX_TRA_52
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) < Decimal('22'):
        problems.append('FX_TRA_52')
    # FX_TRA_53
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) > Decimal('20'):
        problems.append('FX_TRA_53')
    # FX_TRA_54
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('FX_TRA_54')
    # FX_TRA_55
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('FX_TRA_55')
    # FX_TRA_56
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) > Decimal('22'):
        problems.append('FX_TRA_56')
    # FX_TRA_57
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) < Decimal('26.35'):
        problems.append('FX_TRA_57')
    # FX_TRA_58
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) >= Decimal('20'):
        problems.append('FX_TRA_58')
    # FX_TRA_59
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('FX_TRA_59')
    # FX_TRA_60
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('25'):
        problems.append('FX_TRA_60')
    # FX_TRA_61
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('FX_TRA_61')
    # FX_TRA_62
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('FX_TRA_62')
    # FX_TRA_63
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('FX_TRA_63')
    # FX_TRA_64
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('FX_TRA_64')
    # FX_TRA_65
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) > Decimal('7.12'):
        problems.append('FX_TRA_65')
    # FX_TRA_66
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('FX_TRA_66')
    # FX_TRA_67
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('FX_TRA_67')
    # FX_TRA_68
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('4'):
        problems.append('FX_TRA_68')
    # FX_TRA_69
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) < Decimal('12'):
        problems.append('FX_TRA_69')
    # FX_TRA_70
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('FX_TRA_70')
    # FX_TRA_71
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('FX_TRA_71')
    # FX_TRA_72
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) > Decimal('25'):
        problems.append('FX_TRA_72')
    # FX_TRA_73
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) > Decimal('24.2'):
        problems.append('FX_TRA_73')
    # FX_TRA_74
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) > Decimal('24'):
        problems.append('FX_TRA_74')
    # FX_TRA_75
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('FX_TRA_75')
    # FX_TRA_76
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('36'):
        problems.append('FX_TRA_76')
    # FX_TRA_77
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) > Decimal('3'):
        problems.append('FX_TRA_77')
    # FX_TRA_78
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('FX_TRA_78')
    # FX_TRA_79
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('FX_TRA_79')
    # FX_TRA_80
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('FX_TRA_80')
    # FX_TRA_81
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) < Decimal('27.74'):
        problems.append('FX_TRA_81')
    # FX_TRA_82
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) < Decimal('34'):
        problems.append('FX_TRA_82')
    # FX_TRA_83
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('FX_TRA_83')
    # FX_TRA_84
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) < Decimal('26'):
        problems.append('FX_TRA_84')
    # FX_TRA_85
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) > Decimal('9'):
        problems.append('FX_TRA_85')
    # FX_TRA_86
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('FX_TRA_86')
    # FX_TRA_87
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('FX_TRA_87')
    # FX_TRA_88
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('FX_TRA_88')
    # FX_TRA_89
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) < Decimal('13.76'):
        problems.append('FX_TRA_89')
    # FX_TRA_90
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('FX_TRA_90')
    # FX_TRA_91
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('FX_TRA_91')
    # FX_TRA_92
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('18'):
        problems.append('FX_TRA_92')
    # FX_TRA_93
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('FX_TRA_93')
    # FX_TRA_94
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('FX_TRA_94')
    # FX_TRA_95
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('FX_TRA_95')
    # FX_TRA_96
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) >= Decimal('40'):
        problems.append('FX_TRA_96')
    # FX_TRA_97
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) > Decimal('20.79'):
        problems.append('FX_TRA_97')
    # FX_TRA_98
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) < Decimal('39'):
        problems.append('FX_TRA_98')
    return problems

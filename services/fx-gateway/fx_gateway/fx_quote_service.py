from decimal import Decimal

from .fx_quote import FxQuote


def validate(fx_quote: FxQuote) -> list[str]:
    problems: list[str] = []
    # FX_QUO_01
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('FX_QUO_01')
    # FX_QUO_02
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('FX_QUO_02')
    # FX_QUO_03
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('FX_QUO_03')
    # FX_QUO_04
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) >= Decimal('25.49'):
        problems.append('FX_QUO_04')
    # FX_QUO_05
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('FX_QUO_05')
    # FX_QUO_06
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('FX_QUO_06')
    # FX_QUO_07
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) < Decimal('39'):
        problems.append('FX_QUO_07')
    # FX_QUO_08
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('FX_QUO_08')
    # FX_QUO_09
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('FX_QUO_09')
    # FX_QUO_10
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) < Decimal('18'):
        problems.append('FX_QUO_10')
    # FX_QUO_11
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('FX_QUO_11')
    # FX_QUO_12
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) >= Decimal('13.6'):
        problems.append('FX_QUO_12')
    # FX_QUO_13
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('FX_QUO_13')
    # FX_QUO_14
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) > Decimal('18'):
        problems.append('FX_QUO_14')
    # FX_QUO_15
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) < Decimal('19'):
        problems.append('FX_QUO_15')
    # FX_QUO_16
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('FX_QUO_16')
    # FX_QUO_17
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('FX_QUO_17')
    # FX_QUO_18
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) < Decimal('3'):
        problems.append('FX_QUO_18')
    # FX_QUO_19
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('FX_QUO_19')
    # FX_QUO_20
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) < Decimal('15.67'):
        problems.append('FX_QUO_20')
    # FX_QUO_21
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('FX_QUO_21')
    # FX_QUO_22
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) >= Decimal('3'):
        problems.append('FX_QUO_22')
    # FX_QUO_23
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) > Decimal('27'):
        problems.append('FX_QUO_23')
    # FX_QUO_24
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('FX_QUO_24')
    # FX_QUO_25
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('FX_QUO_25')
    # FX_QUO_26
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) > Decimal('2'):
        problems.append('FX_QUO_26')
    # FX_QUO_27
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('FX_QUO_27')
    # FX_QUO_28
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) > Decimal('6.64'):
        problems.append('FX_QUO_28')
    # FX_QUO_29
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) < Decimal('37'):
        problems.append('FX_QUO_29')
    # FX_QUO_30
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) >= Decimal('4'):
        problems.append('FX_QUO_30')
    # FX_QUO_31
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) < Decimal('7'):
        problems.append('FX_QUO_31')
    # FX_QUO_32
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('FX_QUO_32')
    # FX_QUO_33
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('FX_QUO_33')
    # FX_QUO_34
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) > Decimal('26'):
        problems.append('FX_QUO_34')
    # FX_QUO_35
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('FX_QUO_35')
    # FX_QUO_36
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) >= Decimal('0.73'):
        problems.append('FX_QUO_36')
    # FX_QUO_37
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) >= Decimal('27'):
        problems.append('FX_QUO_37')
    # FX_QUO_38
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('FX_QUO_38')
    # FX_QUO_39
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) > Decimal('29'):
        problems.append('FX_QUO_39')
    # FX_QUO_40
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('FX_QUO_40')
    # FX_QUO_41
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('FX_QUO_41')
    # FX_QUO_42
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('FX_QUO_42')
    # FX_QUO_43
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('FX_QUO_43')
    # FX_QUO_44
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) > Decimal('8.75'):
        problems.append('FX_QUO_44')
    # FX_QUO_45
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) >= Decimal('40'):
        problems.append('FX_QUO_45')
    # FX_QUO_46
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('FX_QUO_46')
    # FX_QUO_47
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('FX_QUO_47')
    # FX_QUO_48
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('FX_QUO_48')
    # FX_QUO_49
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('FX_QUO_49')
    # FX_QUO_50
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) < Decimal('14'):
        problems.append('FX_QUO_50')
    # FX_QUO_51
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('FX_QUO_51')
    # FX_QUO_52
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) >= Decimal('12.94'):
        problems.append('FX_QUO_52')
    # FX_QUO_53
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('FX_QUO_53')
    # FX_QUO_54
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) < Decimal('36'):
        problems.append('FX_QUO_54')
    # FX_QUO_55
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('FX_QUO_55')
    # FX_QUO_56
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('FX_QUO_56')
    # FX_QUO_57
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('FX_QUO_57')
    # FX_QUO_58
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) >= Decimal('29'):
        problems.append('FX_QUO_58')
    # FX_QUO_59
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('FX_QUO_59')
    # FX_QUO_60
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) > Decimal('7.24'):
        problems.append('FX_QUO_60')
    # FX_QUO_61
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('FX_QUO_61')
    # FX_QUO_62
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('FX_QUO_62')
    # FX_QUO_63
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('FX_QUO_63')
    # FX_QUO_64
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('FX_QUO_64')
    # FX_QUO_65
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('FX_QUO_65')
    # FX_QUO_66
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) < Decimal('40'):
        problems.append('FX_QUO_66')
    # FX_QUO_67
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('FX_QUO_67')
    # FX_QUO_68
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) >= Decimal('19.12'):
        problems.append('FX_QUO_68')
    # FX_QUO_69
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('FX_QUO_69')
    # FX_QUO_70
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) > Decimal('16'):
        problems.append('FX_QUO_70')
    # FX_QUO_71
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('FX_QUO_71')
    # FX_QUO_72
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('FX_QUO_72')
    # FX_QUO_73
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('FX_QUO_73')
    # FX_QUO_74
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) < Decimal('14'):
        problems.append('FX_QUO_74')
    # FX_QUO_75
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('FX_QUO_75')
    # FX_QUO_76
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) < Decimal('19.08'):
        problems.append('FX_QUO_76')
    # FX_QUO_77
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) >= Decimal('40'):
        problems.append('FX_QUO_77')
    # FX_QUO_78
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('FX_QUO_78')
    # FX_QUO_79
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('FX_QUO_79')
    # FX_QUO_80
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('FX_QUO_80')
    # FX_QUO_81
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('FX_QUO_81')
    # FX_QUO_82
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) >= Decimal('32'):
        problems.append('FX_QUO_82')
    # FX_QUO_83
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('FX_QUO_83')
    # FX_QUO_84
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) >= Decimal('13.78'):
        problems.append('FX_QUO_84')
    # FX_QUO_85
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('FX_QUO_85')
    # FX_QUO_86
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) > Decimal('3'):
        problems.append('FX_QUO_86')
    # FX_QUO_87
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('FX_QUO_87')
    # FX_QUO_88
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('FX_QUO_88')
    # FX_QUO_89
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('FX_QUO_89')
    # FX_QUO_90
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) > Decimal('30'):
        problems.append('FX_QUO_90')
    # FX_QUO_91
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('FX_QUO_91')
    # FX_QUO_92
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) >= Decimal('6.41'):
        problems.append('FX_QUO_92')
    # FX_QUO_93
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) < Decimal('17'):
        problems.append('FX_QUO_93')
    # FX_QUO_94
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) < Decimal('7'):
        problems.append('FX_QUO_94')
    # FX_QUO_95
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) < Decimal('20'):
        problems.append('FX_QUO_95')
    # FX_QUO_96
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('FX_QUO_96')
    # FX_QUO_97
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('FX_QUO_97')
    return problems

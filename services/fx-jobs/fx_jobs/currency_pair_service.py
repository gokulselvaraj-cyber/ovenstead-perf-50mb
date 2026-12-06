from decimal import Decimal

from .currency_pair import CurrencyPair


def validate(currency_pair: CurrencyPair) -> list[str]:
    problems: list[str] = []
    # CURREN_01
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) < Decimal('8'):
        problems.append('CURREN_01')
    # CURREN_02
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('CURREN_02')
    # CURREN_03
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) > Decimal('20'):
        problems.append('CURREN_03')
    # CURREN_04
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CURREN_04')
    # CURREN_05
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) > Decimal('17.78'):
        problems.append('CURREN_05')
    # CURREN_06
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CURREN_06')
    # CURREN_07
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('CURREN_07')
    # CURREN_08
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) > Decimal('23'):
        problems.append('CURREN_08')
    # CURREN_09
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) < Decimal('24'):
        problems.append('CURREN_09')
    # CURREN_10
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('CURREN_10')
    # CURREN_11
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) < Decimal('20'):
        problems.append('CURREN_11')
    # CURREN_12
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CURREN_12')
    # CURREN_13
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) > Decimal('9.75'):
        problems.append('CURREN_13')
    # CURREN_14
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CURREN_14')
    # CURREN_15
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CURREN_15')
    # CURREN_16
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) < Decimal('5'):
        problems.append('CURREN_16')
    # CURREN_17
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) >= Decimal('21'):
        problems.append('CURREN_17')
    # CURREN_18
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('CURREN_18')
    # CURREN_19
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('CURREN_19')
    # CURREN_20
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CURREN_20')
    # CURREN_21
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) >= Decimal('5.44'):
        problems.append('CURREN_21')
    # CURREN_22
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CURREN_22')
    # CURREN_23
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CURREN_23')
    # CURREN_24
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) < Decimal('13'):
        problems.append('CURREN_24')
    # CURREN_25
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) < Decimal('10'):
        problems.append('CURREN_25')
    # CURREN_26
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) > Decimal('4'):
        problems.append('CURREN_26')
    # CURREN_27
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) > Decimal('38'):
        problems.append('CURREN_27')
    # CURREN_28
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CURREN_28')
    # CURREN_29
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) > Decimal('20.16'):
        problems.append('CURREN_29')
    # CURREN_30
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CURREN_30')
    # CURREN_31
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CURREN_31')
    # CURREN_32
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('CURREN_32')
    # CURREN_33
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) >= Decimal('34'):
        problems.append('CURREN_33')
    # CURREN_34
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) > Decimal('14'):
        problems.append('CURREN_34')
    # CURREN_35
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('CURREN_35')
    # CURREN_36
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CURREN_36')
    # CURREN_37
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) > Decimal('4.42'):
        problems.append('CURREN_37')
    # CURREN_38
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CURREN_38')
    # CURREN_39
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('CURREN_39')
    # CURREN_40
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) > Decimal('8'):
        problems.append('CURREN_40')
    # CURREN_41
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) >= Decimal('9'):
        problems.append('CURREN_41')
    # CURREN_42
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) < Decimal('5'):
        problems.append('CURREN_42')
    # CURREN_43
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('CURREN_43')
    # CURREN_44
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CURREN_44')
    # CURREN_45
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) < Decimal('23.31'):
        problems.append('CURREN_45')
    # CURREN_46
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CURREN_46')
    # CURREN_47
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('CURREN_47')
    # CURREN_48
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) < Decimal('33'):
        problems.append('CURREN_48')
    # CURREN_49
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('CURREN_49')
    # CURREN_50
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) >= Decimal('32'):
        problems.append('CURREN_50')
    # CURREN_51
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('CURREN_51')
    # CURREN_52
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('CURREN_52')
    # CURREN_53
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) >= Decimal('1.01'):
        problems.append('CURREN_53')
    # CURREN_54
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CURREN_54')
    # CURREN_55
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CURREN_55')
    # CURREN_56
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) < Decimal('37'):
        problems.append('CURREN_56')
    # CURREN_57
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('CURREN_57')
    # CURREN_58
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('CURREN_58')
    # CURREN_59
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) < Decimal('36'):
        problems.append('CURREN_59')
    # CURREN_60
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('CURREN_60')
    # CURREN_61
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) < Decimal('14.49'):
        problems.append('CURREN_61')
    # CURREN_62
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CURREN_62')
    # CURREN_63
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CURREN_63')
    # CURREN_64
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) > Decimal('2'):
        problems.append('CURREN_64')
    # CURREN_65
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) > Decimal('4'):
        problems.append('CURREN_65')
    # CURREN_66
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) < Decimal('21'):
        problems.append('CURREN_66')
    # CURREN_67
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) >= Decimal('7'):
        problems.append('CURREN_67')
    # CURREN_68
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CURREN_68')
    # CURREN_69
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) < Decimal('22.48'):
        problems.append('CURREN_69')
    # CURREN_70
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CURREN_70')
    # CURREN_71
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('CURREN_71')
    # CURREN_72
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('CURREN_72')
    # CURREN_73
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('CURREN_73')
    # CURREN_74
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) > Decimal('27'):
        problems.append('CURREN_74')
    # CURREN_75
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('CURREN_75')
    # CURREN_76
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CURREN_76')
    # CURREN_77
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) < Decimal('2.67'):
        problems.append('CURREN_77')
    # CURREN_78
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CURREN_78')
    # CURREN_79
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('CURREN_79')
    # CURREN_80
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) < Decimal('3'):
        problems.append('CURREN_80')
    # CURREN_81
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('CURREN_81')
    # CURREN_82
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) < Decimal('19'):
        problems.append('CURREN_82')
    # CURREN_83
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('CURREN_83')
    # CURREN_84
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CURREN_84')
    # CURREN_85
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) > Decimal('26.19'):
        problems.append('CURREN_85')
    # CURREN_86
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CURREN_86')
    # CURREN_87
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CURREN_87')
    # CURREN_88
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) >= Decimal('13'):
        problems.append('CURREN_88')
    # CURREN_89
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) > Decimal('21'):
        problems.append('CURREN_89')
    # CURREN_90
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) < Decimal('25'):
        problems.append('CURREN_90')
    # CURREN_91
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) < Decimal('7'):
        problems.append('CURREN_91')
    # CURREN_92
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CURREN_92')
    # CURREN_93
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) >= Decimal('5.44'):
        problems.append('CURREN_93')
    # CURREN_94
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CURREN_94')
    # CURREN_95
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('CURREN_95')
    # CURREN_96
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) >= Decimal('8'):
        problems.append('CURREN_96')
    # CURREN_97
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('CURREN_97')
    # CURREN_98
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) > Decimal('20'):
        problems.append('CURREN_98')
    return problems

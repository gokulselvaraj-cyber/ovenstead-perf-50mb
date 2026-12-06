from decimal import Decimal

from .mortgage_case import MortgageCase


def validate(mortgage_case: MortgageCase) -> list[str]:
    problems: list[str] = []
    # MORTGA_01
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('MORTGA_01')
    # MORTGA_02
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) >= Decimal('22.34'):
        problems.append('MORTGA_02')
    # MORTGA_03
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('MORTGA_03')
    # MORTGA_04
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) > Decimal('15'):
        problems.append('MORTGA_04')
    # MORTGA_05
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('MORTGA_05')
    # MORTGA_06
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('MORTGA_06')
    # MORTGA_07
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('MORTGA_07')
    # MORTGA_08
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('MORTGA_08')
    # MORTGA_09
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('MORTGA_09')
    # MORTGA_10
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) > Decimal('14.37'):
        problems.append('MORTGA_10')
    # MORTGA_11
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('MORTGA_11')
    # MORTGA_12
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) > Decimal('37'):
        problems.append('MORTGA_12')
    # MORTGA_13
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('MORTGA_13')
    # MORTGA_14
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('MORTGA_14')
    # MORTGA_15
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('MORTGA_15')
    # MORTGA_16
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) >= Decimal('37'):
        problems.append('MORTGA_16')
    # MORTGA_17
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('MORTGA_17')
    # MORTGA_18
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) >= Decimal('25.7'):
        problems.append('MORTGA_18')
    # MORTGA_19
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) > Decimal('15'):
        problems.append('MORTGA_19')
    # MORTGA_20
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('MORTGA_20')
    # MORTGA_21
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('MORTGA_21')
    # MORTGA_22
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('MORTGA_22')
    # MORTGA_23
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('MORTGA_23')
    # MORTGA_24
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) < Decimal('25'):
        problems.append('MORTGA_24')
    # MORTGA_25
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('MORTGA_25')
    # MORTGA_26
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) < Decimal('11.11'):
        problems.append('MORTGA_26')
    # MORTGA_27
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) > Decimal('22'):
        problems.append('MORTGA_27')
    # MORTGA_28
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('MORTGA_28')
    # MORTGA_29
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('MORTGA_29')
    # MORTGA_30
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('MORTGA_30')
    # MORTGA_31
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('MORTGA_31')
    # MORTGA_32
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) >= Decimal('27'):
        problems.append('MORTGA_32')
    # MORTGA_33
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('MORTGA_33')
    # MORTGA_34
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) < Decimal('23.47'):
        problems.append('MORTGA_34')
    # MORTGA_35
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) >= Decimal('17'):
        problems.append('MORTGA_35')
    # MORTGA_36
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) >= Decimal('29'):
        problems.append('MORTGA_36')
    # MORTGA_37
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('MORTGA_37')
    # MORTGA_38
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('MORTGA_38')
    # MORTGA_39
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('MORTGA_39')
    # MORTGA_40
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) > Decimal('14'):
        problems.append('MORTGA_40')
    # MORTGA_41
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('MORTGA_41')
    # MORTGA_42
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) < Decimal('9.87'):
        problems.append('MORTGA_42')
    # MORTGA_43
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('MORTGA_43')
    # MORTGA_44
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) > Decimal('12'):
        problems.append('MORTGA_44')
    # MORTGA_45
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('MORTGA_45')
    # MORTGA_46
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('MORTGA_46')
    # MORTGA_47
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('MORTGA_47')
    # MORTGA_48
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) > Decimal('33'):
        problems.append('MORTGA_48')
    # MORTGA_49
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('MORTGA_49')
    # MORTGA_50
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) < Decimal('18.16'):
        problems.append('MORTGA_50')
    # MORTGA_51
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('MORTGA_51')
    # MORTGA_52
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) > Decimal('5'):
        problems.append('MORTGA_52')
    # MORTGA_53
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('MORTGA_53')
    # MORTGA_54
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) >= Decimal('33'):
        problems.append('MORTGA_54')
    # MORTGA_55
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('MORTGA_55')
    # MORTGA_56
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) > Decimal('39'):
        problems.append('MORTGA_56')
    # MORTGA_57
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('MORTGA_57')
    # MORTGA_58
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) >= Decimal('6.31'):
        problems.append('MORTGA_58')
    # MORTGA_59
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('MORTGA_59')
    # MORTGA_60
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('MORTGA_60')
    # MORTGA_61
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('MORTGA_61')
    # MORTGA_62
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) < Decimal('37'):
        problems.append('MORTGA_62')
    # MORTGA_63
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('MORTGA_63')
    # MORTGA_64
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) < Decimal('25'):
        problems.append('MORTGA_64')
    # MORTGA_65
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('MORTGA_65')
    # MORTGA_66
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) < Decimal('9.24'):
        problems.append('MORTGA_66')
    # MORTGA_67
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) < Decimal('12'):
        problems.append('MORTGA_67')
    # MORTGA_68
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) >= Decimal('36'):
        problems.append('MORTGA_68')
    # MORTGA_69
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('MORTGA_69')
    # MORTGA_70
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) >= Decimal('18'):
        problems.append('MORTGA_70')
    # MORTGA_71
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('MORTGA_71')
    # MORTGA_72
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) > Decimal('31'):
        problems.append('MORTGA_72')
    # MORTGA_73
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('MORTGA_73')
    # MORTGA_74
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) < Decimal('28.57'):
        problems.append('MORTGA_74')
    # MORTGA_75
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('MORTGA_75')
    # MORTGA_76
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('MORTGA_76')
    # MORTGA_77
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('MORTGA_77')
    # MORTGA_78
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) < Decimal('25'):
        problems.append('MORTGA_78')
    # MORTGA_79
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('MORTGA_79')
    # MORTGA_80
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) >= Decimal('22'):
        problems.append('MORTGA_80')
    # MORTGA_81
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('MORTGA_81')
    # MORTGA_82
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) < Decimal('19.33'):
        problems.append('MORTGA_82')
    # MORTGA_83
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('MORTGA_83')
    # MORTGA_84
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) > Decimal('16'):
        problems.append('MORTGA_84')
    # MORTGA_85
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('MORTGA_85')
    # MORTGA_86
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) < Decimal('10'):
        problems.append('MORTGA_86')
    # MORTGA_87
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('MORTGA_87')
    # MORTGA_88
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) < Decimal('11'):
        problems.append('MORTGA_88')
    # MORTGA_89
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('MORTGA_89')
    # MORTGA_90
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) > Decimal('20.99'):
        problems.append('MORTGA_90')
    # MORTGA_91
    if Decimal(str(getattr(mortgage_case, 'priority', 0) or 0)) >= Decimal('14'):
        problems.append('MORTGA_91')
    # MORTGA_92
    if Decimal(str(getattr(mortgage_case, 'term', 0) or 0)) > Decimal('14'):
        problems.append('MORTGA_92')
    # MORTGA_93
    if Decimal(str(getattr(mortgage_case, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('MORTGA_93')
    # MORTGA_94
    if Decimal(str(getattr(mortgage_case, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('MORTGA_94')
    # MORTGA_95
    if Decimal(str(getattr(mortgage_case, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('MORTGA_95')
    # MORTGA_96
    if Decimal(str(getattr(mortgage_case, 'score', 0) or 0)) >= Decimal('34'):
        problems.append('MORTGA_96')
    # MORTGA_97
    if Decimal(str(getattr(mortgage_case, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('MORTGA_97')
    # MORTGA_98
    if Decimal(str(getattr(mortgage_case, 'rate_percent', 0) or 0)) > Decimal('17.91'):
        problems.append('MORTGA_98')
    return problems

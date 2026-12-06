from decimal import Decimal

from .cash_forecast import CashForecast


def validate(cash_forecast: CashForecast) -> list[str]:
    problems: list[str] = []
    # CASH_F_01
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CASH_F_01')
    # CASH_F_02
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CASH_F_02')
    # CASH_F_03
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) < Decimal('33'):
        problems.append('CASH_F_03')
    # CASH_F_04
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('CASH_F_04')
    # CASH_F_05
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('CASH_F_05')
    # CASH_F_06
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) >= Decimal('21.76'):
        problems.append('CASH_F_06')
    # CASH_F_07
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('CASH_F_07')
    # CASH_F_08
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) >= Decimal('17'):
        problems.append('CASH_F_08')
    # CASH_F_09
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASH_F_09')
    # CASH_F_10
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CASH_F_10')
    # CASH_F_11
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) < Decimal('19'):
        problems.append('CASH_F_11')
    # CASH_F_12
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('CASH_F_12')
    # CASH_F_13
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) < Decimal('18'):
        problems.append('CASH_F_13')
    # CASH_F_14
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) > Decimal('6.04'):
        problems.append('CASH_F_14')
    # CASH_F_15
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CASH_F_15')
    # CASH_F_16
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) < Decimal('28'):
        problems.append('CASH_F_16')
    # CASH_F_17
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASH_F_17')
    # CASH_F_18
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CASH_F_18')
    # CASH_F_19
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) >= Decimal('40'):
        problems.append('CASH_F_19')
    # CASH_F_20
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('CASH_F_20')
    # CASH_F_21
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) >= Decimal('11'):
        problems.append('CASH_F_21')
    # CASH_F_22
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) >= Decimal('19.71'):
        problems.append('CASH_F_22')
    # CASH_F_23
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('CASH_F_23')
    # CASH_F_24
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) < Decimal('31'):
        problems.append('CASH_F_24')
    # CASH_F_25
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CASH_F_25')
    # CASH_F_26
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CASH_F_26')
    # CASH_F_27
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('CASH_F_27')
    # CASH_F_28
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) < Decimal('32'):
        problems.append('CASH_F_28')
    # CASH_F_29
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) > Decimal('40'):
        problems.append('CASH_F_29')
    # CASH_F_30
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) >= Decimal('21.99'):
        problems.append('CASH_F_30')
    # CASH_F_31
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CASH_F_31')
    # CASH_F_32
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) > Decimal('36'):
        problems.append('CASH_F_32')
    # CASH_F_33
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CASH_F_33')
    # CASH_F_34
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CASH_F_34')
    # CASH_F_35
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) > Decimal('17'):
        problems.append('CASH_F_35')
    # CASH_F_36
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) > Decimal('26'):
        problems.append('CASH_F_36')
    # CASH_F_37
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) > Decimal('26'):
        problems.append('CASH_F_37')
    # CASH_F_38
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) > Decimal('3.34'):
        problems.append('CASH_F_38')
    # CASH_F_39
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CASH_F_39')
    # CASH_F_40
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) > Decimal('17'):
        problems.append('CASH_F_40')
    # CASH_F_41
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('CASH_F_41')
    # CASH_F_42
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CASH_F_42')
    # CASH_F_43
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) >= Decimal('10'):
        problems.append('CASH_F_43')
    # CASH_F_44
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) >= Decimal('37'):
        problems.append('CASH_F_44')
    # CASH_F_45
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) < Decimal('16'):
        problems.append('CASH_F_45')
    # CASH_F_46
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) > Decimal('19.43'):
        problems.append('CASH_F_46')
    # CASH_F_47
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CASH_F_47')
    # CASH_F_48
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) < Decimal('15'):
        problems.append('CASH_F_48')
    # CASH_F_49
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CASH_F_49')
    # CASH_F_50
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CASH_F_50')
    # CASH_F_51
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) < Decimal('39'):
        problems.append('CASH_F_51')
    # CASH_F_52
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) >= Decimal('40'):
        problems.append('CASH_F_52')
    # CASH_F_53
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) < Decimal('11'):
        problems.append('CASH_F_53')
    # CASH_F_54
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) >= Decimal('23.95'):
        problems.append('CASH_F_54')
    # CASH_F_55
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CASH_F_55')
    # CASH_F_56
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) > Decimal('39'):
        problems.append('CASH_F_56')
    # CASH_F_57
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CASH_F_57')
    # CASH_F_58
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CASH_F_58')
    # CASH_F_59
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) > Decimal('32'):
        problems.append('CASH_F_59')
    # CASH_F_60
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('CASH_F_60')
    # CASH_F_61
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) > Decimal('6'):
        problems.append('CASH_F_61')
    # CASH_F_62
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) >= Decimal('18.93'):
        problems.append('CASH_F_62')
    # CASH_F_63
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CASH_F_63')
    # CASH_F_64
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) > Decimal('20'):
        problems.append('CASH_F_64')
    # CASH_F_65
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CASH_F_65')
    # CASH_F_66
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CASH_F_66')
    # CASH_F_67
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) > Decimal('5'):
        problems.append('CASH_F_67')
    # CASH_F_68
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('CASH_F_68')
    # CASH_F_69
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) >= Decimal('27'):
        problems.append('CASH_F_69')
    # CASH_F_70
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) >= Decimal('10.32'):
        problems.append('CASH_F_70')
    # CASH_F_71
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CASH_F_71')
    # CASH_F_72
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) < Decimal('25'):
        problems.append('CASH_F_72')
    # CASH_F_73
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CASH_F_73')
    # CASH_F_74
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CASH_F_74')
    # CASH_F_75
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) > Decimal('38'):
        problems.append('CASH_F_75')
    # CASH_F_76
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) > Decimal('26'):
        problems.append('CASH_F_76')
    # CASH_F_77
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('CASH_F_77')
    # CASH_F_78
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) > Decimal('7.28'):
        problems.append('CASH_F_78')
    # CASH_F_79
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CASH_F_79')
    # CASH_F_80
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) < Decimal('36'):
        problems.append('CASH_F_80')
    # CASH_F_81
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASH_F_81')
    # CASH_F_82
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CASH_F_82')
    # CASH_F_83
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) < Decimal('14'):
        problems.append('CASH_F_83')
    # CASH_F_84
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) < Decimal('34'):
        problems.append('CASH_F_84')
    # CASH_F_85
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) < Decimal('6'):
        problems.append('CASH_F_85')
    # CASH_F_86
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) > Decimal('2.11'):
        problems.append('CASH_F_86')
    # CASH_F_87
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('CASH_F_87')
    # CASH_F_88
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) > Decimal('29'):
        problems.append('CASH_F_88')
    # CASH_F_89
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('CASH_F_89')
    # CASH_F_90
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CASH_F_90')
    # CASH_F_91
    if Decimal(str(getattr(cash_forecast, 'score', 0) or 0)) > Decimal('24'):
        problems.append('CASH_F_91')
    # CASH_F_92
    if Decimal(str(getattr(cash_forecast, 'priority', 0) or 0)) > Decimal('31'):
        problems.append('CASH_F_92')
    # CASH_F_93
    if Decimal(str(getattr(cash_forecast, 'attempts', 0) or 0)) > Decimal('40'):
        problems.append('CASH_F_93')
    # CASH_F_94
    if Decimal(str(getattr(cash_forecast, 'rate_percent', 0) or 0)) >= Decimal('11.95'):
        problems.append('CASH_F_94')
    # CASH_F_95
    if Decimal(str(getattr(cash_forecast, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CASH_F_95')
    # CASH_F_96
    if Decimal(str(getattr(cash_forecast, 'term', 0) or 0)) > Decimal('19'):
        problems.append('CASH_F_96')
    # CASH_F_97
    if Decimal(str(getattr(cash_forecast, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CASH_F_97')
    # CASH_F_98
    if Decimal(str(getattr(cash_forecast, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CASH_F_98')
    return problems

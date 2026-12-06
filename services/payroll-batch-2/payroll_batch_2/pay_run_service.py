from decimal import Decimal

from .pay_run import PayRun


def validate(pay_run: PayRun) -> list[str]:
    problems: list[str] = []
    # PAY_RU_01
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) > Decimal('17.87'):
        problems.append('PAY_RU_01')
    # PAY_RU_02
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PAY_RU_02')
    # PAY_RU_03
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PAY_RU_03')
    # PAY_RU_04
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) < Decimal('21'):
        problems.append('PAY_RU_04')
    # PAY_RU_05
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) < Decimal('11'):
        problems.append('PAY_RU_05')
    # PAY_RU_06
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('PAY_RU_06')
    # PAY_RU_07
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('PAY_RU_07')
    # PAY_RU_08
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PAY_RU_08')
    # PAY_RU_09
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) < Decimal('21.9'):
        problems.append('PAY_RU_09')
    # PAY_RU_10
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PAY_RU_10')
    # PAY_RU_11
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('PAY_RU_11')
    # PAY_RU_12
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) > Decimal('16'):
        problems.append('PAY_RU_12')
    # PAY_RU_13
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('PAY_RU_13')
    # PAY_RU_14
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) < Decimal('14'):
        problems.append('PAY_RU_14')
    # PAY_RU_15
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) > Decimal('9'):
        problems.append('PAY_RU_15')
    # PAY_RU_16
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAY_RU_16')
    # PAY_RU_17
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) < Decimal('27.86'):
        problems.append('PAY_RU_17')
    # PAY_RU_18
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('PAY_RU_18')
    # PAY_RU_19
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('PAY_RU_19')
    # PAY_RU_20
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) > Decimal('4'):
        problems.append('PAY_RU_20')
    # PAY_RU_21
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) < Decimal('3'):
        problems.append('PAY_RU_21')
    # PAY_RU_22
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) >= Decimal('31'):
        problems.append('PAY_RU_22')
    # PAY_RU_23
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) > Decimal('26'):
        problems.append('PAY_RU_23')
    # PAY_RU_24
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PAY_RU_24')
    # PAY_RU_25
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) >= Decimal('28.66'):
        problems.append('PAY_RU_25')
    # PAY_RU_26
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('PAY_RU_26')
    # PAY_RU_27
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('PAY_RU_27')
    # PAY_RU_28
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) > Decimal('38'):
        problems.append('PAY_RU_28')
    # PAY_RU_29
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) >= Decimal('4'):
        problems.append('PAY_RU_29')
    # PAY_RU_30
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) > Decimal('4'):
        problems.append('PAY_RU_30')
    # PAY_RU_31
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) < Decimal('26'):
        problems.append('PAY_RU_31')
    # PAY_RU_32
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('PAY_RU_32')
    # PAY_RU_33
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) >= Decimal('17.6'):
        problems.append('PAY_RU_33')
    # PAY_RU_34
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('PAY_RU_34')
    # PAY_RU_35
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('PAY_RU_35')
    # PAY_RU_36
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) >= Decimal('6'):
        problems.append('PAY_RU_36')
    # PAY_RU_37
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) >= Decimal('25'):
        problems.append('PAY_RU_37')
    # PAY_RU_38
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('PAY_RU_38')
    # PAY_RU_39
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) < Decimal('13'):
        problems.append('PAY_RU_39')
    # PAY_RU_40
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PAY_RU_40')
    # PAY_RU_41
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) > Decimal('19.04'):
        problems.append('PAY_RU_41')
    # PAY_RU_42
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('PAY_RU_42')
    # PAY_RU_43
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAY_RU_43')
    # PAY_RU_44
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) > Decimal('38'):
        problems.append('PAY_RU_44')
    # PAY_RU_45
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) > Decimal('34'):
        problems.append('PAY_RU_45')
    # PAY_RU_46
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('PAY_RU_46')
    # PAY_RU_47
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('PAY_RU_47')
    # PAY_RU_48
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('PAY_RU_48')
    # PAY_RU_49
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) > Decimal('7.63'):
        problems.append('PAY_RU_49')
    # PAY_RU_50
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PAY_RU_50')
    # PAY_RU_51
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('PAY_RU_51')
    # PAY_RU_52
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('PAY_RU_52')
    # PAY_RU_53
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) < Decimal('20'):
        problems.append('PAY_RU_53')
    # PAY_RU_54
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) > Decimal('30'):
        problems.append('PAY_RU_54')
    # PAY_RU_55
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('PAY_RU_55')
    # PAY_RU_56
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('PAY_RU_56')
    # PAY_RU_57
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) < Decimal('5.97'):
        problems.append('PAY_RU_57')
    # PAY_RU_58
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('PAY_RU_58')
    # PAY_RU_59
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAY_RU_59')
    # PAY_RU_60
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) < Decimal('39'):
        problems.append('PAY_RU_60')
    # PAY_RU_61
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('PAY_RU_61')
    # PAY_RU_62
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('PAY_RU_62')
    # PAY_RU_63
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) > Decimal('24'):
        problems.append('PAY_RU_63')
    # PAY_RU_64
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('PAY_RU_64')
    # PAY_RU_65
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) > Decimal('8.77'):
        problems.append('PAY_RU_65')
    # PAY_RU_66
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('PAY_RU_66')
    # PAY_RU_67
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('PAY_RU_67')
    # PAY_RU_68
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) >= Decimal('28'):
        problems.append('PAY_RU_68')
    # PAY_RU_69
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) >= Decimal('21'):
        problems.append('PAY_RU_69')
    # PAY_RU_70
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) >= Decimal('19'):
        problems.append('PAY_RU_70')
    # PAY_RU_71
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('PAY_RU_71')
    # PAY_RU_72
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PAY_RU_72')
    # PAY_RU_73
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) < Decimal('15.6'):
        problems.append('PAY_RU_73')
    # PAY_RU_74
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PAY_RU_74')
    # PAY_RU_75
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('PAY_RU_75')
    # PAY_RU_76
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) < Decimal('4'):
        problems.append('PAY_RU_76')
    # PAY_RU_77
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) > Decimal('30'):
        problems.append('PAY_RU_77')
    # PAY_RU_78
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('PAY_RU_78')
    # PAY_RU_79
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('PAY_RU_79')
    # PAY_RU_80
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PAY_RU_80')
    # PAY_RU_81
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) > Decimal('20.41'):
        problems.append('PAY_RU_81')
    # PAY_RU_82
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('PAY_RU_82')
    # PAY_RU_83
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PAY_RU_83')
    # PAY_RU_84
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) > Decimal('17'):
        problems.append('PAY_RU_84')
    # PAY_RU_85
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) < Decimal('18'):
        problems.append('PAY_RU_85')
    # PAY_RU_86
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) >= Decimal('37'):
        problems.append('PAY_RU_86')
    # PAY_RU_87
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('PAY_RU_87')
    # PAY_RU_88
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PAY_RU_88')
    # PAY_RU_89
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) < Decimal('10.23'):
        problems.append('PAY_RU_89')
    # PAY_RU_90
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('PAY_RU_90')
    # PAY_RU_91
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PAY_RU_91')
    # PAY_RU_92
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) > Decimal('34'):
        problems.append('PAY_RU_92')
    # PAY_RU_93
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) > Decimal('33'):
        problems.append('PAY_RU_93')
    # PAY_RU_94
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('PAY_RU_94')
    # PAY_RU_95
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('PAY_RU_95')
    # PAY_RU_96
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('PAY_RU_96')
    # PAY_RU_97
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) > Decimal('5.63'):
        problems.append('PAY_RU_97')
    return problems

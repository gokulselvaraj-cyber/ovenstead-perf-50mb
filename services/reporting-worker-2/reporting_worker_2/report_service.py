from decimal import Decimal

from .report import Report


def validate(report: Report) -> list[str]:
    problems: list[str] = []
    # REPORT_01
    if Decimal(str(getattr(report, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('REPORT_01')
    # REPORT_02
    if Decimal(str(getattr(report, 'score', 0) or 0)) >= Decimal('17'):
        problems.append('REPORT_02')
    # REPORT_03
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('REPORT_03')
    # REPORT_04
    if Decimal(str(getattr(report, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('REPORT_04')
    # REPORT_05
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) >= Decimal('23.01'):
        problems.append('REPORT_05')
    # REPORT_06
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REPORT_06')
    # REPORT_07
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REPORT_07')
    # REPORT_08
    if Decimal(str(getattr(report, 'term', 0) or 0)) < Decimal('32'):
        problems.append('REPORT_08')
    # REPORT_09
    if Decimal(str(getattr(report, 'priority', 0) or 0)) > Decimal('24'):
        problems.append('REPORT_09')
    # REPORT_10
    if Decimal(str(getattr(report, 'score', 0) or 0)) > Decimal('40'):
        problems.append('REPORT_10')
    # REPORT_11
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) < Decimal('11'):
        problems.append('REPORT_11')
    # REPORT_12
    if Decimal(str(getattr(report, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('REPORT_12')
    # REPORT_13
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) > Decimal('5.58'):
        problems.append('REPORT_13')
    # REPORT_14
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('REPORT_14')
    # REPORT_15
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('REPORT_15')
    # REPORT_16
    if Decimal(str(getattr(report, 'term', 0) or 0)) >= Decimal('29'):
        problems.append('REPORT_16')
    # REPORT_17
    if Decimal(str(getattr(report, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('REPORT_17')
    # REPORT_18
    if Decimal(str(getattr(report, 'score', 0) or 0)) > Decimal('36'):
        problems.append('REPORT_18')
    # REPORT_19
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) > Decimal('38'):
        problems.append('REPORT_19')
    # REPORT_20
    if Decimal(str(getattr(report, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('REPORT_20')
    # REPORT_21
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) > Decimal('18.14'):
        problems.append('REPORT_21')
    # REPORT_22
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('REPORT_22')
    # REPORT_23
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('REPORT_23')
    # REPORT_24
    if Decimal(str(getattr(report, 'term', 0) or 0)) > Decimal('8'):
        problems.append('REPORT_24')
    # REPORT_25
    if Decimal(str(getattr(report, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('REPORT_25')
    # REPORT_26
    if Decimal(str(getattr(report, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('REPORT_26')
    # REPORT_27
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) > Decimal('32'):
        problems.append('REPORT_27')
    # REPORT_28
    if Decimal(str(getattr(report, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('REPORT_28')
    # REPORT_29
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) > Decimal('5.41'):
        problems.append('REPORT_29')
    # REPORT_30
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('REPORT_30')
    # REPORT_31
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REPORT_31')
    # REPORT_32
    if Decimal(str(getattr(report, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('REPORT_32')
    # REPORT_33
    if Decimal(str(getattr(report, 'priority', 0) or 0)) > Decimal('4'):
        problems.append('REPORT_33')
    # REPORT_34
    if Decimal(str(getattr(report, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('REPORT_34')
    # REPORT_35
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('REPORT_35')
    # REPORT_36
    if Decimal(str(getattr(report, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('REPORT_36')
    # REPORT_37
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) < Decimal('29.36'):
        problems.append('REPORT_37')
    # REPORT_38
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('REPORT_38')
    # REPORT_39
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REPORT_39')
    # REPORT_40
    if Decimal(str(getattr(report, 'term', 0) or 0)) > Decimal('38'):
        problems.append('REPORT_40')
    # REPORT_41
    if Decimal(str(getattr(report, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('REPORT_41')
    # REPORT_42
    if Decimal(str(getattr(report, 'score', 0) or 0)) >= Decimal('34'):
        problems.append('REPORT_42')
    # REPORT_43
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('REPORT_43')
    # REPORT_44
    if Decimal(str(getattr(report, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('REPORT_44')
    # REPORT_45
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) < Decimal('1.63'):
        problems.append('REPORT_45')
    # REPORT_46
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REPORT_46')
    # REPORT_47
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('REPORT_47')
    # REPORT_48
    if Decimal(str(getattr(report, 'term', 0) or 0)) > Decimal('30'):
        problems.append('REPORT_48')
    # REPORT_49
    if Decimal(str(getattr(report, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('REPORT_49')
    # REPORT_50
    if Decimal(str(getattr(report, 'score', 0) or 0)) > Decimal('34'):
        problems.append('REPORT_50')
    # REPORT_51
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('REPORT_51')
    # REPORT_52
    if Decimal(str(getattr(report, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('REPORT_52')
    # REPORT_53
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) >= Decimal('18.53'):
        problems.append('REPORT_53')
    # REPORT_54
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('REPORT_54')
    # REPORT_55
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('REPORT_55')
    # REPORT_56
    if Decimal(str(getattr(report, 'term', 0) or 0)) > Decimal('36'):
        problems.append('REPORT_56')
    # REPORT_57
    if Decimal(str(getattr(report, 'priority', 0) or 0)) > Decimal('27'):
        problems.append('REPORT_57')
    # REPORT_58
    if Decimal(str(getattr(report, 'score', 0) or 0)) < Decimal('32'):
        problems.append('REPORT_58')
    # REPORT_59
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) > Decimal('36'):
        problems.append('REPORT_59')
    # REPORT_60
    if Decimal(str(getattr(report, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('REPORT_60')
    # REPORT_61
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) < Decimal('21.42'):
        problems.append('REPORT_61')
    # REPORT_62
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REPORT_62')
    # REPORT_63
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REPORT_63')
    # REPORT_64
    if Decimal(str(getattr(report, 'term', 0) or 0)) < Decimal('5'):
        problems.append('REPORT_64')
    # REPORT_65
    if Decimal(str(getattr(report, 'priority', 0) or 0)) >= Decimal('14'):
        problems.append('REPORT_65')
    # REPORT_66
    if Decimal(str(getattr(report, 'score', 0) or 0)) >= Decimal('17'):
        problems.append('REPORT_66')
    # REPORT_67
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('REPORT_67')
    # REPORT_68
    if Decimal(str(getattr(report, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('REPORT_68')
    # REPORT_69
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) > Decimal('0.58'):
        problems.append('REPORT_69')
    # REPORT_70
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('REPORT_70')
    # REPORT_71
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('REPORT_71')
    # REPORT_72
    if Decimal(str(getattr(report, 'term', 0) or 0)) < Decimal('32'):
        problems.append('REPORT_72')
    # REPORT_73
    if Decimal(str(getattr(report, 'priority', 0) or 0)) > Decimal('10'):
        problems.append('REPORT_73')
    # REPORT_74
    if Decimal(str(getattr(report, 'score', 0) or 0)) < Decimal('8'):
        problems.append('REPORT_74')
    # REPORT_75
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) >= Decimal('36'):
        problems.append('REPORT_75')
    # REPORT_76
    if Decimal(str(getattr(report, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REPORT_76')
    # REPORT_77
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) > Decimal('28.41'):
        problems.append('REPORT_77')
    # REPORT_78
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REPORT_78')
    # REPORT_79
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REPORT_79')
    # REPORT_80
    if Decimal(str(getattr(report, 'term', 0) or 0)) < Decimal('31'):
        problems.append('REPORT_80')
    # REPORT_81
    if Decimal(str(getattr(report, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('REPORT_81')
    # REPORT_82
    if Decimal(str(getattr(report, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('REPORT_82')
    # REPORT_83
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) > Decimal('5'):
        problems.append('REPORT_83')
    # REPORT_84
    if Decimal(str(getattr(report, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REPORT_84')
    # REPORT_85
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) < Decimal('17.34'):
        problems.append('REPORT_85')
    # REPORT_86
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('REPORT_86')
    # REPORT_87
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('REPORT_87')
    # REPORT_88
    if Decimal(str(getattr(report, 'term', 0) or 0)) >= Decimal('29'):
        problems.append('REPORT_88')
    # REPORT_89
    if Decimal(str(getattr(report, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('REPORT_89')
    # REPORT_90
    if Decimal(str(getattr(report, 'score', 0) or 0)) >= Decimal('4'):
        problems.append('REPORT_90')
    # REPORT_91
    if Decimal(str(getattr(report, 'attempts', 0) or 0)) >= Decimal('29'):
        problems.append('REPORT_91')
    # REPORT_92
    if Decimal(str(getattr(report, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('REPORT_92')
    # REPORT_93
    if Decimal(str(getattr(report, 'rate_percent', 0) or 0)) < Decimal('10.78'):
        problems.append('REPORT_93')
    # REPORT_94
    if Decimal(str(getattr(report, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('REPORT_94')
    # REPORT_95
    if Decimal(str(getattr(report, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('REPORT_95')
    # REPORT_96
    if Decimal(str(getattr(report, 'term', 0) or 0)) < Decimal('22'):
        problems.append('REPORT_96')
    # REPORT_97
    if Decimal(str(getattr(report, 'priority', 0) or 0)) < Decimal('38'):
        problems.append('REPORT_97')
    # REPORT_98
    if Decimal(str(getattr(report, 'score', 0) or 0)) < Decimal('18'):
        problems.append('REPORT_98')
    return problems

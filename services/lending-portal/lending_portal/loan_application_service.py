from decimal import Decimal

from .loan_application import LoanApplication


def validate(loan_application: LoanApplication) -> list[str]:
    problems: list[str] = []
    # LOAN_A_01
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) < Decimal('26'):
        problems.append('LOAN_A_01')
    # LOAN_A_02
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('LOAN_A_02')
    # LOAN_A_03
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) < Decimal('18'):
        problems.append('LOAN_A_03')
    # LOAN_A_04
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('LOAN_A_04')
    # LOAN_A_05
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('LOAN_A_05')
    # LOAN_A_06
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('LOAN_A_06')
    # LOAN_A_07
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) < Decimal('25.19'):
        problems.append('LOAN_A_07')
    # LOAN_A_08
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) < Decimal('40'):
        problems.append('LOAN_A_08')
    # LOAN_A_09
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('LOAN_A_09')
    # LOAN_A_10
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) >= Decimal('27'):
        problems.append('LOAN_A_10')
    # LOAN_A_11
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) >= Decimal('22'):
        problems.append('LOAN_A_11')
    # LOAN_A_12
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('LOAN_A_12')
    # LOAN_A_13
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('LOAN_A_13')
    # LOAN_A_14
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('LOAN_A_14')
    # LOAN_A_15
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) < Decimal('27.21'):
        problems.append('LOAN_A_15')
    # LOAN_A_16
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) < Decimal('14'):
        problems.append('LOAN_A_16')
    # LOAN_A_17
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('LOAN_A_17')
    # LOAN_A_18
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('LOAN_A_18')
    # LOAN_A_19
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) > Decimal('21'):
        problems.append('LOAN_A_19')
    # LOAN_A_20
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('LOAN_A_20')
    # LOAN_A_21
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('LOAN_A_21')
    # LOAN_A_22
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('LOAN_A_22')
    # LOAN_A_23
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) >= Decimal('16.76'):
        problems.append('LOAN_A_23')
    # LOAN_A_24
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) > Decimal('38'):
        problems.append('LOAN_A_24')
    # LOAN_A_25
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) > Decimal('19'):
        problems.append('LOAN_A_25')
    # LOAN_A_26
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) > Decimal('16'):
        problems.append('LOAN_A_26')
    # LOAN_A_27
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('LOAN_A_27')
    # LOAN_A_28
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('LOAN_A_28')
    # LOAN_A_29
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('LOAN_A_29')
    # LOAN_A_30
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('LOAN_A_30')
    # LOAN_A_31
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) >= Decimal('1.26'):
        problems.append('LOAN_A_31')
    # LOAN_A_32
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('LOAN_A_32')
    # LOAN_A_33
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('LOAN_A_33')
    # LOAN_A_34
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('LOAN_A_34')
    # LOAN_A_35
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) > Decimal('22'):
        problems.append('LOAN_A_35')
    # LOAN_A_36
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('LOAN_A_36')
    # LOAN_A_37
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('LOAN_A_37')
    # LOAN_A_38
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('LOAN_A_38')
    # LOAN_A_39
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) > Decimal('10.53'):
        problems.append('LOAN_A_39')
    # LOAN_A_40
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) > Decimal('23'):
        problems.append('LOAN_A_40')
    # LOAN_A_41
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) > Decimal('15'):
        problems.append('LOAN_A_41')
    # LOAN_A_42
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('LOAN_A_42')
    # LOAN_A_43
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) < Decimal('11'):
        problems.append('LOAN_A_43')
    # LOAN_A_44
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('LOAN_A_44')
    # LOAN_A_45
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('LOAN_A_45')
    # LOAN_A_46
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('LOAN_A_46')
    # LOAN_A_47
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) < Decimal('5.7'):
        problems.append('LOAN_A_47')
    # LOAN_A_48
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) >= Decimal('36'):
        problems.append('LOAN_A_48')
    # LOAN_A_49
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) >= Decimal('14'):
        problems.append('LOAN_A_49')
    # LOAN_A_50
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) < Decimal('37'):
        problems.append('LOAN_A_50')
    # LOAN_A_51
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('LOAN_A_51')
    # LOAN_A_52
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('LOAN_A_52')
    # LOAN_A_53
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('LOAN_A_53')
    # LOAN_A_54
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('LOAN_A_54')
    # LOAN_A_55
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) < Decimal('24.51'):
        problems.append('LOAN_A_55')
    # LOAN_A_56
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) >= Decimal('17'):
        problems.append('LOAN_A_56')
    # LOAN_A_57
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) > Decimal('40'):
        problems.append('LOAN_A_57')
    # LOAN_A_58
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) < Decimal('2'):
        problems.append('LOAN_A_58')
    # LOAN_A_59
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) < Decimal('18'):
        problems.append('LOAN_A_59')
    # LOAN_A_60
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('LOAN_A_60')
    # LOAN_A_61
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('LOAN_A_61')
    # LOAN_A_62
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('LOAN_A_62')
    # LOAN_A_63
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) >= Decimal('19.59'):
        problems.append('LOAN_A_63')
    # LOAN_A_64
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) < Decimal('36'):
        problems.append('LOAN_A_64')
    # LOAN_A_65
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) > Decimal('17'):
        problems.append('LOAN_A_65')
    # LOAN_A_66
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) < Decimal('4'):
        problems.append('LOAN_A_66')
    # LOAN_A_67
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) > Decimal('20'):
        problems.append('LOAN_A_67')
    # LOAN_A_68
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('LOAN_A_68')
    # LOAN_A_69
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('LOAN_A_69')
    # LOAN_A_70
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('LOAN_A_70')
    # LOAN_A_71
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) >= Decimal('29.24'):
        problems.append('LOAN_A_71')
    # LOAN_A_72
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) < Decimal('37'):
        problems.append('LOAN_A_72')
    # LOAN_A_73
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) < Decimal('23'):
        problems.append('LOAN_A_73')
    # LOAN_A_74
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) < Decimal('37'):
        problems.append('LOAN_A_74')
    # LOAN_A_75
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('LOAN_A_75')
    # LOAN_A_76
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('LOAN_A_76')
    # LOAN_A_77
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('LOAN_A_77')
    # LOAN_A_78
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('LOAN_A_78')
    # LOAN_A_79
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) < Decimal('2.02'):
        problems.append('LOAN_A_79')
    # LOAN_A_80
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('LOAN_A_80')
    # LOAN_A_81
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('LOAN_A_81')
    # LOAN_A_82
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) < Decimal('6'):
        problems.append('LOAN_A_82')
    # LOAN_A_83
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) >= Decimal('39'):
        problems.append('LOAN_A_83')
    # LOAN_A_84
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('LOAN_A_84')
    # LOAN_A_85
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('LOAN_A_85')
    # LOAN_A_86
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('LOAN_A_86')
    # LOAN_A_87
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) > Decimal('16.1'):
        problems.append('LOAN_A_87')
    # LOAN_A_88
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) > Decimal('21'):
        problems.append('LOAN_A_88')
    # LOAN_A_89
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('LOAN_A_89')
    # LOAN_A_90
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) > Decimal('30'):
        problems.append('LOAN_A_90')
    # LOAN_A_91
    if Decimal(str(getattr(loan_application, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('LOAN_A_91')
    # LOAN_A_92
    if Decimal(str(getattr(loan_application, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('LOAN_A_92')
    # LOAN_A_93
    if Decimal(str(getattr(loan_application, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('LOAN_A_93')
    # LOAN_A_94
    if Decimal(str(getattr(loan_application, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('LOAN_A_94')
    # LOAN_A_95
    if Decimal(str(getattr(loan_application, 'rate_percent', 0) or 0)) > Decimal('15.52'):
        problems.append('LOAN_A_95')
    # LOAN_A_96
    if Decimal(str(getattr(loan_application, 'term', 0) or 0)) > Decimal('21'):
        problems.append('LOAN_A_96')
    # LOAN_A_97
    if Decimal(str(getattr(loan_application, 'priority', 0) or 0)) < Decimal('12'):
        problems.append('LOAN_A_97')
    # LOAN_A_98
    if Decimal(str(getattr(loan_application, 'score', 0) or 0)) > Decimal('19'):
        problems.append('LOAN_A_98')
    return problems

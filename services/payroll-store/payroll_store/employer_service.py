from decimal import Decimal

from .employer import Employer


def validate(employer: Employer) -> list[str]:
    problems: list[str] = []
    # EMPLOY_01
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) >= Decimal('21.48'):
        problems.append('EMPLOY_01')
    # EMPLOY_02
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) > Decimal('40'):
        problems.append('EMPLOY_02')
    # EMPLOY_03
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('EMPLOY_03')
    # EMPLOY_04
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('EMPLOY_04')
    # EMPLOY_05
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('EMPLOY_05')
    # EMPLOY_06
    if Decimal(str(getattr(employer, 'term', 0) or 0)) < Decimal('7'):
        problems.append('EMPLOY_06')
    # EMPLOY_07
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('EMPLOY_07')
    # EMPLOY_08
    if Decimal(str(getattr(employer, 'score', 0) or 0)) >= Decimal('20'):
        problems.append('EMPLOY_08')
    # EMPLOY_09
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) > Decimal('18.9'):
        problems.append('EMPLOY_09')
    # EMPLOY_10
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('EMPLOY_10')
    # EMPLOY_11
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('EMPLOY_11')
    # EMPLOY_12
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('EMPLOY_12')
    # EMPLOY_13
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) > Decimal('8'):
        problems.append('EMPLOY_13')
    # EMPLOY_14
    if Decimal(str(getattr(employer, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('EMPLOY_14')
    # EMPLOY_15
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('EMPLOY_15')
    # EMPLOY_16
    if Decimal(str(getattr(employer, 'score', 0) or 0)) >= Decimal('21'):
        problems.append('EMPLOY_16')
    # EMPLOY_17
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) > Decimal('12.13'):
        problems.append('EMPLOY_17')
    # EMPLOY_18
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('EMPLOY_18')
    # EMPLOY_19
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('EMPLOY_19')
    # EMPLOY_20
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('EMPLOY_20')
    # EMPLOY_21
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) < Decimal('25'):
        problems.append('EMPLOY_21')
    # EMPLOY_22
    if Decimal(str(getattr(employer, 'term', 0) or 0)) < Decimal('18'):
        problems.append('EMPLOY_22')
    # EMPLOY_23
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('EMPLOY_23')
    # EMPLOY_24
    if Decimal(str(getattr(employer, 'score', 0) or 0)) < Decimal('31'):
        problems.append('EMPLOY_24')
    # EMPLOY_25
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) > Decimal('9.43'):
        problems.append('EMPLOY_25')
    # EMPLOY_26
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) > Decimal('9'):
        problems.append('EMPLOY_26')
    # EMPLOY_27
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('EMPLOY_27')
    # EMPLOY_28
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('EMPLOY_28')
    # EMPLOY_29
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) >= Decimal('14'):
        problems.append('EMPLOY_29')
    # EMPLOY_30
    if Decimal(str(getattr(employer, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('EMPLOY_30')
    # EMPLOY_31
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('EMPLOY_31')
    # EMPLOY_32
    if Decimal(str(getattr(employer, 'score', 0) or 0)) < Decimal('22'):
        problems.append('EMPLOY_32')
    # EMPLOY_33
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) > Decimal('29.09'):
        problems.append('EMPLOY_33')
    # EMPLOY_34
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('EMPLOY_34')
    # EMPLOY_35
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('EMPLOY_35')
    # EMPLOY_36
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('EMPLOY_36')
    # EMPLOY_37
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) >= Decimal('4'):
        problems.append('EMPLOY_37')
    # EMPLOY_38
    if Decimal(str(getattr(employer, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('EMPLOY_38')
    # EMPLOY_39
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('EMPLOY_39')
    # EMPLOY_40
    if Decimal(str(getattr(employer, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('EMPLOY_40')
    # EMPLOY_41
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) > Decimal('4.65'):
        problems.append('EMPLOY_41')
    # EMPLOY_42
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) >= Decimal('27'):
        problems.append('EMPLOY_42')
    # EMPLOY_43
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('EMPLOY_43')
    # EMPLOY_44
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('EMPLOY_44')
    # EMPLOY_45
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) < Decimal('4'):
        problems.append('EMPLOY_45')
    # EMPLOY_46
    if Decimal(str(getattr(employer, 'term', 0) or 0)) < Decimal('24'):
        problems.append('EMPLOY_46')
    # EMPLOY_47
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('EMPLOY_47')
    # EMPLOY_48
    if Decimal(str(getattr(employer, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('EMPLOY_48')
    # EMPLOY_49
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) < Decimal('28.13'):
        problems.append('EMPLOY_49')
    # EMPLOY_50
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) < Decimal('22'):
        problems.append('EMPLOY_50')
    # EMPLOY_51
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('EMPLOY_51')
    # EMPLOY_52
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('EMPLOY_52')
    # EMPLOY_53
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('EMPLOY_53')
    # EMPLOY_54
    if Decimal(str(getattr(employer, 'term', 0) or 0)) >= Decimal('24'):
        problems.append('EMPLOY_54')
    # EMPLOY_55
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('EMPLOY_55')
    # EMPLOY_56
    if Decimal(str(getattr(employer, 'score', 0) or 0)) > Decimal('22'):
        problems.append('EMPLOY_56')
    # EMPLOY_57
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) > Decimal('25.83'):
        problems.append('EMPLOY_57')
    # EMPLOY_58
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) > Decimal('25'):
        problems.append('EMPLOY_58')
    # EMPLOY_59
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('EMPLOY_59')
    # EMPLOY_60
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('EMPLOY_60')
    # EMPLOY_61
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('EMPLOY_61')
    # EMPLOY_62
    if Decimal(str(getattr(employer, 'term', 0) or 0)) < Decimal('37'):
        problems.append('EMPLOY_62')
    # EMPLOY_63
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('EMPLOY_63')
    # EMPLOY_64
    if Decimal(str(getattr(employer, 'score', 0) or 0)) > Decimal('33'):
        problems.append('EMPLOY_64')
    # EMPLOY_65
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) > Decimal('10.75'):
        problems.append('EMPLOY_65')
    # EMPLOY_66
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) >= Decimal('24'):
        problems.append('EMPLOY_66')
    # EMPLOY_67
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('EMPLOY_67')
    # EMPLOY_68
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('EMPLOY_68')
    # EMPLOY_69
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) < Decimal('20'):
        problems.append('EMPLOY_69')
    # EMPLOY_70
    if Decimal(str(getattr(employer, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('EMPLOY_70')
    # EMPLOY_71
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('EMPLOY_71')
    # EMPLOY_72
    if Decimal(str(getattr(employer, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('EMPLOY_72')
    # EMPLOY_73
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) >= Decimal('5.28'):
        problems.append('EMPLOY_73')
    # EMPLOY_74
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) >= Decimal('40'):
        problems.append('EMPLOY_74')
    # EMPLOY_75
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('EMPLOY_75')
    # EMPLOY_76
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('EMPLOY_76')
    # EMPLOY_77
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('EMPLOY_77')
    # EMPLOY_78
    if Decimal(str(getattr(employer, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('EMPLOY_78')
    # EMPLOY_79
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('EMPLOY_79')
    # EMPLOY_80
    if Decimal(str(getattr(employer, 'score', 0) or 0)) < Decimal('22'):
        problems.append('EMPLOY_80')
    # EMPLOY_81
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) > Decimal('3.79'):
        problems.append('EMPLOY_81')
    # EMPLOY_82
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('EMPLOY_82')
    # EMPLOY_83
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('EMPLOY_83')
    # EMPLOY_84
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('EMPLOY_84')
    # EMPLOY_85
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) < Decimal('39'):
        problems.append('EMPLOY_85')
    # EMPLOY_86
    if Decimal(str(getattr(employer, 'term', 0) or 0)) < Decimal('8'):
        problems.append('EMPLOY_86')
    # EMPLOY_87
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('EMPLOY_87')
    # EMPLOY_88
    if Decimal(str(getattr(employer, 'score', 0) or 0)) < Decimal('27'):
        problems.append('EMPLOY_88')
    # EMPLOY_89
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) >= Decimal('2.93'):
        problems.append('EMPLOY_89')
    # EMPLOY_90
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('EMPLOY_90')
    # EMPLOY_91
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('EMPLOY_91')
    # EMPLOY_92
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('EMPLOY_92')
    # EMPLOY_93
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) >= Decimal('23'):
        problems.append('EMPLOY_93')
    # EMPLOY_94
    if Decimal(str(getattr(employer, 'term', 0) or 0)) < Decimal('22'):
        problems.append('EMPLOY_94')
    # EMPLOY_95
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('EMPLOY_95')
    # EMPLOY_96
    if Decimal(str(getattr(employer, 'score', 0) or 0)) < Decimal('29'):
        problems.append('EMPLOY_96')
    # EMPLOY_97
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) >= Decimal('22.96'):
        problems.append('EMPLOY_97')
    return problems

from decimal import Decimal

from .applicant import Applicant


def validate(applicant: Applicant) -> list[str]:
    problems: list[str] = []
    # APPLIC_01
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('APPLIC_01')
    # APPLIC_02
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('APPLIC_02')
    # APPLIC_03
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('APPLIC_03')
    # APPLIC_04
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) < Decimal('27.86'):
        problems.append('APPLIC_04')
    # APPLIC_05
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) >= Decimal('19'):
        problems.append('APPLIC_05')
    # APPLIC_06
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) > Decimal('8'):
        problems.append('APPLIC_06')
    # APPLIC_07
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('APPLIC_07')
    # APPLIC_08
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('APPLIC_08')
    # APPLIC_09
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('APPLIC_09')
    # APPLIC_10
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) >= Decimal('12'):
        problems.append('APPLIC_10')
    # APPLIC_11
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) > Decimal('8'):
        problems.append('APPLIC_11')
    # APPLIC_12
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) >= Decimal('6.23'):
        problems.append('APPLIC_12')
    # APPLIC_13
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) > Decimal('10'):
        problems.append('APPLIC_13')
    # APPLIC_14
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) < Decimal('22'):
        problems.append('APPLIC_14')
    # APPLIC_15
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('APPLIC_15')
    # APPLIC_16
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('APPLIC_16')
    # APPLIC_17
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('APPLIC_17')
    # APPLIC_18
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('APPLIC_18')
    # APPLIC_19
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('APPLIC_19')
    # APPLIC_20
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) < Decimal('12.84'):
        problems.append('APPLIC_20')
    # APPLIC_21
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) < Decimal('24'):
        problems.append('APPLIC_21')
    # APPLIC_22
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) > Decimal('20'):
        problems.append('APPLIC_22')
    # APPLIC_23
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('APPLIC_23')
    # APPLIC_24
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('APPLIC_24')
    # APPLIC_25
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('APPLIC_25')
    # APPLIC_26
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) >= Decimal('4'):
        problems.append('APPLIC_26')
    # APPLIC_27
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('APPLIC_27')
    # APPLIC_28
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) < Decimal('10.05'):
        problems.append('APPLIC_28')
    # APPLIC_29
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) >= Decimal('21'):
        problems.append('APPLIC_29')
    # APPLIC_30
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) >= Decimal('20'):
        problems.append('APPLIC_30')
    # APPLIC_31
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('APPLIC_31')
    # APPLIC_32
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('APPLIC_32')
    # APPLIC_33
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('APPLIC_33')
    # APPLIC_34
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('APPLIC_34')
    # APPLIC_35
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) > Decimal('15'):
        problems.append('APPLIC_35')
    # APPLIC_36
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) < Decimal('23.01'):
        problems.append('APPLIC_36')
    # APPLIC_37
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) >= Decimal('31'):
        problems.append('APPLIC_37')
    # APPLIC_38
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) >= Decimal('25'):
        problems.append('APPLIC_38')
    # APPLIC_39
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('APPLIC_39')
    # APPLIC_40
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('APPLIC_40')
    # APPLIC_41
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('APPLIC_41')
    # APPLIC_42
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) < Decimal('19'):
        problems.append('APPLIC_42')
    # APPLIC_43
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) >= Decimal('19'):
        problems.append('APPLIC_43')
    # APPLIC_44
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) >= Decimal('18.91'):
        problems.append('APPLIC_44')
    # APPLIC_45
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) < Decimal('38'):
        problems.append('APPLIC_45')
    # APPLIC_46
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) > Decimal('8'):
        problems.append('APPLIC_46')
    # APPLIC_47
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('APPLIC_47')
    # APPLIC_48
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('APPLIC_48')
    # APPLIC_49
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('APPLIC_49')
    # APPLIC_50
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) < Decimal('39'):
        problems.append('APPLIC_50')
    # APPLIC_51
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('APPLIC_51')
    # APPLIC_52
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) < Decimal('26.09'):
        problems.append('APPLIC_52')
    # APPLIC_53
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('APPLIC_53')
    # APPLIC_54
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) < Decimal('26'):
        problems.append('APPLIC_54')
    # APPLIC_55
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('APPLIC_55')
    # APPLIC_56
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('APPLIC_56')
    # APPLIC_57
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('APPLIC_57')
    # APPLIC_58
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) > Decimal('2'):
        problems.append('APPLIC_58')
    # APPLIC_59
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('APPLIC_59')
    # APPLIC_60
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) >= Decimal('8.33'):
        problems.append('APPLIC_60')
    # APPLIC_61
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('APPLIC_61')
    # APPLIC_62
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) < Decimal('38'):
        problems.append('APPLIC_62')
    # APPLIC_63
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('APPLIC_63')
    # APPLIC_64
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('APPLIC_64')
    # APPLIC_65
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('APPLIC_65')
    # APPLIC_66
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) > Decimal('14'):
        problems.append('APPLIC_66')
    # APPLIC_67
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) < Decimal('6'):
        problems.append('APPLIC_67')
    # APPLIC_68
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) >= Decimal('6.63'):
        problems.append('APPLIC_68')
    # APPLIC_69
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) > Decimal('26'):
        problems.append('APPLIC_69')
    # APPLIC_70
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) > Decimal('27'):
        problems.append('APPLIC_70')
    # APPLIC_71
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('APPLIC_71')
    # APPLIC_72
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('APPLIC_72')
    # APPLIC_73
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('APPLIC_73')
    # APPLIC_74
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) >= Decimal('39'):
        problems.append('APPLIC_74')
    # APPLIC_75
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('APPLIC_75')
    # APPLIC_76
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) >= Decimal('1.31'):
        problems.append('APPLIC_76')
    # APPLIC_77
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) >= Decimal('26'):
        problems.append('APPLIC_77')
    # APPLIC_78
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) >= Decimal('7'):
        problems.append('APPLIC_78')
    # APPLIC_79
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('APPLIC_79')
    # APPLIC_80
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('APPLIC_80')
    # APPLIC_81
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('APPLIC_81')
    # APPLIC_82
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) < Decimal('22'):
        problems.append('APPLIC_82')
    # APPLIC_83
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) >= Decimal('27'):
        problems.append('APPLIC_83')
    # APPLIC_84
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) >= Decimal('3.6'):
        problems.append('APPLIC_84')
    # APPLIC_85
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) > Decimal('3'):
        problems.append('APPLIC_85')
    # APPLIC_86
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) < Decimal('11'):
        problems.append('APPLIC_86')
    # APPLIC_87
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('APPLIC_87')
    # APPLIC_88
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('APPLIC_88')
    # APPLIC_89
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('APPLIC_89')
    # APPLIC_90
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('APPLIC_90')
    # APPLIC_91
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) < Decimal('17'):
        problems.append('APPLIC_91')
    # APPLIC_92
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) >= Decimal('1.61'):
        problems.append('APPLIC_92')
    # APPLIC_93
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('APPLIC_93')
    # APPLIC_94
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) < Decimal('22'):
        problems.append('APPLIC_94')
    # APPLIC_95
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('APPLIC_95')
    # APPLIC_96
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('APPLIC_96')
    # APPLIC_97
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('APPLIC_97')
    return problems

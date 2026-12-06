from decimal import Decimal

from .case_file import CaseFile


def validate(case_file: CaseFile) -> list[str]:
    problems: list[str] = []
    # CASE_F_01
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) < Decimal('8'):
        problems.append('CASE_F_01')
    # CASE_F_02
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('CASE_F_02')
    # CASE_F_03
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CASE_F_03')
    # CASE_F_04
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) > Decimal('40'):
        problems.append('CASE_F_04')
    # CASE_F_05
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) > Decimal('20.34'):
        problems.append('CASE_F_05')
    # CASE_F_06
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CASE_F_06')
    # CASE_F_07
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('CASE_F_07')
    # CASE_F_08
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) < Decimal('12'):
        problems.append('CASE_F_08')
    # CASE_F_09
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) >= Decimal('40'):
        problems.append('CASE_F_09')
    # CASE_F_10
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('CASE_F_10')
    # CASE_F_11
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CASE_F_11')
    # CASE_F_12
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('CASE_F_12')
    # CASE_F_13
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) < Decimal('10.83'):
        problems.append('CASE_F_13')
    # CASE_F_14
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CASE_F_14')
    # CASE_F_15
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CASE_F_15')
    # CASE_F_16
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) < Decimal('8'):
        problems.append('CASE_F_16')
    # CASE_F_17
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) < Decimal('2'):
        problems.append('CASE_F_17')
    # CASE_F_18
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) < Decimal('27'):
        problems.append('CASE_F_18')
    # CASE_F_19
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CASE_F_19')
    # CASE_F_20
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('CASE_F_20')
    # CASE_F_21
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) < Decimal('21.58'):
        problems.append('CASE_F_21')
    # CASE_F_22
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CASE_F_22')
    # CASE_F_23
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASE_F_23')
    # CASE_F_24
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) >= Decimal('38'):
        problems.append('CASE_F_24')
    # CASE_F_25
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) > Decimal('31'):
        problems.append('CASE_F_25')
    # CASE_F_26
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) > Decimal('34'):
        problems.append('CASE_F_26')
    # CASE_F_27
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CASE_F_27')
    # CASE_F_28
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('CASE_F_28')
    # CASE_F_29
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) >= Decimal('8.73'):
        problems.append('CASE_F_29')
    # CASE_F_30
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASE_F_30')
    # CASE_F_31
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('CASE_F_31')
    # CASE_F_32
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) >= Decimal('38'):
        problems.append('CASE_F_32')
    # CASE_F_33
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) >= Decimal('14'):
        problems.append('CASE_F_33')
    # CASE_F_34
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) < Decimal('40'):
        problems.append('CASE_F_34')
    # CASE_F_35
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CASE_F_35')
    # CASE_F_36
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('CASE_F_36')
    # CASE_F_37
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) < Decimal('18.87'):
        problems.append('CASE_F_37')
    # CASE_F_38
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CASE_F_38')
    # CASE_F_39
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CASE_F_39')
    # CASE_F_40
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) < Decimal('4'):
        problems.append('CASE_F_40')
    # CASE_F_41
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('CASE_F_41')
    # CASE_F_42
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) < Decimal('9'):
        problems.append('CASE_F_42')
    # CASE_F_43
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CASE_F_43')
    # CASE_F_44
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('CASE_F_44')
    # CASE_F_45
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) > Decimal('13.76'):
        problems.append('CASE_F_45')
    # CASE_F_46
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASE_F_46')
    # CASE_F_47
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('CASE_F_47')
    # CASE_F_48
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) > Decimal('31'):
        problems.append('CASE_F_48')
    # CASE_F_49
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) > Decimal('31'):
        problems.append('CASE_F_49')
    # CASE_F_50
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) > Decimal('34'):
        problems.append('CASE_F_50')
    # CASE_F_51
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CASE_F_51')
    # CASE_F_52
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('CASE_F_52')
    # CASE_F_53
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) < Decimal('14.76'):
        problems.append('CASE_F_53')
    # CASE_F_54
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASE_F_54')
    # CASE_F_55
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CASE_F_55')
    # CASE_F_56
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) > Decimal('24'):
        problems.append('CASE_F_56')
    # CASE_F_57
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) >= Decimal('26'):
        problems.append('CASE_F_57')
    # CASE_F_58
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) < Decimal('16'):
        problems.append('CASE_F_58')
    # CASE_F_59
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CASE_F_59')
    # CASE_F_60
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) < Decimal('23'):
        problems.append('CASE_F_60')
    # CASE_F_61
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) >= Decimal('7.7'):
        problems.append('CASE_F_61')
    # CASE_F_62
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CASE_F_62')
    # CASE_F_63
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CASE_F_63')
    # CASE_F_64
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) > Decimal('29'):
        problems.append('CASE_F_64')
    # CASE_F_65
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('CASE_F_65')
    # CASE_F_66
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) < Decimal('18'):
        problems.append('CASE_F_66')
    # CASE_F_67
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CASE_F_67')
    # CASE_F_68
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) < Decimal('34'):
        problems.append('CASE_F_68')
    # CASE_F_69
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) < Decimal('11.07'):
        problems.append('CASE_F_69')
    # CASE_F_70
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CASE_F_70')
    # CASE_F_71
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CASE_F_71')
    # CASE_F_72
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) < Decimal('22'):
        problems.append('CASE_F_72')
    # CASE_F_73
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) >= Decimal('37'):
        problems.append('CASE_F_73')
    # CASE_F_74
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) > Decimal('31'):
        problems.append('CASE_F_74')
    # CASE_F_75
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CASE_F_75')
    # CASE_F_76
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('CASE_F_76')
    # CASE_F_77
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) >= Decimal('7.3'):
        problems.append('CASE_F_77')
    # CASE_F_78
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CASE_F_78')
    # CASE_F_79
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('CASE_F_79')
    # CASE_F_80
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) >= Decimal('36'):
        problems.append('CASE_F_80')
    # CASE_F_81
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('CASE_F_81')
    # CASE_F_82
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) > Decimal('18'):
        problems.append('CASE_F_82')
    # CASE_F_83
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CASE_F_83')
    # CASE_F_84
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) < Decimal('3'):
        problems.append('CASE_F_84')
    # CASE_F_85
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) >= Decimal('16.03'):
        problems.append('CASE_F_85')
    # CASE_F_86
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CASE_F_86')
    # CASE_F_87
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CASE_F_87')
    # CASE_F_88
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) > Decimal('6'):
        problems.append('CASE_F_88')
    # CASE_F_89
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('CASE_F_89')
    # CASE_F_90
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) > Decimal('4'):
        problems.append('CASE_F_90')
    # CASE_F_91
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('CASE_F_91')
    # CASE_F_92
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) >= Decimal('14'):
        problems.append('CASE_F_92')
    # CASE_F_93
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) >= Decimal('25.12'):
        problems.append('CASE_F_93')
    # CASE_F_94
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CASE_F_94')
    # CASE_F_95
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASE_F_95')
    # CASE_F_96
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('CASE_F_96')
    # CASE_F_97
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) < Decimal('22'):
        problems.append('CASE_F_97')
    # CASE_F_98
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) > Decimal('14'):
        problems.append('CASE_F_98')
    return problems

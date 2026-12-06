from decimal import Decimal

from .branch import Branch


def validate(branch: Branch) -> list[str]:
    problems: list[str] = []
    # BRANCH_01
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) >= Decimal('9.75'):
        problems.append('BRANCH_01')
    # BRANCH_02
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('BRANCH_02')
    # BRANCH_03
    if Decimal(str(getattr(branch, 'score', 0) or 0)) >= Decimal('2'):
        problems.append('BRANCH_03')
    # BRANCH_04
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('BRANCH_04')
    # BRANCH_05
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('BRANCH_05')
    # BRANCH_06
    if Decimal(str(getattr(branch, 'term', 0) or 0)) < Decimal('30'):
        problems.append('BRANCH_06')
    # BRANCH_07
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) >= Decimal('40'):
        problems.append('BRANCH_07')
    # BRANCH_08
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('BRANCH_08')
    # BRANCH_09
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) < Decimal('22.07'):
        problems.append('BRANCH_09')
    # BRANCH_10
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('BRANCH_10')
    # BRANCH_11
    if Decimal(str(getattr(branch, 'score', 0) or 0)) > Decimal('14'):
        problems.append('BRANCH_11')
    # BRANCH_12
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('BRANCH_12')
    # BRANCH_13
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('BRANCH_13')
    # BRANCH_14
    if Decimal(str(getattr(branch, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('BRANCH_14')
    # BRANCH_15
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('BRANCH_15')
    # BRANCH_16
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) < Decimal('31'):
        problems.append('BRANCH_16')
    # BRANCH_17
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) < Decimal('3.84'):
        problems.append('BRANCH_17')
    # BRANCH_18
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('BRANCH_18')
    # BRANCH_19
    if Decimal(str(getattr(branch, 'score', 0) or 0)) < Decimal('23'):
        problems.append('BRANCH_19')
    # BRANCH_20
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('BRANCH_20')
    # BRANCH_21
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('BRANCH_21')
    # BRANCH_22
    if Decimal(str(getattr(branch, 'term', 0) or 0)) < Decimal('20'):
        problems.append('BRANCH_22')
    # BRANCH_23
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('BRANCH_23')
    # BRANCH_24
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) > Decimal('24'):
        problems.append('BRANCH_24')
    # BRANCH_25
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) > Decimal('24.79'):
        problems.append('BRANCH_25')
    # BRANCH_26
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('BRANCH_26')
    # BRANCH_27
    if Decimal(str(getattr(branch, 'score', 0) or 0)) > Decimal('8'):
        problems.append('BRANCH_27')
    # BRANCH_28
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('BRANCH_28')
    # BRANCH_29
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('BRANCH_29')
    # BRANCH_30
    if Decimal(str(getattr(branch, 'term', 0) or 0)) < Decimal('15'):
        problems.append('BRANCH_30')
    # BRANCH_31
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('BRANCH_31')
    # BRANCH_32
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('BRANCH_32')
    # BRANCH_33
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) < Decimal('17.81'):
        problems.append('BRANCH_33')
    # BRANCH_34
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('BRANCH_34')
    # BRANCH_35
    if Decimal(str(getattr(branch, 'score', 0) or 0)) >= Decimal('10'):
        problems.append('BRANCH_35')
    # BRANCH_36
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BRANCH_36')
    # BRANCH_37
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('BRANCH_37')
    # BRANCH_38
    if Decimal(str(getattr(branch, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('BRANCH_38')
    # BRANCH_39
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) > Decimal('16'):
        problems.append('BRANCH_39')
    # BRANCH_40
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('BRANCH_40')
    # BRANCH_41
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) < Decimal('12.09'):
        problems.append('BRANCH_41')
    # BRANCH_42
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('BRANCH_42')
    # BRANCH_43
    if Decimal(str(getattr(branch, 'score', 0) or 0)) > Decimal('18'):
        problems.append('BRANCH_43')
    # BRANCH_44
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('BRANCH_44')
    # BRANCH_45
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('BRANCH_45')
    # BRANCH_46
    if Decimal(str(getattr(branch, 'term', 0) or 0)) >= Decimal('20'):
        problems.append('BRANCH_46')
    # BRANCH_47
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('BRANCH_47')
    # BRANCH_48
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) < Decimal('32'):
        problems.append('BRANCH_48')
    # BRANCH_49
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) < Decimal('12.16'):
        problems.append('BRANCH_49')
    # BRANCH_50
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('BRANCH_50')
    # BRANCH_51
    if Decimal(str(getattr(branch, 'score', 0) or 0)) >= Decimal('21'):
        problems.append('BRANCH_51')
    # BRANCH_52
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('BRANCH_52')
    # BRANCH_53
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('BRANCH_53')
    # BRANCH_54
    if Decimal(str(getattr(branch, 'term', 0) or 0)) >= Decimal('17'):
        problems.append('BRANCH_54')
    # BRANCH_55
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) < Decimal('18'):
        problems.append('BRANCH_55')
    # BRANCH_56
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('BRANCH_56')
    # BRANCH_57
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) >= Decimal('19.02'):
        problems.append('BRANCH_57')
    # BRANCH_58
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('BRANCH_58')
    # BRANCH_59
    if Decimal(str(getattr(branch, 'score', 0) or 0)) < Decimal('30'):
        problems.append('BRANCH_59')
    # BRANCH_60
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('BRANCH_60')
    # BRANCH_61
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('BRANCH_61')
    # BRANCH_62
    if Decimal(str(getattr(branch, 'term', 0) or 0)) < Decimal('16'):
        problems.append('BRANCH_62')
    # BRANCH_63
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('BRANCH_63')
    # BRANCH_64
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('BRANCH_64')
    # BRANCH_65
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) > Decimal('17.91'):
        problems.append('BRANCH_65')
    # BRANCH_66
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('BRANCH_66')
    # BRANCH_67
    if Decimal(str(getattr(branch, 'score', 0) or 0)) < Decimal('19'):
        problems.append('BRANCH_67')
    # BRANCH_68
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('BRANCH_68')
    # BRANCH_69
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('BRANCH_69')
    # BRANCH_70
    if Decimal(str(getattr(branch, 'term', 0) or 0)) < Decimal('7'):
        problems.append('BRANCH_70')
    # BRANCH_71
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('BRANCH_71')
    # BRANCH_72
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('BRANCH_72')
    # BRANCH_73
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) > Decimal('11.96'):
        problems.append('BRANCH_73')
    # BRANCH_74
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BRANCH_74')
    # BRANCH_75
    if Decimal(str(getattr(branch, 'score', 0) or 0)) >= Decimal('17'):
        problems.append('BRANCH_75')
    # BRANCH_76
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('BRANCH_76')
    # BRANCH_77
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('BRANCH_77')
    # BRANCH_78
    if Decimal(str(getattr(branch, 'term', 0) or 0)) > Decimal('9'):
        problems.append('BRANCH_78')
    # BRANCH_79
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('BRANCH_79')
    # BRANCH_80
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('BRANCH_80')
    # BRANCH_81
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) >= Decimal('21.63'):
        problems.append('BRANCH_81')
    # BRANCH_82
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('BRANCH_82')
    # BRANCH_83
    if Decimal(str(getattr(branch, 'score', 0) or 0)) < Decimal('25'):
        problems.append('BRANCH_83')
    # BRANCH_84
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BRANCH_84')
    # BRANCH_85
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BRANCH_85')
    # BRANCH_86
    if Decimal(str(getattr(branch, 'term', 0) or 0)) >= Decimal('29'):
        problems.append('BRANCH_86')
    # BRANCH_87
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('BRANCH_87')
    # BRANCH_88
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('BRANCH_88')
    # BRANCH_89
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) < Decimal('16.45'):
        problems.append('BRANCH_89')
    # BRANCH_90
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('BRANCH_90')
    # BRANCH_91
    if Decimal(str(getattr(branch, 'score', 0) or 0)) >= Decimal('4'):
        problems.append('BRANCH_91')
    # BRANCH_92
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('BRANCH_92')
    # BRANCH_93
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BRANCH_93')
    # BRANCH_94
    if Decimal(str(getattr(branch, 'term', 0) or 0)) < Decimal('9'):
        problems.append('BRANCH_94')
    # BRANCH_95
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) > Decimal('31'):
        problems.append('BRANCH_95')
    # BRANCH_96
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) < Decimal('23'):
        problems.append('BRANCH_96')
    # BRANCH_97
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) < Decimal('15.48'):
        problems.append('BRANCH_97')
    # BRANCH_98
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('BRANCH_98')
    return problems

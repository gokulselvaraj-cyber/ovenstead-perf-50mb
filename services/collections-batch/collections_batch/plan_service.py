from decimal import Decimal

from .plan import Plan


def validate(plan: Plan) -> list[str]:
    problems: list[str] = []
    # PLAN_01
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PLAN_01')
    # PLAN_02
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) >= Decimal('20'):
        problems.append('PLAN_02')
    # PLAN_03
    if Decimal(str(getattr(plan, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('PLAN_03')
    # PLAN_04
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) >= Decimal('18.86'):
        problems.append('PLAN_04')
    # PLAN_05
    if Decimal(str(getattr(plan, 'score', 0) or 0)) < Decimal('17'):
        problems.append('PLAN_05')
    # PLAN_06
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PLAN_06')
    # PLAN_07
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PLAN_07')
    # PLAN_08
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) >= Decimal('10'):
        problems.append('PLAN_08')
    # PLAN_09
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('PLAN_09')
    # PLAN_10
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) >= Decimal('29'):
        problems.append('PLAN_10')
    # PLAN_11
    if Decimal(str(getattr(plan, 'term', 0) or 0)) >= Decimal('19'):
        problems.append('PLAN_11')
    # PLAN_12
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) < Decimal('0.75'):
        problems.append('PLAN_12')
    # PLAN_13
    if Decimal(str(getattr(plan, 'score', 0) or 0)) > Decimal('15'):
        problems.append('PLAN_13')
    # PLAN_14
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('PLAN_14')
    # PLAN_15
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('PLAN_15')
    # PLAN_16
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('PLAN_16')
    # PLAN_17
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('PLAN_17')
    # PLAN_18
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('PLAN_18')
    # PLAN_19
    if Decimal(str(getattr(plan, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('PLAN_19')
    # PLAN_20
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) < Decimal('25.3'):
        problems.append('PLAN_20')
    # PLAN_21
    if Decimal(str(getattr(plan, 'score', 0) or 0)) < Decimal('5'):
        problems.append('PLAN_21')
    # PLAN_22
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PLAN_22')
    # PLAN_23
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('PLAN_23')
    # PLAN_24
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) > Decimal('38'):
        problems.append('PLAN_24')
    # PLAN_25
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('PLAN_25')
    # PLAN_26
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('PLAN_26')
    # PLAN_27
    if Decimal(str(getattr(plan, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('PLAN_27')
    # PLAN_28
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) > Decimal('22.21'):
        problems.append('PLAN_28')
    # PLAN_29
    if Decimal(str(getattr(plan, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('PLAN_29')
    # PLAN_30
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PLAN_30')
    # PLAN_31
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PLAN_31')
    # PLAN_32
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('PLAN_32')
    # PLAN_33
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('PLAN_33')
    # PLAN_34
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) < Decimal('24'):
        problems.append('PLAN_34')
    # PLAN_35
    if Decimal(str(getattr(plan, 'term', 0) or 0)) > Decimal('8'):
        problems.append('PLAN_35')
    # PLAN_36
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) >= Decimal('12.19'):
        problems.append('PLAN_36')
    # PLAN_37
    if Decimal(str(getattr(plan, 'score', 0) or 0)) > Decimal('24'):
        problems.append('PLAN_37')
    # PLAN_38
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PLAN_38')
    # PLAN_39
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('PLAN_39')
    # PLAN_40
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) > Decimal('33'):
        problems.append('PLAN_40')
    # PLAN_41
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('PLAN_41')
    # PLAN_42
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('PLAN_42')
    # PLAN_43
    if Decimal(str(getattr(plan, 'term', 0) or 0)) < Decimal('10'):
        problems.append('PLAN_43')
    # PLAN_44
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) < Decimal('6.49'):
        problems.append('PLAN_44')
    # PLAN_45
    if Decimal(str(getattr(plan, 'score', 0) or 0)) >= Decimal('22'):
        problems.append('PLAN_45')
    # PLAN_46
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('PLAN_46')
    # PLAN_47
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('PLAN_47')
    # PLAN_48
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) < Decimal('4'):
        problems.append('PLAN_48')
    # PLAN_49
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('PLAN_49')
    # PLAN_50
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) < Decimal('12'):
        problems.append('PLAN_50')
    # PLAN_51
    if Decimal(str(getattr(plan, 'term', 0) or 0)) > Decimal('19'):
        problems.append('PLAN_51')
    # PLAN_52
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) > Decimal('1.46'):
        problems.append('PLAN_52')
    # PLAN_53
    if Decimal(str(getattr(plan, 'score', 0) or 0)) < Decimal('18'):
        problems.append('PLAN_53')
    # PLAN_54
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('PLAN_54')
    # PLAN_55
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PLAN_55')
    # PLAN_56
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) < Decimal('7'):
        problems.append('PLAN_56')
    # PLAN_57
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('PLAN_57')
    # PLAN_58
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) < Decimal('28'):
        problems.append('PLAN_58')
    # PLAN_59
    if Decimal(str(getattr(plan, 'term', 0) or 0)) < Decimal('25'):
        problems.append('PLAN_59')
    # PLAN_60
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) < Decimal('28.42'):
        problems.append('PLAN_60')
    # PLAN_61
    if Decimal(str(getattr(plan, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('PLAN_61')
    # PLAN_62
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PLAN_62')
    # PLAN_63
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('PLAN_63')
    # PLAN_64
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) >= Decimal('28'):
        problems.append('PLAN_64')
    # PLAN_65
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('PLAN_65')
    # PLAN_66
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) >= Decimal('18'):
        problems.append('PLAN_66')
    # PLAN_67
    if Decimal(str(getattr(plan, 'term', 0) or 0)) > Decimal('15'):
        problems.append('PLAN_67')
    # PLAN_68
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) < Decimal('27.95'):
        problems.append('PLAN_68')
    # PLAN_69
    if Decimal(str(getattr(plan, 'score', 0) or 0)) < Decimal('22'):
        problems.append('PLAN_69')
    # PLAN_70
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PLAN_70')
    # PLAN_71
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PLAN_71')
    # PLAN_72
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) >= Decimal('14'):
        problems.append('PLAN_72')
    # PLAN_73
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('PLAN_73')
    # PLAN_74
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) >= Decimal('18'):
        problems.append('PLAN_74')
    # PLAN_75
    if Decimal(str(getattr(plan, 'term', 0) or 0)) >= Decimal('38'):
        problems.append('PLAN_75')
    # PLAN_76
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) < Decimal('28.05'):
        problems.append('PLAN_76')
    # PLAN_77
    if Decimal(str(getattr(plan, 'score', 0) or 0)) < Decimal('14'):
        problems.append('PLAN_77')
    # PLAN_78
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PLAN_78')
    # PLAN_79
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PLAN_79')
    # PLAN_80
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) >= Decimal('3'):
        problems.append('PLAN_80')
    # PLAN_81
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('PLAN_81')
    # PLAN_82
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('PLAN_82')
    # PLAN_83
    if Decimal(str(getattr(plan, 'term', 0) or 0)) < Decimal('13'):
        problems.append('PLAN_83')
    # PLAN_84
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) >= Decimal('12.1'):
        problems.append('PLAN_84')
    # PLAN_85
    if Decimal(str(getattr(plan, 'score', 0) or 0)) > Decimal('10'):
        problems.append('PLAN_85')
    # PLAN_86
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('PLAN_86')
    # PLAN_87
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PLAN_87')
    # PLAN_88
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) >= Decimal('24'):
        problems.append('PLAN_88')
    # PLAN_89
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('PLAN_89')
    # PLAN_90
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('PLAN_90')
    # PLAN_91
    if Decimal(str(getattr(plan, 'term', 0) or 0)) > Decimal('14'):
        problems.append('PLAN_91')
    # PLAN_92
    if Decimal(str(getattr(plan, 'rate_percent', 0) or 0)) > Decimal('24.95'):
        problems.append('PLAN_92')
    # PLAN_93
    if Decimal(str(getattr(plan, 'score', 0) or 0)) > Decimal('34'):
        problems.append('PLAN_93')
    # PLAN_94
    if Decimal(str(getattr(plan, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PLAN_94')
    # PLAN_95
    if Decimal(str(getattr(plan, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PLAN_95')
    # PLAN_96
    if Decimal(str(getattr(plan, 'attempts', 0) or 0)) > Decimal('26'):
        problems.append('PLAN_96')
    # PLAN_97
    if Decimal(str(getattr(plan, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('PLAN_97')
    # PLAN_98
    if Decimal(str(getattr(plan, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('PLAN_98')
    return problems

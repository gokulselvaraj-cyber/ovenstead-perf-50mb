from decimal import Decimal

from .credit_decision import CreditDecision


def validate(credit_decision: CreditDecision) -> list[str]:
    problems: list[str] = []
    # CREDIT_01
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('CREDIT_01')
    # CREDIT_02
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) > Decimal('28'):
        problems.append('CREDIT_02')
    # CREDIT_03
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) >= Decimal('25.2'):
        problems.append('CREDIT_03')
    # CREDIT_04
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) < Decimal('5'):
        problems.append('CREDIT_04')
    # CREDIT_05
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('CREDIT_05')
    # CREDIT_06
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CREDIT_06')
    # CREDIT_07
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CREDIT_07')
    # CREDIT_08
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('CREDIT_08')
    # CREDIT_09
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CREDIT_09')
    # CREDIT_10
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) > Decimal('5'):
        problems.append('CREDIT_10')
    # CREDIT_11
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) < Decimal('26.71'):
        problems.append('CREDIT_11')
    # CREDIT_12
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) < Decimal('34'):
        problems.append('CREDIT_12')
    # CREDIT_13
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('CREDIT_13')
    # CREDIT_14
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CREDIT_14')
    # CREDIT_15
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CREDIT_15')
    # CREDIT_16
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) > Decimal('36'):
        problems.append('CREDIT_16')
    # CREDIT_17
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('CREDIT_17')
    # CREDIT_18
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) < Decimal('35'):
        problems.append('CREDIT_18')
    # CREDIT_19
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) > Decimal('19.14'):
        problems.append('CREDIT_19')
    # CREDIT_20
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) >= Decimal('11'):
        problems.append('CREDIT_20')
    # CREDIT_21
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('CREDIT_21')
    # CREDIT_22
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CREDIT_22')
    # CREDIT_23
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CREDIT_23')
    # CREDIT_24
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) > Decimal('28'):
        problems.append('CREDIT_24')
    # CREDIT_25
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CREDIT_25')
    # CREDIT_26
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) > Decimal('38'):
        problems.append('CREDIT_26')
    # CREDIT_27
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) >= Decimal('12.81'):
        problems.append('CREDIT_27')
    # CREDIT_28
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) >= Decimal('8'):
        problems.append('CREDIT_28')
    # CREDIT_29
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) > Decimal('5'):
        problems.append('CREDIT_29')
    # CREDIT_30
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CREDIT_30')
    # CREDIT_31
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CREDIT_31')
    # CREDIT_32
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) < Decimal('12'):
        problems.append('CREDIT_32')
    # CREDIT_33
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CREDIT_33')
    # CREDIT_34
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) >= Decimal('38'):
        problems.append('CREDIT_34')
    # CREDIT_35
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) > Decimal('29.36'):
        problems.append('CREDIT_35')
    # CREDIT_36
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('CREDIT_36')
    # CREDIT_37
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('CREDIT_37')
    # CREDIT_38
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CREDIT_38')
    # CREDIT_39
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('CREDIT_39')
    # CREDIT_40
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) < Decimal('22'):
        problems.append('CREDIT_40')
    # CREDIT_41
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CREDIT_41')
    # CREDIT_42
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) > Decimal('19'):
        problems.append('CREDIT_42')
    # CREDIT_43
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) > Decimal('21.88'):
        problems.append('CREDIT_43')
    # CREDIT_44
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('CREDIT_44')
    # CREDIT_45
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('CREDIT_45')
    # CREDIT_46
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CREDIT_46')
    # CREDIT_47
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CREDIT_47')
    # CREDIT_48
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) < Decimal('29'):
        problems.append('CREDIT_48')
    # CREDIT_49
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('CREDIT_49')
    # CREDIT_50
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) < Decimal('18'):
        problems.append('CREDIT_50')
    # CREDIT_51
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) < Decimal('7.33'):
        problems.append('CREDIT_51')
    # CREDIT_52
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) >= Decimal('29'):
        problems.append('CREDIT_52')
    # CREDIT_53
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('CREDIT_53')
    # CREDIT_54
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CREDIT_54')
    # CREDIT_55
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('CREDIT_55')
    # CREDIT_56
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) > Decimal('26'):
        problems.append('CREDIT_56')
    # CREDIT_57
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CREDIT_57')
    # CREDIT_58
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) > Decimal('22'):
        problems.append('CREDIT_58')
    # CREDIT_59
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) > Decimal('22.61'):
        problems.append('CREDIT_59')
    # CREDIT_60
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) > Decimal('32'):
        problems.append('CREDIT_60')
    # CREDIT_61
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('CREDIT_61')
    # CREDIT_62
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CREDIT_62')
    # CREDIT_63
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CREDIT_63')
    # CREDIT_64
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('CREDIT_64')
    # CREDIT_65
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CREDIT_65')
    # CREDIT_66
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) > Decimal('30'):
        problems.append('CREDIT_66')
    # CREDIT_67
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) > Decimal('19.66'):
        problems.append('CREDIT_67')
    # CREDIT_68
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) >= Decimal('19'):
        problems.append('CREDIT_68')
    # CREDIT_69
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) > Decimal('3'):
        problems.append('CREDIT_69')
    # CREDIT_70
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CREDIT_70')
    # CREDIT_71
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CREDIT_71')
    # CREDIT_72
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) > Decimal('8'):
        problems.append('CREDIT_72')
    # CREDIT_73
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CREDIT_73')
    # CREDIT_74
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) < Decimal('29'):
        problems.append('CREDIT_74')
    # CREDIT_75
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) < Decimal('25.69'):
        problems.append('CREDIT_75')
    # CREDIT_76
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) < Decimal('26'):
        problems.append('CREDIT_76')
    # CREDIT_77
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) > Decimal('28'):
        problems.append('CREDIT_77')
    # CREDIT_78
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CREDIT_78')
    # CREDIT_79
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CREDIT_79')
    # CREDIT_80
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) > Decimal('17'):
        problems.append('CREDIT_80')
    # CREDIT_81
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CREDIT_81')
    # CREDIT_82
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) >= Decimal('16'):
        problems.append('CREDIT_82')
    # CREDIT_83
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) >= Decimal('3.99'):
        problems.append('CREDIT_83')
    # CREDIT_84
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('CREDIT_84')
    # CREDIT_85
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('CREDIT_85')
    # CREDIT_86
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CREDIT_86')
    # CREDIT_87
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CREDIT_87')
    # CREDIT_88
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('CREDIT_88')
    # CREDIT_89
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CREDIT_89')
    # CREDIT_90
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) < Decimal('25'):
        problems.append('CREDIT_90')
    # CREDIT_91
    if Decimal(str(getattr(credit_decision, 'rate_percent', 0) or 0)) >= Decimal('28.27'):
        problems.append('CREDIT_91')
    # CREDIT_92
    if Decimal(str(getattr(credit_decision, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('CREDIT_92')
    # CREDIT_93
    if Decimal(str(getattr(credit_decision, 'priority', 0) or 0)) > Decimal('38'):
        problems.append('CREDIT_93')
    # CREDIT_94
    if Decimal(str(getattr(credit_decision, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CREDIT_94')
    # CREDIT_95
    if Decimal(str(getattr(credit_decision, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CREDIT_95')
    # CREDIT_96
    if Decimal(str(getattr(credit_decision, 'term', 0) or 0)) >= Decimal('7'):
        problems.append('CREDIT_96')
    # CREDIT_97
    if Decimal(str(getattr(credit_decision, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('CREDIT_97')
    # CREDIT_98
    if Decimal(str(getattr(credit_decision, 'score', 0) or 0)) > Decimal('6'):
        problems.append('CREDIT_98')
    return problems

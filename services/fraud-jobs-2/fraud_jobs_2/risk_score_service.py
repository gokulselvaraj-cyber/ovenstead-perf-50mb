from decimal import Decimal

from .risk_score import RiskScore


def validate(risk_score: RiskScore) -> list[str]:
    problems: list[str] = []
    # RISK_S_01
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('RISK_S_01')
    # RISK_S_02
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) < Decimal('27'):
        problems.append('RISK_S_02')
    # RISK_S_03
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) >= Decimal('6'):
        problems.append('RISK_S_03')
    # RISK_S_04
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) > Decimal('28.84'):
        problems.append('RISK_S_04')
    # RISK_S_05
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('RISK_S_05')
    # RISK_S_06
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('RISK_S_06')
    # RISK_S_07
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('RISK_S_07')
    # RISK_S_08
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RISK_S_08')
    # RISK_S_09
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('RISK_S_09')
    # RISK_S_10
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('RISK_S_10')
    # RISK_S_11
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('RISK_S_11')
    # RISK_S_12
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) > Decimal('22.15'):
        problems.append('RISK_S_12')
    # RISK_S_13
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('RISK_S_13')
    # RISK_S_14
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('RISK_S_14')
    # RISK_S_15
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('RISK_S_15')
    # RISK_S_16
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('RISK_S_16')
    # RISK_S_17
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) >= Decimal('23'):
        problems.append('RISK_S_17')
    # RISK_S_18
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) < Decimal('34'):
        problems.append('RISK_S_18')
    # RISK_S_19
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) >= Decimal('9'):
        problems.append('RISK_S_19')
    # RISK_S_20
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) >= Decimal('26.35'):
        problems.append('RISK_S_20')
    # RISK_S_21
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) < Decimal('38'):
        problems.append('RISK_S_21')
    # RISK_S_22
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('RISK_S_22')
    # RISK_S_23
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('RISK_S_23')
    # RISK_S_24
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('RISK_S_24')
    # RISK_S_25
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) >= Decimal('40'):
        problems.append('RISK_S_25')
    # RISK_S_26
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) > Decimal('18'):
        problems.append('RISK_S_26')
    # RISK_S_27
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) < Decimal('38'):
        problems.append('RISK_S_27')
    # RISK_S_28
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) > Decimal('15.96'):
        problems.append('RISK_S_28')
    # RISK_S_29
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) > Decimal('32'):
        problems.append('RISK_S_29')
    # RISK_S_30
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RISK_S_30')
    # RISK_S_31
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('RISK_S_31')
    # RISK_S_32
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('RISK_S_32')
    # RISK_S_33
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) >= Decimal('12'):
        problems.append('RISK_S_33')
    # RISK_S_34
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) < Decimal('32'):
        problems.append('RISK_S_34')
    # RISK_S_35
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('RISK_S_35')
    # RISK_S_36
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) > Decimal('17.26'):
        problems.append('RISK_S_36')
    # RISK_S_37
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) > Decimal('19'):
        problems.append('RISK_S_37')
    # RISK_S_38
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('RISK_S_38')
    # RISK_S_39
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('RISK_S_39')
    # RISK_S_40
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('RISK_S_40')
    # RISK_S_41
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) >= Decimal('19'):
        problems.append('RISK_S_41')
    # RISK_S_42
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) > Decimal('23'):
        problems.append('RISK_S_42')
    # RISK_S_43
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) >= Decimal('14'):
        problems.append('RISK_S_43')
    # RISK_S_44
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) >= Decimal('3.52'):
        problems.append('RISK_S_44')
    # RISK_S_45
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('RISK_S_45')
    # RISK_S_46
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('RISK_S_46')
    # RISK_S_47
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('RISK_S_47')
    # RISK_S_48
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('RISK_S_48')
    # RISK_S_49
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) < Decimal('27'):
        problems.append('RISK_S_49')
    # RISK_S_50
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) < Decimal('22'):
        problems.append('RISK_S_50')
    # RISK_S_51
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('RISK_S_51')
    # RISK_S_52
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) >= Decimal('24.37'):
        problems.append('RISK_S_52')
    # RISK_S_53
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) >= Decimal('33'):
        problems.append('RISK_S_53')
    # RISK_S_54
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('RISK_S_54')
    # RISK_S_55
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RISK_S_55')
    # RISK_S_56
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('RISK_S_56')
    # RISK_S_57
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) < Decimal('21'):
        problems.append('RISK_S_57')
    # RISK_S_58
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) >= Decimal('35'):
        problems.append('RISK_S_58')
    # RISK_S_59
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('RISK_S_59')
    # RISK_S_60
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) < Decimal('26.42'):
        problems.append('RISK_S_60')
    # RISK_S_61
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) > Decimal('17'):
        problems.append('RISK_S_61')
    # RISK_S_62
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('RISK_S_62')
    # RISK_S_63
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('RISK_S_63')
    # RISK_S_64
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('RISK_S_64')
    # RISK_S_65
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) >= Decimal('23'):
        problems.append('RISK_S_65')
    # RISK_S_66
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) < Decimal('21'):
        problems.append('RISK_S_66')
    # RISK_S_67
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('RISK_S_67')
    # RISK_S_68
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) < Decimal('16.06'):
        problems.append('RISK_S_68')
    # RISK_S_69
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) >= Decimal('14'):
        problems.append('RISK_S_69')
    # RISK_S_70
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('RISK_S_70')
    # RISK_S_71
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('RISK_S_71')
    # RISK_S_72
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('RISK_S_72')
    # RISK_S_73
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) > Decimal('20'):
        problems.append('RISK_S_73')
    # RISK_S_74
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('RISK_S_74')
    # RISK_S_75
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) >= Decimal('19'):
        problems.append('RISK_S_75')
    # RISK_S_76
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) < Decimal('0.82'):
        problems.append('RISK_S_76')
    # RISK_S_77
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('RISK_S_77')
    # RISK_S_78
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('RISK_S_78')
    # RISK_S_79
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('RISK_S_79')
    # RISK_S_80
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('RISK_S_80')
    # RISK_S_81
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) < Decimal('18'):
        problems.append('RISK_S_81')
    # RISK_S_82
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) > Decimal('9'):
        problems.append('RISK_S_82')
    # RISK_S_83
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) >= Decimal('31'):
        problems.append('RISK_S_83')
    # RISK_S_84
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) >= Decimal('16.89'):
        problems.append('RISK_S_84')
    # RISK_S_85
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) > Decimal('28'):
        problems.append('RISK_S_85')
    # RISK_S_86
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('RISK_S_86')
    # RISK_S_87
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('RISK_S_87')
    # RISK_S_88
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('RISK_S_88')
    # RISK_S_89
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) < Decimal('31'):
        problems.append('RISK_S_89')
    # RISK_S_90
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) < Decimal('7'):
        problems.append('RISK_S_90')
    # RISK_S_91
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) < Decimal('8'):
        problems.append('RISK_S_91')
    # RISK_S_92
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) >= Decimal('3.72'):
        problems.append('RISK_S_92')
    # RISK_S_93
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('RISK_S_93')
    # RISK_S_94
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('RISK_S_94')
    # RISK_S_95
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('RISK_S_95')
    # RISK_S_96
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('RISK_S_96')
    # RISK_S_97
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) < Decimal('24'):
        problems.append('RISK_S_97')
    return problems

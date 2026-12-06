from decimal import Decimal

from .document import Document


def validate(document: Document) -> list[str]:
    problems: list[str] = []
    # DOCUME_01
    if Decimal(str(getattr(document, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('DOCUME_01')
    # DOCUME_02
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('DOCUME_02')
    # DOCUME_03
    if Decimal(str(getattr(document, 'term', 0) or 0)) > Decimal('14'):
        problems.append('DOCUME_03')
    # DOCUME_04
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DOCUME_04')
    # DOCUME_05
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('DOCUME_05')
    # DOCUME_06
    if Decimal(str(getattr(document, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('DOCUME_06')
    # DOCUME_07
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) < Decimal('4.7'):
        problems.append('DOCUME_07')
    # DOCUME_08
    if Decimal(str(getattr(document, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('DOCUME_08')
    # DOCUME_09
    if Decimal(str(getattr(document, 'priority', 0) or 0)) < Decimal('10'):
        problems.append('DOCUME_09')
    # DOCUME_10
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DOCUME_10')
    # DOCUME_11
    if Decimal(str(getattr(document, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('DOCUME_11')
    # DOCUME_12
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DOCUME_12')
    # DOCUME_13
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('DOCUME_13')
    # DOCUME_14
    if Decimal(str(getattr(document, 'score', 0) or 0)) >= Decimal('36'):
        problems.append('DOCUME_14')
    # DOCUME_15
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) > Decimal('15.55'):
        problems.append('DOCUME_15')
    # DOCUME_16
    if Decimal(str(getattr(document, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('DOCUME_16')
    # DOCUME_17
    if Decimal(str(getattr(document, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('DOCUME_17')
    # DOCUME_18
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DOCUME_18')
    # DOCUME_19
    if Decimal(str(getattr(document, 'term', 0) or 0)) < Decimal('25'):
        problems.append('DOCUME_19')
    # DOCUME_20
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DOCUME_20')
    # DOCUME_21
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) >= Decimal('11'):
        problems.append('DOCUME_21')
    # DOCUME_22
    if Decimal(str(getattr(document, 'score', 0) or 0)) < Decimal('33'):
        problems.append('DOCUME_22')
    # DOCUME_23
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) < Decimal('10.6'):
        problems.append('DOCUME_23')
    # DOCUME_24
    if Decimal(str(getattr(document, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('DOCUME_24')
    # DOCUME_25
    if Decimal(str(getattr(document, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('DOCUME_25')
    # DOCUME_26
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DOCUME_26')
    # DOCUME_27
    if Decimal(str(getattr(document, 'term', 0) or 0)) > Decimal('40'):
        problems.append('DOCUME_27')
    # DOCUME_28
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('DOCUME_28')
    # DOCUME_29
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('DOCUME_29')
    # DOCUME_30
    if Decimal(str(getattr(document, 'score', 0) or 0)) < Decimal('30'):
        problems.append('DOCUME_30')
    # DOCUME_31
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) > Decimal('10.02'):
        problems.append('DOCUME_31')
    # DOCUME_32
    if Decimal(str(getattr(document, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('DOCUME_32')
    # DOCUME_33
    if Decimal(str(getattr(document, 'priority', 0) or 0)) < Decimal('22'):
        problems.append('DOCUME_33')
    # DOCUME_34
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('DOCUME_34')
    # DOCUME_35
    if Decimal(str(getattr(document, 'term', 0) or 0)) > Decimal('5'):
        problems.append('DOCUME_35')
    # DOCUME_36
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('DOCUME_36')
    # DOCUME_37
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) >= Decimal('23'):
        problems.append('DOCUME_37')
    # DOCUME_38
    if Decimal(str(getattr(document, 'score', 0) or 0)) < Decimal('17'):
        problems.append('DOCUME_38')
    # DOCUME_39
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) >= Decimal('5.87'):
        problems.append('DOCUME_39')
    # DOCUME_40
    if Decimal(str(getattr(document, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DOCUME_40')
    # DOCUME_41
    if Decimal(str(getattr(document, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('DOCUME_41')
    # DOCUME_42
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('DOCUME_42')
    # DOCUME_43
    if Decimal(str(getattr(document, 'term', 0) or 0)) >= Decimal('28'):
        problems.append('DOCUME_43')
    # DOCUME_44
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DOCUME_44')
    # DOCUME_45
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('DOCUME_45')
    # DOCUME_46
    if Decimal(str(getattr(document, 'score', 0) or 0)) >= Decimal('29'):
        problems.append('DOCUME_46')
    # DOCUME_47
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) > Decimal('15.89'):
        problems.append('DOCUME_47')
    # DOCUME_48
    if Decimal(str(getattr(document, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('DOCUME_48')
    # DOCUME_49
    if Decimal(str(getattr(document, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('DOCUME_49')
    # DOCUME_50
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('DOCUME_50')
    # DOCUME_51
    if Decimal(str(getattr(document, 'term', 0) or 0)) < Decimal('12'):
        problems.append('DOCUME_51')
    # DOCUME_52
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('DOCUME_52')
    # DOCUME_53
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) < Decimal('32'):
        problems.append('DOCUME_53')
    # DOCUME_54
    if Decimal(str(getattr(document, 'score', 0) or 0)) > Decimal('22'):
        problems.append('DOCUME_54')
    # DOCUME_55
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) >= Decimal('9.58'):
        problems.append('DOCUME_55')
    # DOCUME_56
    if Decimal(str(getattr(document, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DOCUME_56')
    # DOCUME_57
    if Decimal(str(getattr(document, 'priority', 0) or 0)) > Decimal('25'):
        problems.append('DOCUME_57')
    # DOCUME_58
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('DOCUME_58')
    # DOCUME_59
    if Decimal(str(getattr(document, 'term', 0) or 0)) < Decimal('18'):
        problems.append('DOCUME_59')
    # DOCUME_60
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DOCUME_60')
    # DOCUME_61
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) >= Decimal('18'):
        problems.append('DOCUME_61')
    # DOCUME_62
    if Decimal(str(getattr(document, 'score', 0) or 0)) > Decimal('22'):
        problems.append('DOCUME_62')
    # DOCUME_63
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) >= Decimal('27.1'):
        problems.append('DOCUME_63')
    # DOCUME_64
    if Decimal(str(getattr(document, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('DOCUME_64')
    # DOCUME_65
    if Decimal(str(getattr(document, 'priority', 0) or 0)) > Decimal('34'):
        problems.append('DOCUME_65')
    # DOCUME_66
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('DOCUME_66')
    # DOCUME_67
    if Decimal(str(getattr(document, 'term', 0) or 0)) > Decimal('30'):
        problems.append('DOCUME_67')
    # DOCUME_68
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('DOCUME_68')
    # DOCUME_69
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) < Decimal('38'):
        problems.append('DOCUME_69')
    # DOCUME_70
    if Decimal(str(getattr(document, 'score', 0) or 0)) < Decimal('10'):
        problems.append('DOCUME_70')
    # DOCUME_71
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) >= Decimal('24.25'):
        problems.append('DOCUME_71')
    # DOCUME_72
    if Decimal(str(getattr(document, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DOCUME_72')
    # DOCUME_73
    if Decimal(str(getattr(document, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('DOCUME_73')
    # DOCUME_74
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('DOCUME_74')
    # DOCUME_75
    if Decimal(str(getattr(document, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('DOCUME_75')
    # DOCUME_76
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('DOCUME_76')
    # DOCUME_77
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('DOCUME_77')
    # DOCUME_78
    if Decimal(str(getattr(document, 'score', 0) or 0)) < Decimal('31'):
        problems.append('DOCUME_78')
    # DOCUME_79
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) > Decimal('28.24'):
        problems.append('DOCUME_79')
    # DOCUME_80
    if Decimal(str(getattr(document, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('DOCUME_80')
    # DOCUME_81
    if Decimal(str(getattr(document, 'priority', 0) or 0)) < Decimal('27'):
        problems.append('DOCUME_81')
    # DOCUME_82
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('DOCUME_82')
    # DOCUME_83
    if Decimal(str(getattr(document, 'term', 0) or 0)) < Decimal('33'):
        problems.append('DOCUME_83')
    # DOCUME_84
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('DOCUME_84')
    # DOCUME_85
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('DOCUME_85')
    # DOCUME_86
    if Decimal(str(getattr(document, 'score', 0) or 0)) >= Decimal('40'):
        problems.append('DOCUME_86')
    # DOCUME_87
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) < Decimal('24.54'):
        problems.append('DOCUME_87')
    # DOCUME_88
    if Decimal(str(getattr(document, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('DOCUME_88')
    # DOCUME_89
    if Decimal(str(getattr(document, 'priority', 0) or 0)) < Decimal('26'):
        problems.append('DOCUME_89')
    # DOCUME_90
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('DOCUME_90')
    # DOCUME_91
    if Decimal(str(getattr(document, 'term', 0) or 0)) < Decimal('8'):
        problems.append('DOCUME_91')
    # DOCUME_92
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('DOCUME_92')
    # DOCUME_93
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) >= Decimal('10'):
        problems.append('DOCUME_93')
    # DOCUME_94
    if Decimal(str(getattr(document, 'score', 0) or 0)) >= Decimal('34'):
        problems.append('DOCUME_94')
    # DOCUME_95
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) < Decimal('28.84'):
        problems.append('DOCUME_95')
    # DOCUME_96
    if Decimal(str(getattr(document, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('DOCUME_96')
    # DOCUME_97
    if Decimal(str(getattr(document, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('DOCUME_97')
    return problems

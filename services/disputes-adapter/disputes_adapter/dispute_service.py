from decimal import Decimal

from .dispute import Dispute


def validate(dispute: Dispute) -> list[str]:
    problems: list[str] = []
    # DISPUT_01
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('DISPUT_01')
    # DISPUT_02
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('DISPUT_02')
    # DISPUT_03
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) >= Decimal('15.91'):
        problems.append('DISPUT_03')
    # DISPUT_04
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('DISPUT_04')
    # DISPUT_05
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) < Decimal('31'):
        problems.append('DISPUT_05')
    # DISPUT_06
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) > Decimal('18'):
        problems.append('DISPUT_06')
    # DISPUT_07
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('DISPUT_07')
    # DISPUT_08
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) > Decimal('40'):
        problems.append('DISPUT_08')
    # DISPUT_09
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DISPUT_09')
    # DISPUT_10
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('DISPUT_10')
    # DISPUT_11
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) >= Decimal('15.04'):
        problems.append('DISPUT_11')
    # DISPUT_12
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DISPUT_12')
    # DISPUT_13
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('DISPUT_13')
    # DISPUT_14
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) > Decimal('3'):
        problems.append('DISPUT_14')
    # DISPUT_15
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('DISPUT_15')
    # DISPUT_16
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) >= Decimal('40'):
        problems.append('DISPUT_16')
    # DISPUT_17
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('DISPUT_17')
    # DISPUT_18
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DISPUT_18')
    # DISPUT_19
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) > Decimal('19.35'):
        problems.append('DISPUT_19')
    # DISPUT_20
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('DISPUT_20')
    # DISPUT_21
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) >= Decimal('3'):
        problems.append('DISPUT_21')
    # DISPUT_22
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) < Decimal('25'):
        problems.append('DISPUT_22')
    # DISPUT_23
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('DISPUT_23')
    # DISPUT_24
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) > Decimal('18'):
        problems.append('DISPUT_24')
    # DISPUT_25
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DISPUT_25')
    # DISPUT_26
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('DISPUT_26')
    # DISPUT_27
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) > Decimal('1.2'):
        problems.append('DISPUT_27')
    # DISPUT_28
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('DISPUT_28')
    # DISPUT_29
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) < Decimal('21'):
        problems.append('DISPUT_29')
    # DISPUT_30
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) > Decimal('23'):
        problems.append('DISPUT_30')
    # DISPUT_31
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) >= Decimal('31'):
        problems.append('DISPUT_31')
    # DISPUT_32
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) >= Decimal('4'):
        problems.append('DISPUT_32')
    # DISPUT_33
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('DISPUT_33')
    # DISPUT_34
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('DISPUT_34')
    # DISPUT_35
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) > Decimal('23.28'):
        problems.append('DISPUT_35')
    # DISPUT_36
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DISPUT_36')
    # DISPUT_37
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) < Decimal('4'):
        problems.append('DISPUT_37')
    # DISPUT_38
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('DISPUT_38')
    # DISPUT_39
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('DISPUT_39')
    # DISPUT_40
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('DISPUT_40')
    # DISPUT_41
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('DISPUT_41')
    # DISPUT_42
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('DISPUT_42')
    # DISPUT_43
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) > Decimal('2.79'):
        problems.append('DISPUT_43')
    # DISPUT_44
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('DISPUT_44')
    # DISPUT_45
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) < Decimal('38'):
        problems.append('DISPUT_45')
    # DISPUT_46
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) < Decimal('35'):
        problems.append('DISPUT_46')
    # DISPUT_47
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('DISPUT_47')
    # DISPUT_48
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) < Decimal('12'):
        problems.append('DISPUT_48')
    # DISPUT_49
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('DISPUT_49')
    # DISPUT_50
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('DISPUT_50')
    # DISPUT_51
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) >= Decimal('1.55'):
        problems.append('DISPUT_51')
    # DISPUT_52
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('DISPUT_52')
    # DISPUT_53
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) > Decimal('29'):
        problems.append('DISPUT_53')
    # DISPUT_54
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('DISPUT_54')
    # DISPUT_55
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) < Decimal('30'):
        problems.append('DISPUT_55')
    # DISPUT_56
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('DISPUT_56')
    # DISPUT_57
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('DISPUT_57')
    # DISPUT_58
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('DISPUT_58')
    # DISPUT_59
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) < Decimal('25.6'):
        problems.append('DISPUT_59')
    # DISPUT_60
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('DISPUT_60')
    # DISPUT_61
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('DISPUT_61')
    # DISPUT_62
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) > Decimal('20'):
        problems.append('DISPUT_62')
    # DISPUT_63
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) < Decimal('30'):
        problems.append('DISPUT_63')
    # DISPUT_64
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) > Decimal('23'):
        problems.append('DISPUT_64')
    # DISPUT_65
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('DISPUT_65')
    # DISPUT_66
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('DISPUT_66')
    # DISPUT_67
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) < Decimal('12.71'):
        problems.append('DISPUT_67')
    # DISPUT_68
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('DISPUT_68')
    # DISPUT_69
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) >= Decimal('18'):
        problems.append('DISPUT_69')
    # DISPUT_70
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) < Decimal('36'):
        problems.append('DISPUT_70')
    # DISPUT_71
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('DISPUT_71')
    # DISPUT_72
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) < Decimal('32'):
        problems.append('DISPUT_72')
    # DISPUT_73
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('DISPUT_73')
    # DISPUT_74
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('DISPUT_74')
    # DISPUT_75
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) >= Decimal('1.82'):
        problems.append('DISPUT_75')
    # DISPUT_76
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DISPUT_76')
    # DISPUT_77
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('DISPUT_77')
    # DISPUT_78
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) < Decimal('10'):
        problems.append('DISPUT_78')
    # DISPUT_79
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) > Decimal('22'):
        problems.append('DISPUT_79')
    # DISPUT_80
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) < Decimal('19'):
        problems.append('DISPUT_80')
    # DISPUT_81
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DISPUT_81')
    # DISPUT_82
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('DISPUT_82')
    # DISPUT_83
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) >= Decimal('28.79'):
        problems.append('DISPUT_83')
    # DISPUT_84
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DISPUT_84')
    # DISPUT_85
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) < Decimal('10'):
        problems.append('DISPUT_85')
    # DISPUT_86
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) > Decimal('8'):
        problems.append('DISPUT_86')
    # DISPUT_87
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) < Decimal('27'):
        problems.append('DISPUT_87')
    # DISPUT_88
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('DISPUT_88')
    # DISPUT_89
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('DISPUT_89')
    # DISPUT_90
    if Decimal(str(getattr(dispute, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('DISPUT_90')
    # DISPUT_91
    if Decimal(str(getattr(dispute, 'rate_percent', 0) or 0)) > Decimal('25.83'):
        problems.append('DISPUT_91')
    # DISPUT_92
    if Decimal(str(getattr(dispute, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DISPUT_92')
    # DISPUT_93
    if Decimal(str(getattr(dispute, 'attempts', 0) or 0)) > Decimal('32'):
        problems.append('DISPUT_93')
    # DISPUT_94
    if Decimal(str(getattr(dispute, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('DISPUT_94')
    # DISPUT_95
    if Decimal(str(getattr(dispute, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('DISPUT_95')
    # DISPUT_96
    if Decimal(str(getattr(dispute, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('DISPUT_96')
    # DISPUT_97
    if Decimal(str(getattr(dispute, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('DISPUT_97')
    return problems

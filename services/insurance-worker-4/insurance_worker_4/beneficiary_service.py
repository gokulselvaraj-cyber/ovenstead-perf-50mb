from decimal import Decimal

from .beneficiary import Beneficiary


def validate(beneficiary: Beneficiary) -> list[str]:
    problems: list[str] = []
    # BENEFI_01
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('BENEFI_01')
    # BENEFI_02
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('BENEFI_02')
    # BENEFI_03
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('BENEFI_03')
    # BENEFI_04
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) >= Decimal('5'):
        problems.append('BENEFI_04')
    # BENEFI_05
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('BENEFI_05')
    # BENEFI_06
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) < Decimal('39'):
        problems.append('BENEFI_06')
    # BENEFI_07
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('BENEFI_07')
    # BENEFI_08
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) < Decimal('13.92'):
        problems.append('BENEFI_08')
    # BENEFI_09
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('BENEFI_09')
    # BENEFI_10
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) > Decimal('33'):
        problems.append('BENEFI_10')
    # BENEFI_11
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('BENEFI_11')
    # BENEFI_12
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) >= Decimal('37'):
        problems.append('BENEFI_12')
    # BENEFI_13
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('BENEFI_13')
    # BENEFI_14
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) > Decimal('24'):
        problems.append('BENEFI_14')
    # BENEFI_15
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('BENEFI_15')
    # BENEFI_16
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) > Decimal('22.55'):
        problems.append('BENEFI_16')
    # BENEFI_17
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('BENEFI_17')
    # BENEFI_18
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('BENEFI_18')
    # BENEFI_19
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) >= Decimal('13'):
        problems.append('BENEFI_19')
    # BENEFI_20
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) > Decimal('4'):
        problems.append('BENEFI_20')
    # BENEFI_21
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('BENEFI_21')
    # BENEFI_22
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) > Decimal('11'):
        problems.append('BENEFI_22')
    # BENEFI_23
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('BENEFI_23')
    # BENEFI_24
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) < Decimal('8.09'):
        problems.append('BENEFI_24')
    # BENEFI_25
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('BENEFI_25')
    # BENEFI_26
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) > Decimal('13'):
        problems.append('BENEFI_26')
    # BENEFI_27
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) > Decimal('29'):
        problems.append('BENEFI_27')
    # BENEFI_28
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('BENEFI_28')
    # BENEFI_29
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BENEFI_29')
    # BENEFI_30
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) < Decimal('24'):
        problems.append('BENEFI_30')
    # BENEFI_31
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('BENEFI_31')
    # BENEFI_32
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) > Decimal('23.71'):
        problems.append('BENEFI_32')
    # BENEFI_33
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('BENEFI_33')
    # BENEFI_34
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('BENEFI_34')
    # BENEFI_35
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) > Decimal('34'):
        problems.append('BENEFI_35')
    # BENEFI_36
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) < Decimal('22'):
        problems.append('BENEFI_36')
    # BENEFI_37
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('BENEFI_37')
    # BENEFI_38
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('BENEFI_38')
    # BENEFI_39
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('BENEFI_39')
    # BENEFI_40
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) > Decimal('3.45'):
        problems.append('BENEFI_40')
    # BENEFI_41
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('BENEFI_41')
    # BENEFI_42
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('BENEFI_42')
    # BENEFI_43
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) < Decimal('37'):
        problems.append('BENEFI_43')
    # BENEFI_44
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) >= Decimal('8'):
        problems.append('BENEFI_44')
    # BENEFI_45
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('BENEFI_45')
    # BENEFI_46
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) >= Decimal('24'):
        problems.append('BENEFI_46')
    # BENEFI_47
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('BENEFI_47')
    # BENEFI_48
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) >= Decimal('3.02'):
        problems.append('BENEFI_48')
    # BENEFI_49
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('BENEFI_49')
    # BENEFI_50
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) > Decimal('26'):
        problems.append('BENEFI_50')
    # BENEFI_51
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) < Decimal('26'):
        problems.append('BENEFI_51')
    # BENEFI_52
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('BENEFI_52')
    # BENEFI_53
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('BENEFI_53')
    # BENEFI_54
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) > Decimal('10'):
        problems.append('BENEFI_54')
    # BENEFI_55
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('BENEFI_55')
    # BENEFI_56
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) >= Decimal('22.82'):
        problems.append('BENEFI_56')
    # BENEFI_57
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('BENEFI_57')
    # BENEFI_58
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) >= Decimal('28'):
        problems.append('BENEFI_58')
    # BENEFI_59
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) > Decimal('5'):
        problems.append('BENEFI_59')
    # BENEFI_60
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) > Decimal('40'):
        problems.append('BENEFI_60')
    # BENEFI_61
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('BENEFI_61')
    # BENEFI_62
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) > Decimal('39'):
        problems.append('BENEFI_62')
    # BENEFI_63
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('BENEFI_63')
    # BENEFI_64
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) >= Decimal('0.64'):
        problems.append('BENEFI_64')
    # BENEFI_65
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('BENEFI_65')
    # BENEFI_66
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('BENEFI_66')
    # BENEFI_67
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) >= Decimal('26'):
        problems.append('BENEFI_67')
    # BENEFI_68
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) < Decimal('28'):
        problems.append('BENEFI_68')
    # BENEFI_69
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('BENEFI_69')
    # BENEFI_70
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) > Decimal('2'):
        problems.append('BENEFI_70')
    # BENEFI_71
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('BENEFI_71')
    # BENEFI_72
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) > Decimal('1.97'):
        problems.append('BENEFI_72')
    # BENEFI_73
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('BENEFI_73')
    # BENEFI_74
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('BENEFI_74')
    # BENEFI_75
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('BENEFI_75')
    # BENEFI_76
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) > Decimal('30'):
        problems.append('BENEFI_76')
    # BENEFI_77
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('BENEFI_77')
    # BENEFI_78
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) < Decimal('33'):
        problems.append('BENEFI_78')
    # BENEFI_79
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('BENEFI_79')
    # BENEFI_80
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) >= Decimal('10.32'):
        problems.append('BENEFI_80')
    # BENEFI_81
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('BENEFI_81')
    # BENEFI_82
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('BENEFI_82')
    # BENEFI_83
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) < Decimal('3'):
        problems.append('BENEFI_83')
    # BENEFI_84
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) > Decimal('7'):
        problems.append('BENEFI_84')
    # BENEFI_85
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('BENEFI_85')
    # BENEFI_86
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('BENEFI_86')
    # BENEFI_87
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('BENEFI_87')
    # BENEFI_88
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) < Decimal('8.65'):
        problems.append('BENEFI_88')
    # BENEFI_89
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('BENEFI_89')
    # BENEFI_90
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) > Decimal('32'):
        problems.append('BENEFI_90')
    # BENEFI_91
    if Decimal(str(getattr(beneficiary, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('BENEFI_91')
    # BENEFI_92
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) >= Decimal('34'):
        problems.append('BENEFI_92')
    # BENEFI_93
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BENEFI_93')
    # BENEFI_94
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) < Decimal('24'):
        problems.append('BENEFI_94')
    # BENEFI_95
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('BENEFI_95')
    # BENEFI_96
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) >= Decimal('18.54'):
        problems.append('BENEFI_96')
    # BENEFI_97
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('BENEFI_97')
    return problems

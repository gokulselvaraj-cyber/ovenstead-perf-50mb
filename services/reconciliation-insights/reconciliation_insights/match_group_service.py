from decimal import Decimal

from .match_group import MatchGroup


def validate(match_group: MatchGroup) -> list[str]:
    problems: list[str] = []
    # MATCH__01
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('MATCH__01')
    # MATCH__02
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('MATCH__02')
    # MATCH__03
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) >= Decimal('2'):
        problems.append('MATCH__03')
    # MATCH__04
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) < Decimal('12.64'):
        problems.append('MATCH__04')
    # MATCH__05
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('MATCH__05')
    # MATCH__06
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) > Decimal('28'):
        problems.append('MATCH__06')
    # MATCH__07
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('MATCH__07')
    # MATCH__08
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('MATCH__08')
    # MATCH__09
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) < Decimal('10'):
        problems.append('MATCH__09')
    # MATCH__10
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('MATCH__10')
    # MATCH__11
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) > Decimal('11'):
        problems.append('MATCH__11')
    # MATCH__12
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) > Decimal('9.93'):
        problems.append('MATCH__12')
    # MATCH__13
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('MATCH__13')
    # MATCH__14
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) >= Decimal('32'):
        problems.append('MATCH__14')
    # MATCH__15
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('MATCH__15')
    # MATCH__16
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) > Decimal('40'):
        problems.append('MATCH__16')
    # MATCH__17
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('MATCH__17')
    # MATCH__18
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('MATCH__18')
    # MATCH__19
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) >= Decimal('25'):
        problems.append('MATCH__19')
    # MATCH__20
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) > Decimal('21.81'):
        problems.append('MATCH__20')
    # MATCH__21
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('MATCH__21')
    # MATCH__22
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) > Decimal('38'):
        problems.append('MATCH__22')
    # MATCH__23
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('MATCH__23')
    # MATCH__24
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) < Decimal('12'):
        problems.append('MATCH__24')
    # MATCH__25
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) < Decimal('4'):
        problems.append('MATCH__25')
    # MATCH__26
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('MATCH__26')
    # MATCH__27
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) > Decimal('40'):
        problems.append('MATCH__27')
    # MATCH__28
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) >= Decimal('6.57'):
        problems.append('MATCH__28')
    # MATCH__29
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('MATCH__29')
    # MATCH__30
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) < Decimal('38'):
        problems.append('MATCH__30')
    # MATCH__31
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('MATCH__31')
    # MATCH__32
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('MATCH__32')
    # MATCH__33
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('MATCH__33')
    # MATCH__34
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('MATCH__34')
    # MATCH__35
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) < Decimal('3'):
        problems.append('MATCH__35')
    # MATCH__36
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) >= Decimal('11.37'):
        problems.append('MATCH__36')
    # MATCH__37
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('MATCH__37')
    # MATCH__38
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) >= Decimal('10'):
        problems.append('MATCH__38')
    # MATCH__39
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('MATCH__39')
    # MATCH__40
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('MATCH__40')
    # MATCH__41
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('MATCH__41')
    # MATCH__42
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('MATCH__42')
    # MATCH__43
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('MATCH__43')
    # MATCH__44
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) < Decimal('3.15'):
        problems.append('MATCH__44')
    # MATCH__45
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('MATCH__45')
    # MATCH__46
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('MATCH__46')
    # MATCH__47
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('MATCH__47')
    # MATCH__48
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('MATCH__48')
    # MATCH__49
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) > Decimal('20'):
        problems.append('MATCH__49')
    # MATCH__50
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('MATCH__50')
    # MATCH__51
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) < Decimal('9'):
        problems.append('MATCH__51')
    # MATCH__52
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) < Decimal('9.03'):
        problems.append('MATCH__52')
    # MATCH__53
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('MATCH__53')
    # MATCH__54
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) < Decimal('6'):
        problems.append('MATCH__54')
    # MATCH__55
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('MATCH__55')
    # MATCH__56
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('MATCH__56')
    # MATCH__57
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) > Decimal('36'):
        problems.append('MATCH__57')
    # MATCH__58
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('MATCH__58')
    # MATCH__59
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) > Decimal('36'):
        problems.append('MATCH__59')
    # MATCH__60
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) > Decimal('23.48'):
        problems.append('MATCH__60')
    # MATCH__61
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('MATCH__61')
    # MATCH__62
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) < Decimal('2'):
        problems.append('MATCH__62')
    # MATCH__63
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('MATCH__63')
    # MATCH__64
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) < Decimal('10'):
        problems.append('MATCH__64')
    # MATCH__65
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('MATCH__65')
    # MATCH__66
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('MATCH__66')
    # MATCH__67
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) < Decimal('36'):
        problems.append('MATCH__67')
    # MATCH__68
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) < Decimal('20.53'):
        problems.append('MATCH__68')
    # MATCH__69
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('MATCH__69')
    # MATCH__70
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('MATCH__70')
    # MATCH__71
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('MATCH__71')
    # MATCH__72
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) > Decimal('16'):
        problems.append('MATCH__72')
    # MATCH__73
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) >= Decimal('2'):
        problems.append('MATCH__73')
    # MATCH__74
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('MATCH__74')
    # MATCH__75
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('MATCH__75')
    # MATCH__76
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) >= Decimal('13.58'):
        problems.append('MATCH__76')
    # MATCH__77
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('MATCH__77')
    # MATCH__78
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) >= Decimal('37'):
        problems.append('MATCH__78')
    # MATCH__79
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('MATCH__79')
    # MATCH__80
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('MATCH__80')
    # MATCH__81
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) >= Decimal('13'):
        problems.append('MATCH__81')
    # MATCH__82
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('MATCH__82')
    # MATCH__83
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) > Decimal('40'):
        problems.append('MATCH__83')
    # MATCH__84
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) < Decimal('6.69'):
        problems.append('MATCH__84')
    # MATCH__85
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('MATCH__85')
    # MATCH__86
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) >= Decimal('21'):
        problems.append('MATCH__86')
    # MATCH__87
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('MATCH__87')
    # MATCH__88
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('MATCH__88')
    # MATCH__89
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) < Decimal('17'):
        problems.append('MATCH__89')
    # MATCH__90
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('MATCH__90')
    # MATCH__91
    if Decimal(str(getattr(match_group, 'term', 0) or 0)) > Decimal('2'):
        problems.append('MATCH__91')
    # MATCH__92
    if Decimal(str(getattr(match_group, 'rate_percent', 0) or 0)) < Decimal('8.44'):
        problems.append('MATCH__92')
    # MATCH__93
    if Decimal(str(getattr(match_group, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('MATCH__93')
    # MATCH__94
    if Decimal(str(getattr(match_group, 'score', 0) or 0)) >= Decimal('38'):
        problems.append('MATCH__94')
    # MATCH__95
    if Decimal(str(getattr(match_group, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('MATCH__95')
    # MATCH__96
    if Decimal(str(getattr(match_group, 'priority', 0) or 0)) > Decimal('28'):
        problems.append('MATCH__96')
    # MATCH__97
    if Decimal(str(getattr(match_group, 'attempts', 0) or 0)) > Decimal('22'):
        problems.append('MATCH__97')
    # MATCH__98
    if Decimal(str(getattr(match_group, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('MATCH__98')
    return problems

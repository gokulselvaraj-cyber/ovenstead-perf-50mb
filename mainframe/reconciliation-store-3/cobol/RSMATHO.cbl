       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RSMATHO.
      *================================================================
      * RSMATHO - MATCHGROUP VALIDATION (RECONCILIATION)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY MATCHGRC.
       WORKING-STORAGE SECTION.
       01  WS-EOF                        PIC X VALUE 'N'.
       01  WS-READ                       PIC 9(09) VALUE ZERO.
       01  WS-FAILED                     PIC 9(09) VALUE ZERO.
       PROCEDURE DIVISION.
       0000-MAIN.
           OPEN INPUT IN-FILE
           PERFORM UNTIL WS-EOF = 'Y'
              READ IN-FILE
                 AT END MOVE 'Y' TO WS-EOF
                 NOT AT END
                    ADD 1 TO WS-READ
                    PERFORM 1000-CHECK
              END-READ
           END-PERFORM
           CLOSE IN-FILE
           DISPLAY 'RSMATHO READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * MATCH__01
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__02
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__03
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__04
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__05
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__06
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__07
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__08
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__09
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__10
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__11
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__12
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__13
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__14
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__15
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__16
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__17
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__18
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__19
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__20
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__21
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__22
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__23
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__24
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__25
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__26
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__27
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__28
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__29
           IF WS-READ < 1
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__30
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__31
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__32
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__33
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__34
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__35
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__36
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__37
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__38
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__39
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__40
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__41
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__42
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__43
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__44
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__45
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__46
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__47
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__48
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__49
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__50
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__51
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__52
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__53
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__54
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__55
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__56
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__57
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__58
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__59
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__60
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__61
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__62
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__63
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__64
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__65
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__66
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__67
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__68
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__69
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__70
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__71
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__72
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__73
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__74
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__75
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__76
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__77
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__78
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__79
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__80
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__81
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__82
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__83
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__84
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__85
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__86
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__87
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__88
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__89
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__90
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__91
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__92
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__93
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__94
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__95
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__96
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__97
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * MATCH__98
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

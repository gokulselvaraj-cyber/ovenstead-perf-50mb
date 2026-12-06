       IDENTIFICATION DIVISION.
       PROGRAM-ID.    CESETLO.
      *================================================================
      * CESETLO - SETTLEMENT VALIDATION (CARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY SETTLERC.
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
           DISPLAY 'CESETLO READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * SETTLE_01
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_02
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_03
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_04
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_05
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_06
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_07
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_08
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_09
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_10
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_11
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_12
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_13
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_14
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_15
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_16
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_17
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_18
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_19
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_20
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_21
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_22
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_23
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_24
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_25
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_26
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_27
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_28
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_29
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_30
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_31
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_32
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_33
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_34
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_35
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_36
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_37
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_38
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_39
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_40
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_41
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_42
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_43
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_44
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_45
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_46
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_47
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_48
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_49
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_50
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_51
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_52
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_53
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_54
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_55
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_56
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_57
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_58
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_59
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_60
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_61
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_62
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_63
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_64
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_65
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_66
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_67
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_68
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_69
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_70
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_71
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_72
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_73
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_74
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_75
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_76
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_77
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_78
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_79
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_80
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_81
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_82
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_83
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_84
           IF WS-READ < 0
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_85
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_86
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_87
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_88
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_89
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_90
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_91
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_92
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_93
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_94
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_95
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_96
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * SETTLE_97
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

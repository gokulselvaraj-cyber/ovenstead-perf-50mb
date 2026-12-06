       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RSADJNV.
      *================================================================
      * RSADJNV - ADJUSTMENT VALIDATION (RECONCILIATION)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY ADJUSTRC.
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
           DISPLAY 'RSADJNV READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * ADJUST_01
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_02
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_03
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_04
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_05
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_06
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_07
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_08
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_09
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_10
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_11
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_12
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_13
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_14
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_15
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_16
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_17
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_18
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_19
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_20
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_21
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_22
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_23
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_24
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_25
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_26
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_27
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_28
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_29
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_30
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_31
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_32
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_33
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_34
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_35
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_36
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_37
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_38
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_39
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_40
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_41
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_42
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_43
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_44
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_45
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_46
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_47
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_48
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_49
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_50
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_51
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_52
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_53
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_54
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_55
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_56
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_57
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_58
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_59
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_60
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_61
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_62
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_63
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_64
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_65
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_66
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_67
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_68
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_69
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_70
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_71
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_72
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_73
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_74
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_75
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_76
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_77
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_78
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_79
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_80
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_81
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_82
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_83
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_84
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_85
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_86
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_87
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_88
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_89
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_90
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_91
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_92
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_93
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_94
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_95
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_96
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ADJUST_97
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

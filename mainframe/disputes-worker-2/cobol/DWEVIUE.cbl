       IDENTIFICATION DIVISION.
       PROGRAM-ID.    DWEVIUE.
      *================================================================
      * DWEVIUE - EVIDENCE VALIDATION (DISPUTES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY EVIDENRC.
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
           DISPLAY 'DWEVIUE READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * EVIDEN_01
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_02
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_03
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_04
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_05
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_06
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_07
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_08
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_09
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_10
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_11
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_12
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_13
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_14
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_15
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_16
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_17
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_18
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_19
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_20
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_21
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_22
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_23
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_24
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_25
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_26
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_27
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_28
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_29
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_30
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_31
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_32
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_33
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_34
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_35
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_36
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_37
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_38
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_39
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_40
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_41
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_42
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_43
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_44
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_45
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_46
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_47
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_48
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_49
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_50
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_51
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_52
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_53
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_54
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_55
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_56
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_57
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_58
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_59
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_60
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_61
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_62
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_63
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_64
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_65
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_66
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_67
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_68
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_69
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_70
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_71
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_72
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_73
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_74
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_75
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_76
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_77
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_78
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_79
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_80
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_81
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_82
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_83
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_84
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_85
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_86
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_87
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_88
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_89
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_90
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_91
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_92
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_93
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_94
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_95
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_96
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EVIDEN_97
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

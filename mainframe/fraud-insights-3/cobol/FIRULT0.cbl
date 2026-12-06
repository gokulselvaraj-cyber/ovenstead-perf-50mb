       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FIRULT0.
      *================================================================
      * FIRULT0 - RULE VALIDATION (FRAUD)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY RULERC.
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
           DISPLAY 'FIRULT0 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * RULE_01
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_02
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_03
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_04
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_05
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_06
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_07
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_08
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_09
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_10
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_11
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_12
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_13
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_14
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_15
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_16
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_17
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_18
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_19
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_20
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_21
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_22
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_23
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_24
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_25
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_26
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_27
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_28
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_29
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_30
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_31
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_32
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_33
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_34
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_35
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_36
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_37
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_38
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_39
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_40
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_41
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_42
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_43
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_44
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_45
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_46
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_47
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_48
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_49
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_50
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_51
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_52
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_53
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_54
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_55
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_56
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_57
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_58
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_59
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_60
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_61
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_62
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_63
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_64
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_65
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_66
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_67
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_68
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_69
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_70
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_71
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_72
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_73
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_74
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_75
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_76
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_77
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_78
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_79
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_80
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_81
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_82
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_83
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_84
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_85
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_86
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_87
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_88
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_89
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_90
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_91
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_92
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_93
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_94
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_95
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_96
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_97
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * RULE_98
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

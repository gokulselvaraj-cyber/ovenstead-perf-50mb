       IDENTIFICATION DIVISION.
       PROGRAM-ID.    IWPOLQZ.
      *================================================================
      * IWPOLQZ - POLICY VALIDATION (INSURANCE)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY POLICYRC.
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
           DISPLAY 'IWPOLQZ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * POLICY_01
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_02
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_03
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_04
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_05
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_06
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_07
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_08
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_09
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_10
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_11
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_12
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_13
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_14
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_15
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_16
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_17
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_18
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_19
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_20
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_21
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_22
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_23
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_24
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_25
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_26
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_27
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_28
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_29
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_30
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_31
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_32
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_33
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_34
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_35
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_36
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_37
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_38
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_39
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_40
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_41
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_42
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_43
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_44
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_45
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_46
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_47
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_48
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_49
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_50
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_51
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_52
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_53
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_54
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_55
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_56
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_57
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_58
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_59
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_60
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_61
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_62
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_63
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_64
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_65
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_66
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_67
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_68
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_69
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_70
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_71
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_72
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_73
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_74
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_75
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_76
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_77
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_78
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_79
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_80
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_81
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_82
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_83
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_84
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_85
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_86
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_87
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_88
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_89
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_90
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_91
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_92
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_93
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_94
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_95
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_96
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_97
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RAREWDM.
      *================================================================
      * RAREWDM - REWARDACCOUNT VALIDATION (REWARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY REWARDRC.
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
           DISPLAY 'RAREWDM READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * REWARD_01
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_02
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_03
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_04
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_05
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_06
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_07
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_08
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_09
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_10
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_11
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_12
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_13
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_14
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_15
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_16
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_17
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_18
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_19
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_20
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_21
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_22
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_23
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_24
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_25
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_26
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_27
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_28
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_29
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_30
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_31
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_32
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_33
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_34
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_35
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_36
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_37
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_38
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_39
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_40
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_41
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_42
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_43
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_44
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_45
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_46
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_47
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_48
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_49
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_50
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_51
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_52
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_53
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_54
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_55
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_56
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_57
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_58
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_59
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_60
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_61
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_62
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_63
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_64
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_65
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_66
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_67
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_68
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_69
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_70
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_71
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_72
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_73
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_74
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_75
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_76
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_77
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_78
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_79
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_80
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_81
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_82
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_83
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_84
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_85
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_86
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_87
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_88
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_89
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_90
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_91
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_92
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_93
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_94
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_95
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_96
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_97
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * REWARD_98
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

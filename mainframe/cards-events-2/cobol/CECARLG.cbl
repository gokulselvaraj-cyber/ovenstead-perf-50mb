       IDENTIFICATION DIVISION.
       PROGRAM-ID.    CECARLG.
      *================================================================
      * CECARLG - CARDLIMIT VALIDATION (CARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CARDLIRC.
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
           DISPLAY 'CECARLG READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CARD_L_01
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_02
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_03
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_04
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_05
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_06
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_07
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_08
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_09
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_10
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_11
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_12
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_13
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_14
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_15
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_16
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_17
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_18
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_19
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_20
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_21
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_22
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_23
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_24
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_25
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_26
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_27
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_28
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_29
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_30
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_31
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_32
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_33
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_34
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_35
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_36
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_37
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_38
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_39
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_40
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_41
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_42
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_43
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_44
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_45
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_46
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_47
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_48
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_49
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_50
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_51
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_52
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_53
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_54
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_55
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_56
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_57
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_58
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_59
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_60
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_61
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_62
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_63
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_64
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_65
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_66
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_67
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_68
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_69
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_70
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_71
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_72
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_73
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_74
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_75
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_76
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_77
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_78
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_79
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_80
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_81
           IF WS-READ < 0
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_82
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_83
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_84
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_85
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_86
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_87
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_88
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_89
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_90
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_91
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_92
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_93
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_94
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_95
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_96
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_97
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * CARD_L_98
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

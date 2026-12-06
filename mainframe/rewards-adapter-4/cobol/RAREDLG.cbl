       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RAREDLG.
      *================================================================
      * RAREDLG - REDEMPTION VALIDATION (REWARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY REDEMPRC.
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
           DISPLAY 'RAREDLG READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * REDEMP_01
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_02
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_03
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_04
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_05
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_06
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_07
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_08
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_09
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_10
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_11
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_12
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_13
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_14
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_15
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_16
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_17
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_18
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_19
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_20
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_21
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_22
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_23
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_24
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_25
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_26
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_27
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_28
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_29
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_30
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_31
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_32
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_33
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_34
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_35
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_36
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_37
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_38
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_39
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_40
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_41
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_42
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_43
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_44
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_45
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_46
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_47
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_48
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_49
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_50
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_51
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_52
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_53
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_54
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_55
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_56
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_57
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_58
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_59
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_60
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_61
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_62
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_63
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_64
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_65
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_66
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_67
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_68
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_69
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_70
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_71
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_72
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_73
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_74
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_75
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_76
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_77
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_78
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_79
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_80
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_81
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_82
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_83
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_84
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_85
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_86
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_87
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_88
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_89
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_90
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_91
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_92
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_93
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_94
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_95
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_96
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_97
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_98
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

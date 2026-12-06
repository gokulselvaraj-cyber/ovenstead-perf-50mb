       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FSWATRW.
      *================================================================
      * FSWATRW - WATCHLIST VALIDATION (FRAUD)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY WATCHLRC.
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
           DISPLAY 'FSWATRW READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * WATCHL_01
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_02
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_03
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_04
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_05
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_06
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_07
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_08
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_09
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_10
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_11
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_12
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_13
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_14
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_15
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_16
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_17
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_18
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_19
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_20
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_21
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_22
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_23
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_24
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_25
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_26
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_27
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_28
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_29
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_30
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_31
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_32
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_33
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_34
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_35
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_36
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_37
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_38
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_39
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_40
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_41
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_42
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_43
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_44
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_45
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_46
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_47
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_48
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_49
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_50
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_51
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_52
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_53
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_54
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_55
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_56
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_57
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_58
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_59
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_60
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_61
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_62
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_63
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_64
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_65
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_66
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_67
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_68
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_69
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_70
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_71
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_72
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_73
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_74
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_75
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_76
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_77
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_78
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_79
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_80
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_81
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_82
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_83
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_84
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_85
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_86
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_87
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_88
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_89
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_90
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_91
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_92
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_93
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_94
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_95
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_96
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_97
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * WATCHL_98
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

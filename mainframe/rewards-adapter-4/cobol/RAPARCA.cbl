       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RAPARCA.
      *================================================================
      * RAPARCA - PARTNER VALIDATION (REWARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PARTNERC.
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
           DISPLAY 'RAPARCA READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PARTNE_01
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_02
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_03
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_04
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_05
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_06
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_07
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_08
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_09
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_10
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_11
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_12
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_13
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_14
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_15
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_16
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_17
           IF WS-READ > 0
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_18
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_19
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_20
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_21
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_22
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_23
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_24
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_25
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_26
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_27
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_28
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_29
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_30
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_31
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_32
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_33
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_34
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_35
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_36
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_37
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_38
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_39
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_40
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_41
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_42
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_43
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_44
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_45
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_46
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_47
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_48
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_49
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_50
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_51
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_52
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_53
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_54
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_55
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_56
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_57
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_58
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_59
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_60
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_61
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_62
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_63
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_64
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_65
           IF WS-READ >= 0
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_66
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_67
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_68
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_69
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_70
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_71
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_72
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_73
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_74
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_75
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_76
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_77
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_78
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_79
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_80
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_81
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_82
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_83
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_84
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_85
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_86
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_87
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_88
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_89
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_90
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_91
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_92
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_93
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_94
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_95
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_96
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_97
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_98
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

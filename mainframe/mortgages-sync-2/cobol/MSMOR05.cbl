       IDENTIFICATION DIVISION.
       PROGRAM-ID.    MSMOR05.
      *================================================================
      * MSMOR05 - MORTGAGECASE VALIDATION (MORTGAGES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY MORTGARC.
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
           DISPLAY 'MSMOR05 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * MORTGA_01
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_02
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_03
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_04
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_05
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_06
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_07
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_08
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_09
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_10
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_11
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_12
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_13
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_14
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_15
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_16
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_17
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_18
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_19
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_20
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_21
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_22
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_23
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_24
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_25
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_26
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_27
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_28
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_29
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_30
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_31
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_32
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_33
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_34
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_35
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_36
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_37
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_38
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_39
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_40
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_41
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_42
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_43
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_44
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_45
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_46
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_47
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_48
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_49
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_50
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_51
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_52
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_53
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_54
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_55
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_56
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_57
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_58
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_59
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_60
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_61
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_62
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_63
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_64
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_65
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_66
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_67
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_68
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_69
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_70
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_71
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_72
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_73
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_74
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_75
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_76
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_77
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_78
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_79
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_80
           IF WS-READ < 1
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_81
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_82
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_83
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_84
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_85
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_86
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_87
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_88
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_89
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_90
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_91
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_92
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_93
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_94
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_95
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_96
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_97
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

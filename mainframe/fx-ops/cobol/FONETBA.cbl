       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FONETBA.
      *================================================================
      * FONETBA - NETTING VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY NETTINRC.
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
           DISPLAY 'FONETBA READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * NETTIN_01
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_02
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_03
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_04
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_05
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_06
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_07
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_08
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_09
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_10
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_11
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_12
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_13
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_14
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_15
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_16
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_17
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_18
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_19
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_20
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_21
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_22
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_23
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_24
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_25
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_26
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_27
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_28
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_29
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_30
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_31
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_32
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_33
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_34
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_35
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_36
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_37
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_38
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_39
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_40
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_41
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_42
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_43
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_44
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_45
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_46
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_47
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_48
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_49
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_50
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_51
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_52
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_53
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_54
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_55
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_56
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_57
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_58
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_59
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_60
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_61
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_62
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_63
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_64
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_65
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_66
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_67
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_68
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_69
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_70
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_71
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_72
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_73
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_74
           IF WS-READ > 1
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_75
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_76
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_77
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_78
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_79
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_80
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_81
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_82
           IF WS-READ > 0
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_83
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_84
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_85
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_86
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_87
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_88
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_89
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_90
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_91
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_92
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_93
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_94
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_95
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_96
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_97
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

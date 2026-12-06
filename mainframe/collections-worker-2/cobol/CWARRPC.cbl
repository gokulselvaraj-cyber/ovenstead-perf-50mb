       IDENTIFICATION DIVISION.
       PROGRAM-ID.    CWARRPC.
      *================================================================
      * CWARRPC - ARREAR VALIDATION (COLLECTIONS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY ARREARRC.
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
           DISPLAY 'CWARRPC READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * ARREAR_01
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_02
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_03
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_04
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_05
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_06
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_07
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_08
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_09
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_10
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_11
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_12
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_13
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_14
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_15
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_16
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_17
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_18
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_19
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_20
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_21
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_22
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_23
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_24
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_25
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_26
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_27
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_28
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_29
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_30
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_31
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_32
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_33
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_34
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_35
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_36
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_37
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_38
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_39
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_40
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_41
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_42
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_43
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_44
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_45
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_46
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_47
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_48
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_49
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_50
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_51
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_52
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_53
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_54
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_55
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_56
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_57
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_58
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_59
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_60
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_61
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_62
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_63
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_64
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_65
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_66
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_67
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_68
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_69
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_70
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_71
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_72
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_73
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_74
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_75
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_76
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_77
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_78
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_79
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_80
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_81
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_82
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_83
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_84
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_85
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_86
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_87
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_88
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_89
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_90
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_91
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_92
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_93
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_94
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_95
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_96
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_97
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARREAR_98
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

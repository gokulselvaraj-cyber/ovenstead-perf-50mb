       IDENTIFICATION DIVISION.
       PROGRAM-ID.    LAARRFZ.
      *================================================================
      * LAARRFZ - ARRANGEMENT VALIDATION (LENDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY ARRANGRC.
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
           DISPLAY 'LAARRFZ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * ARRANG_01
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_02
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_03
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_04
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_05
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_06
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_07
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_08
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_09
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_10
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_11
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_12
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_13
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_14
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_15
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_16
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_17
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_18
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_19
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_20
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_21
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_22
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_23
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_24
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_25
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_26
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_27
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_28
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_29
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_30
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_31
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_32
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_33
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_34
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_35
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_36
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_37
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_38
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_39
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_40
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_41
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_42
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_43
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_44
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_45
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_46
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_47
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_48
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_49
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_50
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_51
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_52
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_53
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_54
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_55
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_56
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_57
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_58
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_59
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_60
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_61
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_62
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_63
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_64
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_65
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_66
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_67
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_68
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_69
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_70
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_71
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_72
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_73
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_74
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_75
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_76
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_77
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_78
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_79
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_80
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_81
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_82
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_83
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_84
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_85
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_86
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_87
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_88
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_89
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_90
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_91
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_92
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_93
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_94
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_95
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_96
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_97
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ARRANG_98
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

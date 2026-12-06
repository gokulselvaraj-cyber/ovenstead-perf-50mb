       IDENTIFICATION DIVISION.
       PROGRAM-ID.    TECOUPP.
      *================================================================
      * TECOUPP - COUNTERPARTY VALIDATION (TREASURY)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY COUNTERC.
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
           DISPLAY 'TECOUPP READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * COUNTE_01
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_02
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_03
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_04
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_05
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_06
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_07
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_08
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_09
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_10
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_11
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_12
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_13
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_14
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_15
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_16
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_17
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_18
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_19
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_20
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_21
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_22
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_23
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_24
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_25
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_26
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_27
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_28
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_29
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_30
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_31
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_32
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_33
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_34
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_35
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_36
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_37
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_38
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_39
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_40
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_41
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_42
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_43
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_44
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_45
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_46
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_47
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_48
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_49
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_50
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_51
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_52
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_53
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_54
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_55
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_56
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_57
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_58
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_59
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_60
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_61
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_62
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_63
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_64
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_65
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_66
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_67
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_68
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_69
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_70
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_71
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_72
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_73
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_74
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_75
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_76
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_77
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_78
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_79
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_80
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_81
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_82
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_83
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_84
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_85
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_86
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_87
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_88
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_89
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_90
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_91
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_92
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_93
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_94
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_95
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_96
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_97
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * COUNTE_98
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

       IDENTIFICATION DIVISION.
       PROGRAM-ID.    PETARO2.
      *================================================================
      * PETARO2 - TARIFF VALIDATION (PRICING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY TARIFFRC.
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
           DISPLAY 'PETARO2 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * TARIFF_01
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_02
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_03
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_04
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_05
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_06
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_07
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_08
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_09
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_10
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_11
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_12
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_13
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_14
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_15
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_16
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_17
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_18
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_19
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_20
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_21
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_22
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_23
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_24
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_25
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_26
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_27
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_28
           IF WS-READ > 0
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_29
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_30
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_31
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_32
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_33
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_34
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_35
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_36
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_37
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_38
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_39
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_40
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_41
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_42
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_43
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_44
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_45
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_46
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_47
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_48
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_49
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_50
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_51
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_52
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_53
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_54
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_55
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_56
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_57
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_58
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_59
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_60
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_61
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_62
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_63
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_64
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_65
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_66
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_67
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_68
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_69
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_70
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_71
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_72
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_73
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_74
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_75
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_76
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_77
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_78
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_79
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_80
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_81
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_82
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_83
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_84
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_85
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_86
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_87
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_88
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_89
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_90
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_91
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_92
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_93
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_94
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_95
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_96
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_97
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TARIFF_98
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

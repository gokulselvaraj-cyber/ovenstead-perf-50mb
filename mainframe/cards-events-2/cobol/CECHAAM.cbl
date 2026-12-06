       IDENTIFICATION DIVISION.
       PROGRAM-ID.    CECHAAM.
      *================================================================
      * CECHAAM - CHARGEBACK VALIDATION (CARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CHARGERC.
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
           DISPLAY 'CECHAAM READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CHARGE_01
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_02
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_03
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_04
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_05
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_06
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_07
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_08
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_09
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_10
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_11
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_12
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_13
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_14
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_15
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_16
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_17
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_18
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_19
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_20
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_21
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_22
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_23
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_24
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_25
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_26
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_27
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_28
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_29
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_30
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_31
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_32
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_33
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_34
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_35
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_36
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_37
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_38
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_39
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_40
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_41
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_42
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_43
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_44
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_45
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_46
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_47
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_48
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_49
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_50
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_51
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_52
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_53
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_54
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_55
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_56
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_57
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_58
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_59
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_60
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_61
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_62
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_63
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_64
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_65
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_66
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_67
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_68
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_69
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_70
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_71
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_72
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_73
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_74
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_75
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_76
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_77
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_78
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_79
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_80
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_81
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_82
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_83
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_84
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_85
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_86
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_87
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_88
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_89
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_90
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_91
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_92
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_93
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_94
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_95
           IF WS-READ > 0
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_96
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * CHARGE_97
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

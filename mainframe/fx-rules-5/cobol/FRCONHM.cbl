       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FRCONHM.
      *================================================================
      * FRCONHM - CONFIRMATION VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CONFIRRC.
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
           DISPLAY 'FRCONHM READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CONFIR_01
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_02
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_03
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_04
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_05
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_06
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_07
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_08
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_09
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_10
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_11
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_12
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_13
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_14
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_15
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_16
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_17
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_18
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_19
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_20
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_21
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_22
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_23
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_24
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_25
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_26
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_27
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_28
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_29
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_30
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_31
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_32
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_33
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_34
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_35
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_36
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_37
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_38
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_39
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_40
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_41
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_42
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_43
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_44
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_45
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_46
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_47
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_48
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_49
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_50
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_51
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_52
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_53
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_54
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_55
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_56
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_57
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_58
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_59
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_60
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_61
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_62
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_63
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_64
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_65
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_66
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_67
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_68
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_69
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_70
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_71
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_72
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_73
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_74
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_75
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_76
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_77
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_78
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_79
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_80
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_81
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_82
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_83
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_84
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_85
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_86
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_87
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_88
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_89
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_90
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_91
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_92
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_93
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_94
           IF WS-READ >= 0
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_95
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_96
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_97
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_98
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

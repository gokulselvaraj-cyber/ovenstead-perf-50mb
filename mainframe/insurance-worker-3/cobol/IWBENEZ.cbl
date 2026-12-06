       IDENTIFICATION DIVISION.
       PROGRAM-ID.    IWBENEZ.
      *================================================================
      * IWBENEZ - BENEFICIARY VALIDATION (INSURANCE)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY BENEFIRC.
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
           DISPLAY 'IWBENEZ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * BENEFI_01
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_02
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_03
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_04
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_05
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_06
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_07
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_08
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_09
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_10
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_11
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_12
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_13
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_14
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_15
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_16
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_17
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_18
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_19
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_20
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_21
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_22
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_23
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_24
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_25
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_26
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_27
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_28
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_29
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_30
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_31
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_32
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_33
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_34
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_35
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_36
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_37
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_38
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_39
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_40
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_41
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_42
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_43
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_44
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_45
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_46
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_47
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_48
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_49
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_50
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_51
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_52
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_53
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_54
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_55
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_56
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_57
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_58
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_59
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_60
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_61
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_62
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_63
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_64
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_65
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_66
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_67
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_68
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_69
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_70
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_71
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_72
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_73
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_74
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_75
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_76
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_77
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_78
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_79
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_80
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_81
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_82
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_83
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_84
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_85
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_86
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_87
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_88
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_89
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_90
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_91
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_92
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_93
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_94
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_95
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_96
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_97
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_98
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

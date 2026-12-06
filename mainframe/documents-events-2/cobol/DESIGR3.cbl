       IDENTIFICATION DIVISION.
       PROGRAM-ID.    DESIGR3.
      *================================================================
      * DESIGR3 - SIGNATURE VALIDATION (DOCUMENTS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY SIGNATRC.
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
           DISPLAY 'DESIGR3 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * SIGNAT_01
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_02
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_03
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_04
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_05
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_06
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_07
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_08
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_09
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_10
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_11
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_12
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_13
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_14
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_15
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_16
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_17
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_18
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_19
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_20
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_21
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_22
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_23
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_24
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_25
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_26
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_27
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_28
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_29
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_30
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_31
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_32
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_33
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_34
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_35
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_36
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_37
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_38
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_39
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_40
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_41
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_42
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_43
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_44
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_45
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_46
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_47
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_48
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_49
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_50
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_51
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_52
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_53
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_54
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_55
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_56
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_57
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_58
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_59
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_60
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_61
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_62
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_63
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_64
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_65
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_66
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_67
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_68
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_69
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_70
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_71
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_72
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_73
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_74
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_75
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_76
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_77
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_78
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_79
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_80
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_81
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_82
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_83
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_84
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_85
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_86
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_87
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_88
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_89
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_90
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_91
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_92
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_93
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_94
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_95
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_96
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * SIGNAT_97
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.

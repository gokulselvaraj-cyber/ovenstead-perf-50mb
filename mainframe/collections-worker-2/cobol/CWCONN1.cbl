       IDENTIFICATION DIVISION.
       PROGRAM-ID.    CWCONN1.
      *================================================================
      * CWCONN1 - CONTACTATTEMPT VALIDATION (COLLECTIONS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CONTACRC.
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
           DISPLAY 'CWCONN1 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CONTAC_01
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_02
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_03
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_04
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_05
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_06
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_07
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_08
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_09
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_10
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_11
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_12
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_13
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_14
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_15
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_16
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_17
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_18
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_19
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_20
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_21
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_22
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_23
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_24
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_25
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_26
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_27
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_28
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_29
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_30
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_31
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_32
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_33
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_34
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_35
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_36
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_37
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_38
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_39
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_40
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_41
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_42
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_43
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_44
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_45
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_46
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_47
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_48
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_49
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_50
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_51
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_52
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_53
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_54
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_55
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_56
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_57
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_58
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_59
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_60
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_61
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_62
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_63
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_64
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_65
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_66
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_67
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_68
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_69
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_70
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_71
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_72
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_73
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_74
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_75
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_76
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_77
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_78
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_79
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_80
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_81
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_82
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_83
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_84
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_85
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_86
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_87
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_88
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_89
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_90
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_91
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_92
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_93
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_94
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_95
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_96
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTAC_97
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
